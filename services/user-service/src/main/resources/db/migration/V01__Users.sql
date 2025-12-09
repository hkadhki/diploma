create table users
(
    id         uuid        not null
        primary key,
    email      varchar(50) not null
        constraint uk_6dotkott2kjsp8vw4d0m25fb7
            unique,
    first_name varchar(255),
    last_name  varchar(255)
);

alter table users
    owner to postgres;
