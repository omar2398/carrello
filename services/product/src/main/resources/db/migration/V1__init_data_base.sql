create sequence if not exists category_seq increment by 10;
create sequence if not exists product_seq increment by 10;

create table if not exists category(
    id bigint not null primary key default nextval('category_seq'),
    description varchar(255),
    name varchar(255)
);

create table if not exists product(
    id bigint not null primary key default nextval('product_seq'),
    description varchar(255),
    name varchar(255),
    price numeric,
    available_quantity int,
    category_id bigint references category(id) on delete cascade
);