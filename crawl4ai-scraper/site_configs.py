Alliance = {
    "name":"Alliance",
    "url": "https://alliancesales.ru/catalog/",
    "catalog_blocks": "div.section_item a.dark_link",
    "catalog_find_url": r"\]\(([^)]+)\)",
    "card_find_block": "div.catalog_item_wrapp a.dark_link",
    "next_page_block":"a.flex-next",
    "next_page":r"\[\]\(([^)]+)\)",
    "card_find_url": r"\[[^\]]+\]\(([^)]+)\)",
    "card_blocks" : "h1, .info_item, .tab-content",
    "parameters": {
        "name": r"#\s*([^\n<]*)",
        "article": r"Артикул\s*\|\s*([^\n]*)",
        "article_site": r"Артикул:\s*([^\n<]*)",
        "description": r"Описание\s*\n([^<*]*)",
        "brand": r"Бренд\s*\|\s*\[([^\]]+)\]",
        "price": r"Экономия\s*\n([0-9.,]+)\s*руб",
        "stock": r"руб\./([^\s]+)",
        "availability": r"Есть в наличии"
    }
}

Configs = [
    Alliance
]