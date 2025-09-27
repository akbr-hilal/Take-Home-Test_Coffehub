/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/SQLTemplate.sql to edit this template
 */
/**
 * Author:  hilal
 * Created: Sep 27, 2025
 */
create table if not exists customer (
    id uuid primary key,
    name varchar(120) not null,
    email varchar(150) unique,
    joined_at date default current_date
);


create table if not exists orders (
    id uuid primary key,
    customer_id uuid not null references customer(id),
    order_date date not null,
    status varchar(20) not null,
    total_cents bigint not null default 0
);


create table if not exists order_item (
    id uuid primary key,
    order_id uuid not null references orders(id) on delete cascade,
    product_id uuid not null,
    qty int not null,
    price_cents bigint not null
);
