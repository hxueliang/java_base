-- 创建餐厅表
create table restaurant
(
    id      int primary key auto_increment comment '餐厅id',
    name    varchar(20) not null comment '餐厅名称',
    address varchar(20) not null comment '餐厅地址'
);

-- 创建菜品表
create table dish
(
    id   int primary key auto_increment comment '菜品id',
    name varchar(20) not null comment '菜品名称'
);

-- 创建餐厅和菜品之间的关系表
create table restaurant_dish
(
    restaurant_id int            not null comment '餐厅id',
    dish_id       int            not null comment '菜品id',
    price         decimal(10, 2) not null comment '价格',
    primary key (restaurant_id, dish_id) comment '联合主键'
    -- 添加外键约束
    -- foreign key (restaurant_id) references restaurant(id),
    -- foreign key (dish_id) references dish(id)
) comment '餐厅和菜品之间的关系表';

-- 添加餐厅数据
insert into restaurant (name, address)
values ('餐厅1', '地址1'),
       ('餐厅2', '地址2'),
       ('餐厅3', '地址3');

-- 添加菜单数据
insert into dish (name)
values ('菜品1'),
       ('菜品2'),
       ('菜品3'),
       ('菜品4'),
       ('菜品5'),
       ('菜品6');

-- 添加餐厅和菜品之间的关系数据

insert into restaurant_dish (restaurant_id, dish_id, price)
values (1, 1, 10.00),
       (1, 2, 12.00),
       (1, 3, 15.00),

       (2, 1, 20.00),
       (2, 3, 25.00),
       (2, 5, 25.00),

       (3, 1, 30.00),
       (3, 4, 30.00),
       (3, 6, 30.00);
