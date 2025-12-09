create table feedbacks
(
    id          bigserial
        primary key,
    comment     text,
    created_at  timestamp(6),
    rating      integer not null
        constraint feedbacks_rating_check
            check ((rating >= 1) AND (rating <= 5)),
    updated_at  timestamp(6),
    writer_id   uuid,
    writer_name varchar(255),
    supplier_id bigint  not null
        constraint fkep2ypf5wjmhs58ewkk8hoad25
            references suppliers_service
);

alter table feedbacks
    owner to postgres;
