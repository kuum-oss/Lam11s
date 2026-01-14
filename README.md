# 📚 Library Management System (Hibernate Core Practice)

![Java](https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=java)
![Hibernate](https://img.shields.io/badge/Hibernate-6.4.4-blue?style=for-the-badge&logo=hibernate)
![MySQL](https://img.shields.io/badge/MySQL-8.2.0-blue?style=for-the-badge&logo=mysql)
![JUnit 5](https://img.shields.io/badge/JUnit-5-green?style=for-the-badge&logo=junit5)

Цей проект демонструє створення структури бази даних для бібліотечної системи з використанням **Hibernate Core** та **JPA анотацій**.

---

## 🚀 Останні зміни та виправлення
- **MySQL Integration**: Повний перехід на MySQL. Додано автоматичне створення бази даних (`createDatabaseIfNotExist=true`).
- **Dynamic Data**: Виправлено помилки дублікатів (`Duplicate entry`) шляхом використання часових міток (timestamps) для унікальних полів.
- **Robust DAO**: Покращено `GenericDao` для коректної роботи зі станами об'єктів (merge).
- **Driver Compatibility**: Налаштовано сумісність з драйвером MySQL 8.2.0.

---

## 🛠️ Технологічний стек
- **Мова**: Java 17
- **ORM**: Hibernate Core 6.4.4.Final
- **Валідація**: Hibernate Validator
- **БД**: MySQL 8.0+
- **Тестування**: JUnit 5

---

## 🏗️ Структура бази даних
Проект реалізує три типи зв'язків:
1.  **One-to-One**: `Reader` ↔️ `LibraryCard` (Читач та його квиток).
2.  **One-to-Many**: `Author` ➡️ `Book` (Автор та його книги).
3.  **Many-to-Many**: `Reader` ↔️ `Book` (Читачі та книги, які вони читають).

---

## 💻 Як запустити

### 1. Підготовка бази даних
У файлі `hibernate.cfg.xml` або `hibernate.properties` встановлені наступні налаштування:
- **URL**: `jdbc:mysql://127.0.0.1:3306/SQL_Book`
- **Користувач**: `root`
- **Пароль**: `74542474`

*Примітка: База даних `SQL_Book` буде створена автоматично при першому запуску.*

### 2. Запуск проекту
- **Через IDE (IntelliJ IDEA)**:
    1. Відкрийте проект та дочекайтеся завантаження Maven-залежностей.
    2. Запустіть файл `src/main/java/Main.java` для перевірки логів Hibernate.
    3. Запустіть `src/test/java/LibraryTest.java` для виконання тестів.

- **Через термінал**:
    ```bash
    mvn test
    ```

---

## 📸 Візуалізація роботи
![Hibernate Demo](https://media.giphy.com/media/v1.Y2lkPTc5MGI3NjExNHJmZmxieXpsZGR6Z3J6ZzZ6ZzZ6ZzZ6ZzZ6ZzZ6ZzZ6ZzZ6JmVwPXYxX2ludGVybmFsX2dpZl9ieV9pZCZjdD1n/3o7TKMGpxVfV9v6f9u/giphy.gif)
*(Приклад успішного виконання операцій Hibernate)*

---

## 📁 Структура проекту
```text
src/
 ├── main/
 │    ├── java/
 │    │    ├── dao/         # Generic Data Access Object
 │    │    ├── entity/      # JPA Сутності (Author, Book, Reader, Card)
 │    │    ├── util/        # Hibernate Connection Utility
 │    │    └── Main.java    # Точка входу для демонстрації
 │    └── resources/
 │         ├── hibernate.cfg.xml
 │         └── hibernate.properties
 └── test/
      └── java/
           └── LibraryTest.java # JUnit 5 Тести
```
