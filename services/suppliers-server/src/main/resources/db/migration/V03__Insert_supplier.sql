INSERT INTO regions_service(id, name)
VALUES (1, 'Москва'),
       (2, 'Cанкт-Петербург');

INSERT into suppliers_service(id, created_at, description, review_count, name, rating, updated_at, region_id)
VALUES (1, '2025-11-12 19:30:18.000000', 'desc', 5, 'Alliance', 3 , '2025-11-12 19:30:18.000000', 1 ),
       (2, '2025-11-12 19:30:18.000000', 'desc', 5, 'MedMart', 3 , '2025-11-12 19:30:18.000000', 1 ),
       (3, '2025-11-12 19:30:18.000000', 'desc', 5, 'Мед техника №7', 3 , '2025-11-12 19:30:18.000000', 2 )