# Digg exercise

To build backend and docker image: 
```
mvn clean install
```

To build frontend docker image:
``` 
cd digg-frontend
docker build -t digg/vue-app .
```

To run the application in docker:
```
docker compose up -d
```

Swagger UI: http://localhost:8080/q/swagger-ui/
Health check: http://localhost:8080/q/health


