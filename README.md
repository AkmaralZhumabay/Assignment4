# Assignment 4 — Student Course Registration (SOLID + Advanced OOP)

## Overview
Console-based Java application that manages Students, Courses, and Enrollments using JDBC + PostgreSQL.
Project demonstrates layered architecture, SOLID principles, and advanced Java features.

## Entities
- Student (id, name, email) + Address (composition)
- Course (id, name, credits)
- Enrollment (many-to-many bridge between Student and Course)

## Architecture (SOLID)
- Controller: only coordinates calls / prints output
- Service: validation + business rules
- Repository: only SQL/JDBC
- Utils: sorting + reflection
- Custom exceptions: clean error handling

## Advanced OOP Features
- Abstract class: BaseEntity
- Inheritance: Student and Course extend BaseEntity
- Interfaces: Printable, Schedulable, Validatable<T> (with default + static methods)
- Generics: CrudRepository<T>, Validatable<T>
- Lambdas: sorting using Comparator lambdas
- Reflection/RTTI: prints fields and methods of a class

## Database
Run `resources/schema.sql` in PostgreSQL database (example name: university).
Tables: students, addresses, courses, enrollments.

## How to Run
1. Create database `university`
2. Run `resources/schema.sql`
3. Set DB credentials in `DatabaseConnection.java`
4. Run `Main.java`

## Screenshots
Screenshots are stored in `docs/screenshots/`:
- CRUD output
- Validation error output
- Duplicate error output
- Reflection output
- Sorted list output
