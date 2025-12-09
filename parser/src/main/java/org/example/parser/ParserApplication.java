package org.example.parser;

import org.example.parser.util.FlexibleParser;
import org.example.parser.util.SiteConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.IOException;
import java.util.List;


@SpringBootApplication
public class ParserApplication {

    public static void main(String[] args) throws IOException {
        SpringApplication.run(ParserApplication.class, args);

            FlexibleParser parser = new FlexibleParser();
            SiteConfig siteConfig = SiteConfig.loadFromResources("config/a.json").get(0);
            System.out.println(siteConfig.getCatalog());

            System.out.println(parser.getUrlCatalog(siteConfig));
            //System.out.println(parser.getCard(siteConfig, "https://www.medkv.ru/lotok-medicinskiy-pryamougolnyy-s-kryshkoy-medikon-lmprk-260-art-20311-aisi-304.html"));

        }


}
