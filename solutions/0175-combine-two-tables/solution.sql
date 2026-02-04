# Write your MySQL query statement below
Select Person.firstName, Person.lastName,Address.state,Address.city from Person Left outer join Address on Person.personId=Address.personId;
