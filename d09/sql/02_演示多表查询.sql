create database db5;
use db5;

-- 部门管理
create table tb_dept
(
    id          int unsigned primary key auto_increment comment 'ID, 主键',
    name        varchar(10) not null unique comment '部门名称',
    create_time datetime comment '创建时间',
    update_time datetime comment '修改时间'
) comment '部门表';
insert into tb_dept (id, name, create_time, update_time)
values (1, '学工部', now(), now()),
       (2, '教研部', now(), now()),
       (3, '咨询部', now(), now()),
       (4, '就业部', now(), now()),
       (5, '人事部', now(), now());

-- 员工管理
create table tb_emp
(
    id          int unsigned primary key auto_increment comment 'ID,主键',
    username    varchar(20)      not null unique comment '用户名',
    password    varchar(32)      not null comment '密码',
    name        varchar(10)      not null comment '姓名',
    gender      tinyint unsigned not null comment '性别, 1:男, 2:女',
    phone       char(11)         not null unique comment '手机号',
    job         tinyint unsigned comment '职位, 1:班主任,2:讲师,3:学工主管,4:教研主管,5:咨询师',
    salary      int unsigned comment '薪资',
    image       varchar(255) comment '头像',
    entry_date  date comment '入职日期',
    dept_id     int unsigned COMMENT '关联的部门ID',
    create_time datetime comment '创建时间',
    update_time datetime comment '修改时间'
) comment '员工表';

-- 准备测试数据
INSERT INTO tb_emp
VALUES (1, 'shinaian', '123456', '施耐庵', 1, '13309090001', 4, 15000, '01.png', '2000-01-01', 2, '2025-05-27 16:35:33',
        '2025-05-27 16:35:35'),
       (2, 'songjiang', '123456', '宋江', 1, '13309090002', 2, 8600, '01.png', '2015-01-01', 2, '2025-05-27 16:35:33',
        '2025-05-27 16:35:37'),
       (3, 'lujunyi', '123456', '卢俊义', 1, '13309090003', 2, 8900, '01.png', '2008-05-01', 2, '2025-05-27 16:35:33',
        '2025-05-27 16:35:39'),
       (4, 'wuyong', '123456', '吴用', 1, '13309090004', 2, 9200, '01.png', '2007-01-01', 2, '2025-05-27 16:35:33',
        '2025-05-27 16:35:41'),
       (5, 'gongsunsheng', '123456', '公孙胜', 1, '13309090005', 2, 9500, '01.png', '2012-12-05', 2,
        '2025-05-27 16:35:33', '2025-05-27 16:35:43'),
       (6, 'huosanniang', '123456', '扈三娘', 2, '13309090006', 3, 6500, '01.png', '2013-09-05', 1,
        '2025-05-27 16:35:33', '2025-05-27 16:35:45'),
       (7, 'chaijin', '123456', '柴进', 1, '13309090007', 1, 4700, '01.png', '2005-08-01', 1, '2025-05-27 16:35:33',
        '2025-05-27 16:35:47'),
       (8, 'likui', '123456', '李逵', 1, '13309090008', 1, 4800, '01.png', '2014-11-09', 1, '2025-05-27 16:35:33',
        '2025-05-27 16:35:49'),
       (9, 'wusong', '123456', '武松', 1, '13309090009', 1, 4900, '01.png', '2011-03-11', 1, '2025-05-27 16:35:33',
        '2025-05-27 16:35:51'),
       (10, 'lichong', '123456', '林冲', 1, '13309090010', 1, 5000, '01.png', '2013-09-05', 1, '2025-05-27 16:35:33',
        '2025-05-27 16:35:53'),
       (11, 'huyanzhuo', '123456', '呼延灼', 1, '13309090011', 2, 9700, '01.png', '2007-02-01', 2,
        '2025-05-27 16:35:33', '2025-05-27 16:35:55'),
       (12, 'xiaoliguang', '123456', '小李广', 1, '13309090012', 2, 10000, '01.png', '2008-08-18', 2,
        '2025-05-27 16:35:33', '2025-05-27 16:35:57'),
       (13, 'yangzhi', '123456', '杨志', 1, '13309090013', 1, 5300, '01.png', '2012-11-01', 1, '2025-05-27 16:35:33',
        '2025-05-27 16:35:59'),
       (14, 'shijin', '123456', '史进', 1, '13309090014', 2, 10600, '01.png', '2002-08-01', 2, '2025-05-27 16:35:33',
        '2025-05-27 16:36:01'),
       (15, 'sunerniang', '123456', '孙二娘', 2, '13309090015', 2, 10900, '01.png', '2011-05-01', 2,
        '2025-05-27 16:35:33', '2025-05-27 16:36:03'),
       (16, 'luzhishen', '123456', '鲁智深', 1, '13309090016', 2, 9600, '01.png', '2010-01-01', 2,
        '2025-05-27 16:35:33', '2025-05-27 16:36:05'),
       (17, 'liying', '12345678', '李应', 1, '13309090017', 1, 5800, '01.png', '2015-03-21', 1, '2025-05-27 16:35:33',
        '2025-05-27 16:36:07'),
       (18, 'shiqian', '123456', '时迁', 1, '13309090018', 2, 10200, '01.png', '2015-01-01', 2, '2025-05-27 16:35:33',
        '2025-05-27 16:36:09'),
       (19, 'gudasao', '123456', '顾大嫂', 2, '13309090019', 2, 10500, '01.png', '2008-01-01', 2, '2025-05-27 16:35:33',
        '2025-05-27 16:36:11'),
       (20, 'ruanxiaoer', '123456', '阮小二', 1, '13309090020', 2, 10800, '01.png', '2018-01-01', 2,
        '2025-05-27 16:35:33', '2025-05-27 16:36:13'),
       (21, 'ruanxiaowu', '123456', '阮小五', 1, '13309090021', 5, 5200, '01.png', '2015-01-01', 3,
        '2025-05-27 16:35:33', '2025-05-27 16:36:15'),
       (22, 'ruanxiaoqi', '123456', '阮小七', 1, '13309090022', 5, 5500, '01.png', '2016-01-01', 3,
        '2025-05-27 16:35:33', '2025-05-27 16:36:17'),
       (23, 'ruanji', '123456', '阮籍', 1, '13309090023', 5, 5800, '01.png', '2012-01-01', 3, '2025-05-27 16:35:33',
        '2025-05-27 16:36:19'),
       (24, 'tongwei', '123456', '童威', 1, '13309090024', 5, 5000, '01.png', '2006-01-01', 3, '2025-05-27 16:35:33',
        '2025-05-27 16:36:21'),
       (25, 'tongmeng', '123456', '童猛', 1, '13309090025', 5, 4800, '01.png', '2002-01-01', 3, '2025-05-27 16:35:33',
        '2025-05-27 16:36:23'),
       (26, 'yanshun', '123456', '燕顺', 1, '13309090026', 5, 5400, '01.png', '2011-01-01', 3, '2025-05-27 16:35:33',
        '2025-05-27 16:36:25'),
       (27, 'lijun', '123456', '李俊', 1, '13309090027', 5, 6600, '01.png', '2004-01-01', 3, '2025-05-27 16:35:33',
        '2025-05-27 16:36:27'),
       (28, 'lizhong', '123456', '李忠', 1, '13309090028', 5, 5000, '01.png', '2007-01-01', 3, '2025-05-27 16:35:33',
        '2025-05-27 16:36:29'),
       (29, 'songqing', '123456', '宋清', 1, '13309090029', NULL, 5100, '01.png', '2020-01-01', NULL,
        '2025-05-27 16:35:33', '2025-05-27 16:36:31'),
       (30, 'liyun', '123456', '李云', 1, '13309090030', NULL, NULL, '01.png', '2020-03-01', NULL,
        '2025-05-27 16:35:33', '2025-05-27 16:36:31');


/**********************交叉连接**********************/
/**********************案例：查询用户表和部门表中的数据**********************/
select *
from tb_dept,
     tb_emp;


/**********************内连接(查询多张表的交集)**********************/
/*
  显式内连接语法：
    select 字段列表
    from 表1
        [inner] join 表2 on 表1和表2的关联条件
        [inner] join 表3 on 前表和表3的关联条件
  隐式内连接语法：
    select 字段列表
    from 表1, 表2, ...
    where 关联条件;
 */
/**********************案例：查询所有员工的ID，姓名，及所属的部门名称**********************/
-- 显式
select tb_emp.id, tb_emp.name, tb_dept.name
from tb_emp
         inner join tb_dept on tb_emp.dept_id = tb_dept.id;
-- 隐式
select tb_emp.id, tb_emp.name, tb_dept.name
from tb_dept,
     tb_emp
where tb_emp.dept_id = tb_dept.id;


/**********************外连接(查询某一张表的所有以及和其他表的交集陪分)**********************/
/*
  左外：首先要显示出左表的全部，然后使用连接条件匹配右表，能匹配中的就显示，匹配不中的显示为null
    select * from 表1
      left [outer] join 表2 on 连接条件
      left [outer] join 表3 on 连接条件
      ...
      where 其他条件
  右外：首先要显示出右表的全部，然后使用连接条件匹配左表，能匹配中的就显示，匹配不中的显示为null
    select * from 表1
      right [outer] join 表2 on 连接条件
      right [outer] join 表3 on 连接条件
      ...
      where 其他条件
 */
/**********************案例1：查询员工表 所有 员工的姓名, 和对应的部门名称 (左外连接)**********************/
select tb_emp.name, tb_dept.name
from tb_emp
         left outer join tb_dept on tb_emp.dept_id = tb_dept.id;

/**********************案例2：查询部门表 所有 部门的名称, 和对应的员工名称 (右外连接)**********************/
select tb_emp.name, tb_dept.name
from tb_emp
         right outer join tb_dept on tb_emp.dept_id = tb_dept.id;


/**********************子查询**********************/
/*
    子查询，又称为嵌套查询，指的是SQL语句中嵌套select语句，格式如下：
    select * from t1 where column1 = (select column1 from t2)
    子查询外部的语句可以是insert / update / delete / select 的任何一个，最常见的是 select
    根据子查询结果的不同分为：
        1.标量子查询：子查询返回的结果是单个值（数字、字符串、日期等）
        2.列/行子查询：子查询返回的结果是多个值
        3.表子查询：子查询返回的结果是多行多列
    子查询的要点是，先对需求做拆分，明确具体的步骤，然后再逐条编写SQL语句。 最终将多条SQL语句合并为一条
 */

/**********************标量子查询**********************/
/*
    子查询返回的结果是单个值（数字、字符串、日期等），常用的操作符：=  >  < 等
    常用格式：select 字段列表 from 表 where 字段名 = (子查询)
 */

/**********************案例1：查询 最早入职 的员工信息**********************/
-- 1.查询入职最早的日期
select min(tb_emp.entry_date)
from tb_emp;
-- 2.查询入职日期和这个日期相同的员工
select *
from tb_emp
where entry_date = '2000-01-01';
-- 因为步骤的结果是单个值，所以合并以上两步，就是标量子查询
select *
from tb_emp
where entry_date = (select min(tb_emp.entry_date) from tb_emp);
/**********************案例2：查询在 阮小五 入职之后入职的员工信息**********************/
-- 1.查询阮小五的入职日期
select tb_emp.entry_date
from tb_emp
where name = '阮小五';
-- 2.查询入职日期大于阮小五的入职日期
select *
from tb_emp
where tb_emp.entry_date > '2015-01-01';
-- 3.合并
select *
from tb_emp
where tb_emp.entry_date > (select tb_emp.entry_date from tb_emp where name = '阮小五');

/**********************列/行子查询**********************/
/*
    列子查询：结果是单列多行
        使用场景：经常用于多个值的或者关系，可以结合in(列子查询结果)、not in(列子查询结果)
    行子查询：结果是单行多列
        使用场景：经常用于多个值一起做等值判断，(列1, 列2...) = (行子查询结果)、(列1, 列2...) != (行子查询结果)
 */

/**********************案例1：查询 "教研部" 和 "咨询部" 的所有员工信息**********************/
-- 1.查询 "教研部" 和 "咨询部" 的id
select id
from tb_dept
where name in ('教研部', '咨询部');
-- 2.查询 部门id 为 教研部id 或 咨询部id，的员工
select *
from tb_emp
where dept_id in (2, 3);
-- 合并
select *
from tb_emp
where dept_id in (select id from tb_dept where name in ('教研部', '咨询部'));
/**********************案例2：查询与 "李忠" 的薪资 及 职位都相同的员工信息**********************/
-- 1.查询李忠的薪资和职位
select salary, job
from tb_emp
where name = '李忠';
-- 2.查询与李忠的薪资和职位相同的员工
select *
from tb_emp
where (salary, job) = (5000, 5)
  and name != '李忠';
-- 合并
select *
from tb_emp
where (salary, job) = (select salary, job from tb_emp where name = '李忠')
  and name != '李忠';

/**********************表子查询**********************/
/*
    表子查询：结果是多行多列
    一般会将子查询的结果当成一张拟表，再和其他表进行联查
 */
/**********************案例1：获取每个部门中薪资最高的员工信息**********************/
-- 1.按照部门分组，求最高薪资 select dept_id, max(salary) salary from tb_emp group by dept_id;
select dept_id, max(salary) salary
from tb_emp
group by dept_id;
-- 2.
select *
from tb_emp
where salary = (select salary
                from (select dept_id, max(salary) salary
                      from tb_emp
                      group by dept_id) as t1
                where t1.dept_id = tb_emp.dept_id);
/**********************案例2：获取每个部门中薪资大于平均薪资的员工信息**********************/
select *
from tb_emp
where salary > (select salary
                from (select dept_id, avg(salary) salary
                      from tb_emp
                      group by dept_id) as t1
                where t1.dept_id = tb_emp.dept_id);


/**********************练习**********************/
/**********************1. 查询 "教研部" 性别为 男，且在 "2011-05-01" 之后入职的员工信息**********************/
-- 1.
select id
from tb_dept
where name = '教研部';
-- 2.
select *
from tb_emp
where dept_id = (select id from tb_dept where name = '教研部')
  and gender = 1
  and entry_date > '2011-05-01';

/**********************2. 查询工资 低于公司平均工资的 且 性别为男 的员工信息**********************/
-- 1.
select avg(salary) salary
from tb_emp;
-- 2.
select *
from tb_emp
where salary < (select avg(salary) salary from tb_emp)
  and gender = 1;

/**********************3. 查询部门人数超过 7 人的部门名称**********************/
-- 1.
select dept_id
from tb_emp
group by dept_id
having count(*) > 7;
-- 2.
select name
from tb_dept
where id in (select dept_id
             from tb_emp
             group by dept_id
             having count(*) > 7);

/**********************4. 查询在 "2010-05-01" 后入职，且薪资高于 10000 的 "教研部" 员工信息，并根据薪资倒序排序**********************/
-- 1.
select id
from tb_dept
where name = '教研部';
-- 2.
select *
from tb_emp
where entry_date > '2010-05-01'
  and salary > 10000
  and dept_id = (select id
                 from tb_dept
                 where name = '教研部')
order by salary desc;

/**********************5. 查询工资 低于本部门平均工资的员工信息【难】**********************/
-- 1.
select dept_id, avg(salary) salary
from tb_emp
group by dept_id;
-- 2.
select *
from tb_emp
where salary < (select salary
                from (select dept_id, avg(salary) salary
                      from tb_emp
                      group by dept_id) as t1
                where t1.dept_id = tb_emp.dept_id);
