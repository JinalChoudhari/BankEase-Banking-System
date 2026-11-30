# Fresh BankEase project – setup guide

This is a standalone BankEase source project. It does not require the earlier BankEase code folder.
It uses Java 17, Spring Boot 3.4.5, Thymeleaf, Spring Security, Spring Data JPA and MySQL.

## Database choice

The project is configured to use a MySQL database named `bankease`.

### If you want to keep using your existing BankEase database
1. Back it up before running this new application:
   ```powershell
   mysqldump -u root -p bankease > bankease_backup_before_fresh_project.sql
   ```
2. Set `DB_PASSWORD` in IntelliJ Run > Edit Configurations > Environment variables.
3. Run the application. Hibernate uses `ddl-auto=update`; it does not intentionally drop existing tables.
4. Verify the existing users, accounts and transactions after startup.

### If you want a completely separate, empty test database
1. Create a different database, for example:
   ```sql
   CREATE DATABASE bankease_fresh;
   ```
2. Set `DB_URL` in IntelliJ to:
   `jdbc:mysql://localhost:3306/bankease_fresh?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true`
3. Set `DB_PASSWORD` and run the application. Hibernate creates the mapped tables.

## IntelliJ setup
1. Extract the ZIP.
2. IntelliJ IDEA > Open > select the `BankEase_Fresh_Project` folder (the folder containing `pom.xml`).
3. Allow Maven dependencies to load.
4. Open Run > Edit Configurations.
5. Select the `BankEaseApplication` run configuration and set:
   - Main class: `com.bankease.BankEaseApplication`
   - Environment variable: `DB_PASSWORD=your_mysql_password`
   - Optional: `DB_URL=...` and `DB_USERNAME=root`
6. Run `BankEaseApplication.java`.
7. Open `http://localhost:8081`.

## Initial administrator
If the selected database does not already contain `admin@bankease.com`, the application creates:
- Email: `admin@bankease.com`
- Initial password: `Admin@123`

The bootstrap does not overwrite an existing administrator password. Change the initial password after first login.

Customers can register through the Register page.

## Important
- Do not use real banking data or real money. This is an educational demonstration project.
- Do not commit your database password or `.env` file to GitHub.
- The project has not been built or runtime-tested in this execution environment because Maven is unavailable here. Import it into IntelliJ, let Maven resolve dependencies, then run and test locally.
