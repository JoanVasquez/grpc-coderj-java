# gRPC CoderJ Tutorial

A Java-based gRPC tutorial project demonstrating various gRPC communication patterns including unary, server streaming, and client streaming.

## Project Structure

```
src/main/
├── java/
│   ├── calculation/          # Calculator service implementation
│   ├── greeting/            # Greeting service implementation
│   └── com/coderj/grpc/     # Main application
└── proto/                   # Protocol Buffer definitions
    ├── calculation/
    ├── greeting/
    └── dummy.proto
```

## Services

### Greeting Service
- **Unary RPC**: `greet()` - Simple request-response
- **Server Streaming**: `greetManyTimes()` - Server sends multiple responses
- **Client Streaming**: `longGreet()` - Client sends multiple requests

### Calculation Service
- Mathematical operations using gRPC

## Prerequisites

- Java 8 or higher
- Gradle

## Building the Project

```bash
./gradlew build
```

## Running the Services

### Start the Greeting Server
```bash
./gradlew run -PmainClass=greeting.server.GreetingServer
```

### Start the Calculation Server
```bash
./gradlew run -PmainClass=calculation.server.CalculationServer
```

### Run Clients
```bash
# Greeting client
./gradlew run -PmainClass=greeting.client.GreetingClient

# Calculation client
./gradlew run -PmainClass=calculation.client.CalculationClient
```

## Dependencies

- gRPC Java: 1.75.0
- Protocol Buffers: 3.25.5
- JUnit 5 for testing

## Generated Code

Protocol buffer files are automatically compiled to Java classes during the build process and placed in `build/generated/source/`.