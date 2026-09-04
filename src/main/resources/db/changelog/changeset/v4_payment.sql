-- create table if not exists users(
--                                     id bigint primary key generated always as identity,
--                                     first_name varchar(50) not null,
--     last_name varchar(50) not null,
--     email varchar(100) not null,
--     role varchar(50) not null,
--     photo varchar(100),
--     password varchar(50) not null,
--     create_date timestamp,
--     update_date timestamp
--
--     );

create table if not exists payment(
    id UUID primary key default gen_random_uuid(),
    order_id UUID not null,
    amount numeric  not null,
    payment_status varchar(50) not null,
    create_date timestamp not null,

    FOREIGN KEY (order_id) REFERENCES orders(id)
);

