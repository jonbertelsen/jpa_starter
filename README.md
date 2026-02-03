# JPA starter-kit

Starter template for working with JPA/Hibernate against PostgreSQL. The code shows how to bootstrap an `EntityManagerFactory`, register entities, and run simple CRUD-style operations.

## Requirements
- Java 17 is recommended.
- Docker is required to run the Testcontainers-based tests.

## Key classes
- `app.config.HibernateConfig` builds a singleton `EntityManagerFactory`, choosing dev settings from `config.properties` or deployed settings from environment variables; defaults to `hibernate.hbm2ddl.auto=create` for easy local seeding.
- `app.config.HibernateEmfBuilder` converts the configuration properties into an `EntityManagerFactory` and wires the entity registry.
- `app.config.EntityRegistry` registers annotated entities (currently `Point`) so Hibernate is aware of them.
- `app.config.HibernateBaseProperties` defines shared Hibernate + HikariCP connection settings used by both dev and deployed profiles.
- `app.entities.Point` is the sample entity used in the demo code with `id`, `x`, and `y` fields.
- `app.Main` demonstrates creating an `EntityManager`, persisting 1,000 `Point` records, and running basic JPQL queries.
- `app.utils.Utils` and `app.exceptions.ApiException` load required properties and surface misconfiguration errors.

## Using `HibernateConfig`
- Local development: set `DB_NAME`, `DB_USERNAME`, and `DB_PASSWORD` in `src/main/resources/config.properties` for a PostgreSQL instance at `jdbc:postgresql://localhost:5432/<db>`. `HibernateConfig` will pick these up automatically.
- Deployment: set environment variables `DEPLOYED=true`, `CONNECTION_STR` (prefix like `jdbc:postgresql://host:port/`), `DB_NAME`, `DB_USERNAME`, and `DB_PASSWORD` so the config builds the correct JDBC URL.
- Entity registration: add new annotated entity classes to `app.config.EntityRegistry` to include them in the generated schema.
- Usage pattern:

```java
EntityManagerFactory emf = HibernateConfig.getEntityManagerFactory();
EntityManager em = emf.createEntityManager();

em.getTransaction().begin();
// ... persist/query entities ...
em.getTransaction().commit();

em.close();
emf.close();
```
