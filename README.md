# Transformer Maintenance Management (Independent Demonstration)

An independently developed Java and MySQL desktop demonstration for transformer equipment registration and maintenance-related data management.

> **Important:** This is a new educational portfolio project inspired by general subject areas in transformer maintenance and load management. It is not the original BREB TMLM software, does not contain its source code, and does not claim to reproduce the original production system. Any historical involvement in the original programme should be described separately and accurately.

## Project objectives
- Maintain a structured register of transformer equipment.
- Provide a foundation for recording maintenance events.
- Provide a foundation for storing dated load readings.
- Demonstrate Java desktop development and relational database design.

## Technology
- Java 17+
- Java Swing
- MySQL 8+
- JDBC
- Maven

## Current features
- Display transformer equipment records.
- Register new transformer records.
- Validate required fields and capacity.
- Persist data using JDBC prepared statements.

## Planned features
- Maintenance history interface.
- Load reading interface.
- Search and filtering.
- Reporting and CSV export.

## Project structure
```text
database/                 SQL schema and illustrative data
docs/                     System and user documentation
src/main/java/            Java application source
pom.xml                   Maven build configuration
```

## Getting started
See [docs/user-guide.md](docs/user-guide.md) for setup and run instructions.

## Data and security
The sample records are fictional and for demonstration only. Do not upload confidential employer information, personal data, credentials, or proprietary source code. Configure database credentials through environment variables.

## Attribution and contribution statement
This repository is an independent demonstration project. Before publishing, the account owner should review the implementation, confirm that it accurately reflects their skills, and add an accurate personal contribution statement. Do not claim authorship of the original BREB TMLM production software through this repository.

## License
No license has been selected. Add a license only after the repository owner decides how the code may be reused.
