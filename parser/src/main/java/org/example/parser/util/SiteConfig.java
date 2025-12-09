package org.example.parser.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.Data;
import lombok.ToString;

import java.io.InputStream;
import java.util.List;


@Data
@ToString
public class SiteConfig {
    private String name;
    private String urlCatalog;
    private String urlFullCatalog;
    private String catalog;
    private String urlCard;
    private String cardMainBlock;
    private String page;
    private ParameterForSearch price;
    private ParameterForSearch stock;
    private ParameterForSearch article;
    private ParameterForSearch articleSite;
    private ParameterForSearch brand;
    private ParameterForSearch cardName;
    private ParameterForSearch description;
    private ParameterForSearch availability;
    private ParameterForSearch unit;

    private static final ObjectMapper mapper = new ObjectMapper();

    public static List<SiteConfig> loadFromResources(String resourcePath) {
        try (InputStream is = SiteConfig.class.getClassLoader().getResourceAsStream(resourcePath)) {
            com.fasterxml.jackson.databind.ObjectMapper mapper = new com.fasterxml.jackson.databind.ObjectMapper();
            return mapper.readValue(is, new com.fasterxml.jackson.core.type.TypeReference<List<SiteConfig>>() {});
        } catch (Exception e) {
            throw new RuntimeException("Failed to load config: " + resourcePath, e);
        }
    }
}
