/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/SQLTemplate.sql to edit this template
 */
/**
 * Author:  hilal
 * Created: Sep 27, 2025
 */

create table if not exists category (
  id uuid primary key,
  name varchar(100) not null,
  created_at timestamptz default now()
);

create table if not exists product (
  id uuid primary key,
  name varchar(150) not null,
  price_cents bigint not null,
  category_id uuid not null references category(id),
  is_active boolean default true,
  created_at timestamptz default now()
);

