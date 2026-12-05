# ECUYTAP Database Testing

A small learning project that validates the data of an e-commerce test database (MySQL) using Java, JDBC and JUnit 5.

## Tech Stack
- Java
- Maven
- JUnit 5 (5.8.2)
- MySQL with JDBC (mysql-connector-j 8.0.33)

## Test Database
A MySQL schema named `ecuytap_automation_db` (created with MySQL Workbench, reproducible with the script below):
- `users`: username, email, password, role
- `products`: product_name, price, stock, category

The schema and sample product data are in `sql/schema.sql`. The `users` table starts empty; the tests create their own test user.

## Project Structure
| File | Purpose |
|------|---------|
| `src/main/java/DataBaseTest.java` | JDBC demo run via `main()`: connects to MySQL, runs INSERT / UPDATE / DELETE / SELECT on `users` and lists `products` |
| `src/test/java/UserAndProductTests.java` | JUnit 5 tests with assertions |
| `sql/schema.sql` | Database and table definitions plus sample product data |

## Automated Tests
| Test | What it verifies |
|------|------------------|
| `testProductTableIsNotEmpty` | The `products` table contains at least one record |
| `testUserRoleAndEmail` | The user `otomasyon_kullanicisi` exists with the role `admin` and the expected e-mail |

## How to Run
1. Install MySQL and create the database by running the script `sql/schema.sql` (`mysql -u root -p < sql/schema.sql`, or open it in MySQL Workbench and execute it).
2. Set your MySQL root password as an environment variable named `DB_PASSWORD`.
3. Run the tests from IntelliJ IDEA, or from the terminal:
   ```
   mvn test
   ```

## Next Steps
- Add more tests (negative cases, duplicate users, data validation).
