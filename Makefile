# Load local overrides from .env (if present) and pass them to every command.
-include .env
export

.PHONY: help run build test lint format check clean db db-up db-down db-reset db-shell db-logs

help:  ## Show all commands
	@grep -E '^[a-zA-Z_-]+:.*?## ' $(MAKEFILE_LIST) | awk 'BEGIN {FS = ":.*?## "}; {printf "  \033[36m%-10s\033[0m %s\n", $$1, $$2}'

run:  ## Start the server on port 8080
	./gradlew run

build:  ## Compile and package
	./gradlew build -x test

test:  ## Run all tests
	./gradlew test

lint:  ## Check style (ktlint + detekt)
	./gradlew lintKotlin detekt

format:  ## Auto-fix style
	./gradlew formatKotlin

check:  ## Lint + detekt + tests (run before a PR)
	./gradlew check

clean:  ## Delete build output
	./gradlew clean

db: db-up  ## Start local Postgres (alias for db-up)

db-up:  ## Start local Postgres
	docker compose up -d postgres

db-down:  ## Stop local Postgres (keeps data)
	docker compose down

db-reset:  ## Delete all local data and start fresh
	docker compose down -v
	docker compose up -d postgres

db-shell:  ## Open psql inside the database
	docker exec -it library-postgres psql -U $${DB_USER:-library} -d library

db-logs:  ## Show Postgres logs
	docker compose logs -f postgres