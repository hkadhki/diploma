import asyncio
import re
from models import Offer

from crawl4ai import AsyncWebCrawler, BrowserConfig, CrawlerRunConfig, CacheMode



async def find_catalog_urls(config):
    browser_config = BrowserConfig(headless=True)
    crawler_config = CrawlerRunConfig(
        cache_mode=CacheMode.BYPASS,
        css_selector=config["catalog_blocks"]
    )

    async with AsyncWebCrawler(config=browser_config) as crawler:
        result = await crawler.arun(url=config["url"], config=crawler_config)
        text = result.markdown
        return re.findall(config["catalog_find_url"], text)






async def parse_catalog(config, catalog_url):

    browser_config = BrowserConfig(headless=True)
    crawler_config = CrawlerRunConfig(
        cache_mode=CacheMode.BYPASS,
        css_selector=config["card_find_block"] + ", " + config["next_page_block"]
    )

    card_urls = []
    url = catalog_url

    async with AsyncWebCrawler(config=browser_config) as crawler:
        while url:
            result = await crawler.arun(url, config=crawler_config)
            text = result.markdown

            card_urls.extend(re.findall(config["card_find_url"], text))

            next_page = re.search(config["next_page"], text)
            url = next_page.group(1) if next_page else None

    return card_urls


async def find_all_cards_async(config, catalog_urls):

    tasks = [asyncio.create_task(parse_catalog(config, url)) for url in catalog_urls]
    results = await asyncio.gather(*tasks)

    all_card_urls = [url for sublist in results for url in sublist]
    return all_card_urls



async def find_card_urls(config, catalog_urls):
    browser_config = BrowserConfig(headless=True)
    crawler_config = CrawlerRunConfig(
        cache_mode=CacheMode.BYPASS,
        css_selector=config["card_find_block"] + ", " + config["next_page_block"]
    )

    card_urls = []

    for catalog_url in catalog_urls:
        url = catalog_url
        while True:
            async with AsyncWebCrawler(config=browser_config) as crawler:
                result = await crawler.arun(url, config=crawler_config)
                text = result.markdown

                card_urls.extend(re.findall(config["card_find_url"], text))
                next_page = re.search(config["next_page"], text)

                if next_page is None:
                    break

                url = next_page.group(1)

            break
        break

    return card_urls


async def find_card(config, card_url):
    params = {}

    browser_config = BrowserConfig(
      headless=True
    )

    crawler_config = CrawlerRunConfig(
        cache_mode=CacheMode.BYPASS,
        css_selector=config["card_blocks"]
    )

    async with AsyncWebCrawler(config=browser_config) as crawler:
        result = await crawler.arun(
            url= card_url,
            config=crawler_config
        )

        text = result.markdown

        for key, pattern in config["parameters"].items():
            match = re.search(pattern, text)

            if not match:
                params[key] = None
            else:
                if match.lastindex and match.lastindex >= 1:
                    params[key] = match.group(1)
                else:
                    params[key] = match.group()

    name = params.get("name")
    article = params.get("article")
    article_site = params.get("article_site")
    description = params.get("description")
    brand = params.get("brand")
    price = params.get("price")
    stock = params.get("stock")
    availability = params.get("availability")

    if price:
        price = float(price.replace(",", "."))

    if availability:
        availability = True
    else:
        availability = False


    offer = Offer(
        name=name,
        article=article,
        site_article=article_site,
        description=description,
        brand=brand,
        price=price,
        stock=stock,
        availability=availability
    )

    return offer
