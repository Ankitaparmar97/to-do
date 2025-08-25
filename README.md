# to-do

## Database creation guide
See the [README.md](schema/README.md) for database before running this todo app.

## Run the to-do app
```bash
cd to-do
mvn spring-boot:run
```

## Curl commands

### Create list
```bash
curl -X POST http://localhost:8080/api/lists \
     -H "Content-Type: application/json" \
     -d '{
           "name": "My First List"
         }'
```

### Create To-DO
```bash
curl -X POST http://localhost:8080/api/todos \
     -H "Content-Type: application/json" \
     -d '{
           "name": "Finish Homework",
           "time": "2025-08-23",
           "list": { "id": 1 }
         }'
```