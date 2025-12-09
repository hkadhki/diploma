import parser
from site_configs import Configs
from bd import get_supplier_by_name, get_consumable_by_article, offer_exists
from models import Consumable, Offer, Supplier, Region
import asyncio
from sqlalchemy.orm import sessionmaker
from sqlalchemy import create_engine

DATABASE_URL = "postgresql+psycopg2://postgres:postgres@localhost:5432/postgres"
engine = create_engine(DATABASE_URL)
Session = sessionmaker(bind=engine)
session = Session()


async def main():
    for config in Configs:
        supplier = get_supplier_by_name(session, config["name"])
        catalog_urls = await parser.find_catalog_urls(config)
        card_urls = await parser.find_card_urls(config, catalog_urls)

        tasks = [parser.find_card(config, url) for url in card_urls]

        results = await asyncio.gather(*tasks)

        for res in results:
            consumable = get_consumable_by_article(session, res.article)
            if not consumable:
                consumable = Consumable(
                    name=res.name,
                    article=res.article
                )
                session.add(consumable)


            if offer_exists(session = session, article = res.article, site_article = res.site_article, name=res.name):
                print("Offer already exists " + res.article + " " + res.site_article)
                continue

            res.supplier = supplier
            res.consumable = consumable
            session.add(res)
            session.commit()

            print("Offer записан с id:", res.id)
            print(res.pretty())



asyncio.run(main())