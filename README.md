# Library Management System (Hibernate Core Practice)

Цей проект демонструє створення структури бази даних з використанням Hibernate Core та JPA анотацій.

## Завдання
1. Підключення Hibernate Core, Entity Manager, Validation.
2. Конфігурація через `hibernate.cfg.xml`.
3. Реалізація сутностей зі зв'язками OneToOne, OneToMany, ManyToMany.
4. Розробка DAO.
5. Тестування за допомогою JUnit.

## Структура БД
- `Author` <-> `Book` (One-to-Many)
- `Reader` <-> `LibraryCard` (One-to-One)
- `Reader` <-> `Book` (Many-to-Many)

## Як запустити
1. Переконайтеся, що у вас встановлено JDK 17+.
2. Виконайте `mvn test` (якщо встановлено Maven).
3. Якщо Maven не встановлено, відкрийте проект в IntelliJ IDEA або Eclipse, дочекайтеся завантаження залежностей і запустіть тести в `src/test/java/LibraryTest.java` або клас `src/main/java/Main.java`.

## Технології
- Java 17
- Hibernate 6.4.4.Final
- H2 Database (In-memory)
- JUnit 5
