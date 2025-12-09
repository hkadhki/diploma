create table search_histories
(
    id          bigserial
        primary key,
    search_text varchar(255),
    search_time timestamp(6),
    user_id     uuid
        constraint fk9i1oto0r8x3ue6kx874rxin5n
            references users
);

alter table search_histories
    owner to postgres;

create table search_results
(
    id                bigserial
        primary key,
    price             numeric(38, 2),
    rating            integer,
    title             varchar(255),
    url               varchar(255),
    search_history_id bigint
        constraint fk28iq3cpooxr0qmjng79bnw4hf
            references search_histories
);

alter table search_results
    owner to postgres;


