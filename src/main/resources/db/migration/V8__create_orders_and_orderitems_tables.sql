create table orders
(
    id          BIGINT auto_increment PRIMARY KEY,
    customer_id BIGINT                       not null,
    status      VARCHAR(20)                  not null,
    created_at  DATETIME default (CURTIME()) not null,
    total_price DECIMAL(10, 2)               not null
);

create table order_items
(
    id          BIGINT auto_increment
        primary key,
    order_id    BIGINT         not null,
    product_id  BIGINT         not null,
    unit_price  DECIMAL(10, 2) not null,
    quantity    INT default 1  not null,
    total_price DECIMAL(10, 2) not null,
    constraint order_items_orders_id_fk
        foreign key (order_id) references orders (id)
            on delete cascade,
    constraint order_items_products_id_fk
        foreign key (product_id) references products (id)
);

