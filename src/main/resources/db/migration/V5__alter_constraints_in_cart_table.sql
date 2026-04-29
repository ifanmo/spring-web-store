alter table carts
    alter column id set default ((uuid_to_bin(uuid())));

alter table carts
    modify date_created date default (curdate()) not null;
