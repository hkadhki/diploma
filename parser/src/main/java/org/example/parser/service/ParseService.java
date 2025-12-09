package org.example.parser.service;

import lombok.extern.slf4j.Slf4j;
import org.example.parser.exceptions.NotFoundElementException;
import org.example.parser.exceptions.RequestDocumentException;
import org.example.parser.model.ConsumableEntity;
import org.example.parser.model.OfferEntity;
import org.example.parser.model.RegionEntity;
import org.example.parser.model.SupplierEntity;
import org.example.parser.repository.ConsumableRepository;
import org.example.parser.repository.OfferRepository;
import org.example.parser.repository.RegionRepository;
import org.example.parser.repository.SupplierRepository;
import org.example.parser.util.FlexibleParser;
import org.example.parser.util.SiteConfig;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.*;

@Slf4j
@Service
public class ParseService {

    private final OfferRepository offerRepository;
    private final SupplierRepository supplierRepository;
    private final ConsumableRepository consumableRepository;
    private final FlexibleParser parser;

    private final List<SiteConfig> configs;




    public ParseService(OfferRepository offerRepository, SupplierRepository supplierRepository, ConsumableRepository consumableRepository) {
        this.offerRepository = offerRepository;
        this.supplierRepository = supplierRepository;
        this.consumableRepository = consumableRepository;
        parser = new FlexibleParser();

        configs = SiteConfig.loadFromResources("config/a.json");
    }


    public String parse() throws IOException {

        for (SiteConfig siteConfig : configs) {
            Optional<SupplierEntity> supplier = supplierRepository.findByName(siteConfig.getName());

            if (supplier.isEmpty()) {
                log.warn("Supplier not found: {}", siteConfig.getName());
                continue;
            }

            List<String> catalog;

            if(siteConfig.getUrlFullCatalog() != null) {
                catalog = List.of(siteConfig.getUrlFullCatalog());
            }else {
                catalog = parser.getUrlCatalog(siteConfig);
            }

            for (String url : catalog) {

                List<String> cardUrls;
                try {
                    cardUrls = parser.getUrlCard(siteConfig, url);
                }catch (RequestDocumentException e){
                    log.error("Error parsing url: {}", url);
                    continue;
                }

                for (String cardUrl : cardUrls) {

                    try {
                        OfferEntity offer = parser.getCard(siteConfig, cardUrl);
                        if(offerRepository.existsByNameAndSupplier(offer.getName(), supplier.get())) {
                            continue;
                        }
                        offer.setSupplier(supplier.get());

                        Optional<ConsumableEntity> consumableEntityOptional = consumableRepository.findByArticle(offer.getArticle());

                        if(consumableEntityOptional.isPresent()) {
                            offer.setConsumable(consumableEntityOptional.get());
                        }else{
                            ConsumableEntity consumableEntity = new ConsumableEntity();
                            consumableEntity.setArticle(offer.getArticle());
                            consumableEntity.setName(offer.getName());
                            ConsumableEntity savedConsumableEntity = consumableRepository.save(consumableEntity);
                            offer.setConsumable(savedConsumableEntity);

                            log.info("Successfully saved consumable: {}", offer.getName());
                        }

                        offerRepository.save(offer);
                        log.info("Successfully saved offer: {}", offer.getName());
                    }catch (NullPointerException | NotFoundElementException | RequestDocumentException e) {
                        log.warn(e.getMessage());
                        continue;
                    }

                    try {
                        Thread.sleep(300);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }

            }


        }
        return " ";
    }
}
