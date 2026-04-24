# Spring CRM Project - Inlämning 2

This is a Java project that uses the Spring Framework with JdbcTemplate.

The program builds a simple CRM (Customer Relationship Management) system where customer service staff can register customers, log calls, and track actions.

The project is structured in three parts:

* **Del 1** - Mock implementation of `CustomerManagementService` configured with Spring XML beans
* **Del 2** - Wiring of `CallHandlingService` which coordinates `CustomerManagementService` and `DiaryManagementService`
* **Del 3** - Production implementation using JdbcTemplate.

The program creates a customer, records a call with associated actions, and prints all incomplete actions for a given user.

By Gustav Olsson
