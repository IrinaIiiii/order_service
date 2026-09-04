create table if not exists order_items(
    id UUID primary key default gen_random_uuid(),
    product_id UUID not null,
    sku varchar(100) not null,
    product_name varchar(100) not null,
    quantity bigint not null,
    price numeric,
    order_id UUID not null,

    FOREIGN KEY (order_id) REFERENCES orders(id)
);
