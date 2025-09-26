.PHONY: up down build run test
up:
	docker compose up -d
down:
	docker compose down -v
build:
	./mvnw -q -DskipTests package
run:
	./mvnw -q spring-boot:run
test:
	./mvnw -q test
