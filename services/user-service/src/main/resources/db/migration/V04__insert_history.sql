
INSERT into search_histories(id, search_text, search_time, user_id)
VALUES (1, 'search text1','2025-11-11 19:30:18.000000', '504e7741-64e9-4126-820d-b47d9486cec7' ),
       (2, 'search text2','2025-11-12 19:30:18.000000', '504e7741-64e9-4126-820d-b47d9486cec7' ),
       (3, 'search text2','2025-11-12 19:30:18.000000', '504e7741-64e9-4126-820d-b47d9486cec7' );


INSERT INTO search_results(id, price, rating, title, url, search_history_id)
VALUES (1, 123.12, 5, 'title1', 'url1', 1),
       (2, 234.12, 3, 'title2', 'url2', 1),
       (3, 4.4, 5, 'title3', 'url3', 1),
       (4, 131.12, 3, 'title4', 'url4', 1),
       (5, 11233.12, 5, 'title5', 'url5', 1),
       (6, 1213.12, 4, 'title6', 'url6', 2),
       (7, 23.12, 5, 'title7', 'url7', 2),
       (8, 3.12, 1, 'title8', 'url8', 2),
       (9, 1.12, 5, 'title9', 'url9', 2),
       (10, 1213.12, 2, 'title10', 'url10', 2),
       (11, 1215.12, 5, 'title11', 'url11', 3),
       (12, 1153.2, 5, 'title12', 'url12', 3),
       (13, 75.1, 2, 'title13', 'url13', 3),
       (14, 83.122, 1, 'title14', 'url14', 3),
       (15, 46.1, 5, 'title15', 'url15', 3);

