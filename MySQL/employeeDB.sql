create database studentDB;
use studentDB;
create table Stu(roll int,name varchar(20),marks int);
insert into stu values(1,'Mahi',90),(2,'Yuvasree',89),
(3,'Karthik',85),(4,'Pavani',80);
select * from stu;

create database employeeDB;
use employeeDB;
create table employee(
    emp_id int,
    emp_name varchar(30),
    department varchar(20),
    salary int
);

insert into employee values(102,'Karthik','HR',45000),
(103,'Mahi','IT',60000),
(104,'Lavanya','Sales',40000),
(105,'Yuvasree','IT',50000);

update employee
set salary = 55000
where emp_name='Yuvasree';


update employee
set department='Admin',
    salary=48000
WHERE emp_id=102;

select * from employee;

delete from employee
where emp_id = 104
limit 1;

select * from employee;
delete from employee
where emp_id = 105
limit 1;

select * from employee;

select emp_name,salary from employee;

select emp_name from employee where salary > 50000;
update employee
set salary=70000
where emp_id=102;
commit;

select * from employee;