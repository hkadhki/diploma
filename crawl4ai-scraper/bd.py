from models import Consumable, Offer, Supplier
from sqlalchemy.orm import Session
from sqlalchemy import or_

def get_supplier_by_name(session, name: str):
    return session.query(Supplier).filter_by(name=name).first()


def get_consumable_by_article(session, article: str):
    return session.query(Consumable).filter_by(article=article).first()


def get_offer_by_fields(session: Session, article=None, site_article=None, name=None):

    query = session.query(Offer)

    filters = []
    if article:
        filters.append(Offer.article == article)
    if site_article:
        filters.append(Offer.site_article == site_article)
    if name:
        filters.append(Offer.name == name)

    if not filters:
        return None

    return query.filter(or_(*filters)).first()


def offer_exists(session, article=None, site_article=None, name=None):
    filters = []
    if article:
        filters.append(Offer.article == article)
    if site_article:
        filters.append(Offer.site_article == site_article)
    if name:
        filters.append(Offer.name == name)

    if not filters:
        return False  # Если параметры не переданы, считаем, что запись не существует

    return session.query(Offer).filter(or_(*filters)).first() is not None