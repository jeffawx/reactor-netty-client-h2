# Reactor Netty Client H2

### Start the Server
```bash
./gradlew bootRun
```

The server will start on `http://localhost:8080`

### Test the Echo Endpoint
```bash
curl "http://localhost:8080/echo?message=hello"
```

### Run the Client Test
```bash
./gradlew test --tests TestClient
```
