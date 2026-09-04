create table if not exists orders(
    id UUID primary key default gen_random_uuid(),
    customer_id UUID not null,
    total_amount numeric,
    create_date timestamp not null,
    update_date timestamp,
    order_status varchar(20) not null,

    FOREIGN KEY (customer_id) REFERENCES customers(id)
);