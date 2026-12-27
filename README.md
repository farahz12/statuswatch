# StatusWatch

StatusWatch keeps a list of websites to monitor. It is the base application for my Cloud and DevOps projects.

**Current version:** a REST API that lists, adds and deletes websites.
**Next step:** a worker that checks each website every minute and opens an incident after 3 failures.

## Tech stack

Java 21, Spring Boot, MySQL 8.4, Docker

## Run locally

You need Java 21, Maven and Docker.

1. Create your configuration, then change the passwords in `.env`:

```bash
cp .env.example .env
```

`MYSQL_PASSWORD` and `DB_PASSWORD` must be identical.

2. Start MySQL and wait until it is ready:

```bash
docker run -d --name sw-db --env-file .env \
  -p 127.0.0.1:3306:3306 \
  -v sw_db:/var/lib/mysql mysql:8.4
```

3. Start the API:

```bash
set -a; source .env; set +a
mvn spring-boot:run
```

4. Optional: once the API has started, add sample data from another terminal:

```bash
docker exec -i sw-db sh -c 'mysql -u"$MYSQL_USER" -p"$MYSQL_PASSWORD" "$MYSQL_DATABASE"' < db/seed.sql
```

## API

| Method | Route | Success | Errors |
|---|---|---|---|
| GET | `/monitors` | 200 | |
| POST | `/monitors` | 201 | 400 invalid or forbidden URL, 409 duplicate |
| DELETE | `/monitors/{id}` | 204 | 404 not found |
| GET | `/actuator/health` | 200 | 503 if the database is down |

## Examples

```bash
# List websites: 200
curl -i localhost:8080/monitors

# Add a website: 201, or 409 if it already exists
curl -i -X POST localhost:8080/monitors -H 'Content-Type: application/json' \
  -d '{"name":"Test site","url":"http://site-test"}'

# Forbidden address: 400
curl -i -X POST localhost:8080/monitors -H 'Content-Type: application/json' \
  -d '{"name":"Forbidden","url":"http://localhost:3306"}'

# Delete a website: 204, or 404 if it does not exist
curl -i -X DELETE localhost:8080/monitors/1

# Health check: 200
curl -i localhost:8080/actuator/health
```

## Security

Only the hosts listed in `ALLOWED_HOSTS` are accepted. This reduces the risk of SSRF, where a user makes the server call internal services.

## Limitations

- No authentication yet: run it on your own computer only.
- The websites are not checked yet.