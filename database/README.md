# Database setup and preservation

## Existing BankEase installation

1. Do not drop or recreate `bankease`.
2. Back it up first:

   ```powershell
   mysqldump -u root -p bankease > bankease_backup_before_upgrade.sql
   ```
3. Confirm that the backup exists and inspect the current schema/data.
4. Configure `DB_PASSWORD` in IntelliJ.
5. Start BankEase. Hibernate is configured with `ddl-auto=update` and will add the new application-request and notification tables where needed.
6. Verify that existing users, accounts and transactions remain available.

## New local installation only

```sql
CREATE DATABASE IF NOT EXISTS bankease;
```

Then start the application. Hibernate creates the mapped tables.

There are deliberately no `DROP DATABASE`, `DROP TABLE` or destructive reset commands in this folder.
