create table cart_items
(
    id         BIGINT AUTO_INCREMENT
        primary key,
    cart_id    BINARY(16) not null,
    product_id BIGINT       not null,
    quantity   INT        not null invisible,
    constraint cart_items_carts_id_fk
        foreign key (cart_id) references carts (id)
            on delete cascade,
    constraint cart_items_products_id_fk
        foreign key (product_id) references products (id)
            on delete cascade
);