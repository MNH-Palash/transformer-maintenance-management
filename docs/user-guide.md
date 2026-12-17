# User guide

## Requirements
- Java Development Kit (JDK) 17 or later
- Maven 3.9 or later
- MySQL 8.0 or later

## Database setup
1. Start MySQL.
2. Run `database/schema.sql`.
3. Optionally run `database/sample_data.sql` for clearly labelled demonstration records.

## Configure connection
Set environment variables before launching:
- `TMLM_DB_URL` (default: `jdbc:mysql://localhost:3306/transformer_maintenance`)
- `TMLM_DB_USER` (default: `root`)
- `TMLM_DB_PASSWORD` (default: empty)

Do not commit database passwords or credentials.

## Run
From the project root:

```bash
mvn clean compile exec:java
```

The application opens a desktop window. Use **Register Transformer** to add an equipment record and **Refresh** to reload the table.

## Troubleshooting
- Confirm MySQL is running and the schema has been created.
- Confirm the database user has permissions on `transformer_maintenance`.
- Check the environment variables if your local MySQL credentials differ.
