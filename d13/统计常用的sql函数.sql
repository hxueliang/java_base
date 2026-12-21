-- 1 字符串的小函数
-- 1.1 字符串拼接
-- 格式: concat(s1, s2, s3.....);
-- 例如: 查询包含"开"字的部门
select name
from dept
where name like concat('%', '开', '%');

-- 1.2 字符串截取
-- 格式: substr(s, start, len); -- 数据库截取的索引从1开始
-- 例如: 从第二个字符开始截取
select substr(name, 2)
from user;


-- 2 日期有关的小函数
-- 2.1 取出时间某一部分
-- 格式: date(时间列) , year(时间列), month(列) .....
-- 例如: 按照年分组求出每年用户的个数
select year(create_time), count(*)
from user
group by year(create_time);

-- 2.2 获取两段时间的间隔
-- 格式: datediff(大时间, 小时间) 算出时间间隔天数
-- 例如: 求出用户创建的天数
select name,
       create_time,
       datediff(now(), create_time) as '创建天数'
from user;


-- 3 条件判断有关的小函数
-- 3.1 对null判断并且设置默认值
-- 格式: ifnull(列名, 默认值);
-- 效果: 如果当前列的值为null, 使用默认值替换
-- 例如: 聚合函数对null无效, 我们现在需要有效就可以使用这个函数解决
select count(ifnull(job, 0))
from db5.tb_emp;

-- 3.2 双条件的时候使用
-- 格式: if(条件, 值1, 值2); 类似于java的三元运算符
-- 使用场景: 适合情况只有两种的时候可以使用
-- 例如: 查询用户,性别是1显示"男", 0显示"女"
select name,
       if(gender, '男', '女') as '性别'
from user;

-- 3.3 多条件的时候使用
# 格式:
# case
#     when 条件1 then 值1
#     when 条件2 then 值2
#     ...
#     else 值n
# end
-- 使用场景: 适合多条件的情况
-- 例如: 查询所有的线索, 并且显示出线索的状态要求, 显示状态的中文
select name,
       (
           case
               when job = 1 then '班主任'
               when job = 2 then '讲师'
               when job = 3 then '学工主管'
               when job = 4 then '教研主管'
               when job = 5 then '咨询师'
               else '其他'
               end
           ) as job
from db5.tb_emp;
