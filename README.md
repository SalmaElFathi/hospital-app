 Hospital Management System

A web-based Hospital Management System built with Spring Boot, Thymeleaf, Hibernate (JPA), Spring Security, and MySQL.
This project provides a secure and user-friendly platform to manage hospital operations such as patient records, doctors, and consultations.

** Features

 -Patient Management — add, edit, list, and delete patients.

 -User Authentication & Authorization — managed through Spring Security (roles: USER, ADMIN).

 -Role-based access control — Admin users can manage data; normal users can only view.

 -Database Integration — with MySQL using Spring Data JPA / Hibernate.

 -Dynamic Web Interface — built with Thymeleaf templates.

 -Custom Account Service — handles user creation, role assignment, and password encryption.

 -BCrypt Password Encoding for secure credentials.

 -Automatic data initialization via CommandLineRunner.