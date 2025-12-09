package org.example.parser.util;

import io.github.bonigarcia.wdm.WebDriverManager;
import lombok.extern.slf4j.Slf4j;
import org.example.parser.exceptions.NotFoundElementException;
import org.example.parser.exceptions.RequestDocumentException;
import org.example.parser.model.OfferEntity;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.IOException;
import java.math.BigDecimal;
import java.net.SocketTimeoutException;
import java.time.Duration;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Slf4j
public class FlexibleParser {

    public List<String> getUrlCatalog(SiteConfig config){
        try {
            Document doc = getDocWithRealisticBrowser(config.getUrlCatalog());
            //Document doc = getDocWithRetry(config.getUrlCatalog());

            List<String> catalog = doc.select(config.getCatalog()).stream()
                    .map(element -> element.attr("abs:href"))
                    .toList();

            if (catalog.isEmpty()) {
                throw new NotFoundElementException("Could not find catalog element in url: " + config.getUrlCatalog());
            }

            return catalog;
        } catch (RuntimeException e) {
            throw new RequestDocumentException(e.getMessage());
        }
    }


    public List<String> getUrlCard(SiteConfig config, String url){
        try {
            Document doc = getDocWithRetry(url);

            List<String> list = new LinkedList<>();

            while (true) {
                Element block = doc.select(config.getCardMainBlock()).first();
                if (block == null) {
                    return List.of();
                }
                list.addAll(block.select(config.getUrlCard()).stream()
                        .map(element -> element.attr("abs:href"))
                        .toList());

                Element nextPage = doc.select(config.getPage()).first();

                if (nextPage == null) {
                    break;
                }

                String nextPageUrl = nextPage.attr("abs:href");

                doc = getDocWithRetry(nextPageUrl);

            }

            if (list.isEmpty()) {
                throw new NotFoundElementException("Could not find elements in url: " + url);
            }

            return list;
        } catch (RuntimeException e) {
            throw new RequestDocumentException(e.getMessage());
        }

    }


    public OfferEntity getCard(SiteConfig config, String url){
        try {

            Document doc = getDocWithRetry(url);

            if (doc == null) {
                throw new NotFoundElementException("Could not find elements in url: " + url);
            }

            OfferEntity offer = new OfferEntity();


        String price = findValue(doc, config.getPrice());
        if (price == null) {
            throw new NotFoundElementException("Could not find price in url: " + url);
        }

        String cleanedPrice = price
                .replaceAll("[^0-9.]", "")
                .replaceAll("\\.+$", "");


        if (cleanedPrice.isEmpty()) {
            throw new NotFoundElementException("Price is empty after cleaning in url: " + url);
        }

        offer.setPrice(new BigDecimal(cleanedPrice));


            String stock = findValue(doc, config.getStock());
            if (stock != null) {
                offer.setStock(stock);
            }


            String brand = findValue(doc, config.getBrand());
            if (brand != null) {
                offer.setBrand(brand);
            }


            String cardName = findValue(doc, config.getCardName());
            if (cardName == null) {
                throw new NotFoundElementException("Could not find card name in url: " + url);
            }
            offer.setName(cardName);


            String description = findValue(doc, config.getDescription());
            if (description != null) {
                offer.setDescription(description);
            }


            String article = findValue(doc, config.getArticle());
            if (article != null) {
                offer.setArticle(article);
            }
            offer.setSiteArticle(findValue(doc, config.getArticleSite()));

            try {
                String availabilityString = findValue(doc, config.getAvailability());
                if (!availabilityString.equals("")) {
                    offer.setAvailability(availabilityString.equals("true"));
                    if (offer.getAvailability()) {
                        if (config.getUnit() != null) {
                            String unit = findValue(doc, config.getUnit());
                            if (unit != null) {
                                offer.setUnit(Integer.parseInt(unit));
                            }

                        }
                    } else {
                        offer.setUnit(0);
                    }
                }

            }catch (NullPointerException e) {
                log.error(e.getMessage());
            }

            return offer;

        } catch (RuntimeException e) {
            throw new RequestDocumentException(e.getMessage());
        }
    }

    private String findValue(Document doc, ParameterForSearch parameter) {
        try {
            switch (parameter.typeOfSearch()) {
                case HTTP -> {
                    Element el = doc.select(parameter.mark()).first();
                    return el == null ? "" : el.text();
                }
                case SCRIPT -> {
                    Pattern pattern = Pattern.compile(parameter.mark());
                    Matcher matcher = pattern.matcher(doc.html());
                    if (matcher.find()) {
                        return matcher.group(1);
                    }
                    return "";
                }
                case TABLE -> {
                    Element element = doc.select(parameter.mark()).first();
                    for (int i = 0; i < parameter.countParent(); i++) {
                        if(element == null) {
                            return "";
                        }
                        element = element.parent();
                    }

                    if(element == null) {
                        return "";
                    }

                    Element value = element.select(parameter.markParent()).first();
                    return value == null ? "" :value.text();
                }
                case AVAILABILITY -> {
                    Element element = doc.select(parameter.mark()).first();
                    if (element == null) {
                        return "";
                    }
                    if (element.text().equals(parameter.trueValue())) {
                        return "true";
                    } else {
                        return "false";
                    }
                }
            }
        }catch (NullPointerException e) {
            log.error(e.getMessage());
        }

        return "";
    }


    public Document getDocWithRetry(String url) {
        int maxRetries = 5;
        for (int attempt = 1; attempt <= maxRetries; attempt++) {
            try {
                log.info("Attempt {} for URL: {}", attempt, url);

                return Jsoup.connect(url)
                        .userAgent("Mozilla/5.0 (Linux; Android 10; SM-G981B) AppleWebKit/537.36")
                        .header("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8")
                        .get();

            } catch (SocketTimeoutException e) {
                log.info("Timeout on attempt {} for URL: {}", attempt, url);
                if (attempt == maxRetries) {
                    throw new RuntimeException("Failed to load URL after " + maxRetries + " attempts: " + url, e);
                }

                try {
                    Thread.sleep(2000L * attempt);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    throw new RuntimeException("Interrupted during retry delay", ie);
                }

            } catch (IOException e) {
                log.info("Error on attempt {} for URL: {} - {}", attempt, url, e.getMessage());
                if (attempt == maxRetries) {
                    throw new RuntimeException("Failed to load URL: " + url, e);
                }
            }
        }
        return null;
    }

    public static Document getDocWithRealisticBrowser(String url) {
        ChromeDriver driver = null;
        try {
            ChromeOptions options = new ChromeOptions();

            // Опции для максимальной реалистичности
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--disable-blink-features=AutomationControlled");
            options.addArguments("--user-agent=Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36");
            options.addArguments("--window-size=1920,1080");
            options.addArguments("--start-maximized");
            options.addArguments("--disable-extensions");
            options.addArguments("--disable-plugins");
            options.addArguments("--disable-images");

            options.setExperimentalOption("excludeSwitches", new String[]{
                    "enable-automation", "enable-logging"
            });
            options.setExperimentalOption("useAutomationExtension", false);

            driver = new ChromeDriver(options);

            // Удаляем признаки автоматизации
            Map<String, Object> params = new HashMap<>();
            params.put("source", "Object.defineProperty(navigator, 'webdriver', {get: () => undefined})");
            driver.executeCdpCommand("Page.addScriptToEvaluateOnNewDocument", params);

            // Имитируем человеческое поведение
            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            driver.get(url);

            // Случайные задержки как у человека
            Thread.sleep(2000 + (int)(Math.random() * 3000));

            // Прокрутка страницы
            ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight/3)");
            Thread.sleep(1000);
            ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight/2)");
            Thread.sleep(1000);

            String pageSource = driver.getPageSource();
            Document doc = Jsoup.parse(pageSource);

            if (doc.select("meta[name=robots]").attr("content").contains("noindex")) {
                // Пробуем обойти через другой User-Agent
                return tryWithDifferentUserAgent(url);
            }

            return doc;

        } catch (Exception e) {
            throw new RequestDocumentException("Failed with realistic browser");
        } finally {
            if (driver != null) {
                driver.quit();
            }
        }
    }

    private static Document tryWithDifferentUserAgent(String url) {
        String[] userAgents = {
                "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36",
                "Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36",
                "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Edge/120.0.0.0 Safari/537.36"
        };

        for (String userAgent : userAgents) {
            try {
                ChromeOptions options = new ChromeOptions();
                options.addArguments("--headless=new");
                options.addArguments("--no-sandbox");
                options.addArguments("--disable-dev-shm-usage");
                options.addArguments("--user-agent=" + userAgent);

                WebDriver driver = new ChromeDriver(options);
                driver.get(url);
                Thread.sleep(5000);

                String pageSource = driver.getPageSource();
                Document doc = Jsoup.parse(pageSource);
                driver.quit();

                if (!doc.select("meta[name=robots]").attr("content").contains("noindex")) {
                    return doc;
                }
            } catch (Exception e) {
                // Продолжаем пробовать следующий User-Agent
            }
        }
        throw new RequestDocumentException("All User-Agents failed");
    }
}
