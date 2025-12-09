from sqlalchemy import (
    create_engine, Column, BigInteger, String, Boolean,
    Text, Numeric, Float, Integer, ForeignKey
)
from rich.console import Console
from rich.table import Table
from sqlalchemy.orm import declarative_base, relationship, sessionmaker

Base = declarative_base()


class Consumable(Base):
    __tablename__ = "consumables"

    id = Column(BigInteger, primary_key=True)
    article = Column(String(255), nullable=False)
    name = Column(String(255))

    offers = relationship("Offer", back_populates="consumable")


class Region(Base):
    __tablename__ = "regions"

    id = Column(BigInteger, primary_key=True)
    name = Column(String(255), unique=True)

    suppliers = relationship("Supplier", back_populates="region")


class Supplier(Base):
    __tablename__ = "suppliers"

    id = Column(BigInteger, primary_key=True)
    delivery_terms = Column(Float)
    name = Column(String(255), unique=True)
    rating = Column(Float)
    region_id = Column(BigInteger, ForeignKey("regions.id"))

    region = relationship("Region", back_populates="suppliers")
    offers = relationship("Offer", back_populates="supplier")



class Offer(Base):
    __tablename__ = "offers"

    id = Column(BigInteger, primary_key=True)
    article = Column(String(255))
    availability = Column(Boolean, default=True)
    brand = Column(String(255))
    description = Column(Text)
    name = Column(String(255), nullable=False)
    price = Column(Numeric(38, 2))
    rating = Column(Float)
    site_article = Column(String(255))
    stock = Column(String(255))
    unit = Column(Integer)

    consumable_id = Column(BigInteger, ForeignKey("consumables.id"))
    supplier_id = Column(BigInteger, ForeignKey("suppliers.id"))

    consumable = relationship("Consumable", back_populates="offers")
    supplier = relationship("Supplier", back_populates="offers")

    def pretty(self):
        console = Console()
        table = Table(title=f"Offer #{self.id}")

        for column in self.__table__.columns:
            table.add_row(column.name, str(getattr(self, column.name)))

        console.print(table)

