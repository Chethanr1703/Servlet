Create database MatrimonyDB;
Create table Matrimony( email varchar(20) , 
forWhom varchar(20), Gender varchar(1),
 DOB date , MotherTongue varchar(20), 
 Religion varchar(20), MartialStatus  varchar(20),
 Height int);
 
 desc matrimony;
 
 insert into matrimony values("veeresh@gmail.com","self",'M','2003-01-15',"Kannada","Hindu","Never Married",5);
 
 select * from matrimony