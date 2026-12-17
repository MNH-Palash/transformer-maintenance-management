# Database design

The schema contains three principal entities:

- `transformers`: equipment identity, location, capacity and status.
- `maintenance_records`: maintenance events linked to a transformer.
- `load_readings`: dated load and voltage observations linked to a transformer.

Both child tables use foreign keys to prevent orphan records. Prepared statements are used by the Java data-access classes.

Do not insert real customer, grid, employee or employer-confidential information into this demonstration.
