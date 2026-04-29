alter table orders
    alter column created_at set default (current_timestamp);
alter table orders
    add constraint orders_users_id_fk
        foreign key (customer_id) references users (id);

alter table order_items
    alter column quantity drop default;

alter table order_items
    drop foreign key order_items_orders_id_fk;

alter table order_items
    add constraint order_items_orders_id_fk
        foreign key (order_id) references orders (id);
