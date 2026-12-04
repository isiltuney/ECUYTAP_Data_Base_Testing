# ECUYTAP Database Testing

A small learning project that validates the data of an e-commerce test database (MySQL) using Java, JDBC and JUnit 5.

## Tech Stack
- Java
- Maven
- JUnit 5 (5.8.2)
- MySQL with JDBC (mysql-connector-j 8.0.33)

## Test Database
A local MySQL schema named `ecuytap_automation_db`, created with MySQL Workbench:
- `users`: username, email, password, role
- `products`: product_name, price, stock, category

The database itself is not included in this repository.

## Project Structure
| File | Purpose |
|------|---------|
| `src/main/java/DataBaseTest.java` | JDBC demo run via `main()`: connects to MySQL, runs INSERT / UPDATE / DELETE / SELECT on `users` and lists `products` |
| `src/test/java/UserAndProductTests.java` | JUnit 5 tests with assertions |

## Automated Tests
| Test | What it verifies |
|------|------------------|
| `testProductTableIsNotEmpty` | The `products` table contains at least one record |
| `testUserRoleAndEmail` | The user `otomasyon_kullanicisi` exists with the role `admin` and the expected e-mail |

## How to Run
1. Install MySQL and create the `ecuytap_automation_db` schema with the `users` and `products` tables.
2. Set your MySQL root password as an environment variable named `DB_PASSWORD`.
3. Run the tests from IntelliJ IDEA, or from the terminal:
   ```
   mvn test
   ```

## Next Steps
- Add a `schema.sql` file so the database can be recreated easily.
- Add more tests (negative cases, duplicate users, data validation).
