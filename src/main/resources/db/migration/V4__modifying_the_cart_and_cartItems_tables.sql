alter table carts
    alter column id set default ((uuid_to_bin(uuid())));

alter table carts
    modify date_created date default (curdate()) not null;

alter table cart_items
    alter column quantity set default 1;

alter table cart_items
    add constraint cart_items_cart_product_unique
        unique (cart_id, product_id);