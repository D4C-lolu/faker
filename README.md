# Faker

A Spring Boot application for defining data models and generating large Excel files populated with realistic fake data — built to simplify and scale the testing of template imports.

> ⚠️ This repository contains the **API only**. Frontend and other services are maintained separately.

---

## What It Does

Faker gives teams a self-service way to generate realistic, high-volume test data without writing scripts or manually crafting spreadsheets. You define your data model through the API, configure field rules, and generate a ready-to-import `.xlsx` file on demand.

**Core capabilities:**

- **Model management** — Create and manage reusable data models that map to your import templates
- **Field configuration** — Define fields with types, constraints, and mark them as required or optional
- **Bulk generation** — Generate thousands of rows of realistic fake data in seconds
- **Excel export** — Output is a standards-compliant `.xlsx` file ready for import testing

---

## Tech Stack

- **Java** + **Spring Boot**
- **Apache POI** — Excel file generation
- **DataFaker** — Realistic fake data generation

---

## Getting Started

### Prerequisites

- Java 25+
- Maven

### Run Locally
```bash
git clone https://github.com/D4C-lolu/faker.git
cd faker
./mvnw spring-boot:run
```

---

## Core Concepts

### Models

A **Model** represents the structure of a data entity — essentially the schema of your import template. Each model has a name and a collection of fields.

### Fields

Each field belongs to a model and defines:

- **Name** — The column header in the generated Excel file
- **Type** — The kind of fake data to generate (e.g. `name`, `email`, `date`, `number`, `uuid`, etc.)
- **Required** — Whether the field must always have a value

---

## Roadmap

- [ ] Authentication & user accounts
- [ ] Saved generation history
- [ ] Custom field value ranges and constraints
- [ ] Relationships between models (foreign key-style fields)
- [ ] CSV export option
- [ ] OpenAPI / Swagger docs

---

## Contributing

This project is under active development. If you'd like to contribute, open an issue or submit a pull request.

## License

[MIT](LICENSE)