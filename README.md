# Spring Boot 4.1 gRPC Auto-Configuration Demo

This is a minimal Maven project showing Spring Boot 4.1 gRPC server and client auto-configuration.

## Requirements

- Java 21+
- Maven 3.9+

## Run

```bash
mvn clean spring-boot:run
```

On startup, the app:

1. Starts a gRPC server on port `9090`.
2. Registers `OrderGrpcService` automatically because it extends the generated gRPC base service.
3. Creates a gRPC blocking client stub using `@ImportGrpcClients`.
4. Calls its own gRPC server from `OrderClientRunner`.

Expected startup output includes:

```text
gRPC client call succeeded
Order No: WO26060900003390
Status: PICKING_COMPLETED
Total Qty: 7
```

## Test using grpcurl

```bash
grpcurl -plaintext \
  -d '{"order_no":"WO26060900003390"}' \
  localhost:9090 \
  OrderService/GetOrder
```

Expected response:

```json
{
  "orderNo": "WO26060900003390",
  "status": "PICKING_COMPLETED",
  "totalQty": 7
}
```

## Key files

```text
pom.xml
src/main/proto/order.proto
src/main/resources/application.yml
src/main/java/com/example/grpcdemo/GrpcDemoApplication.java
src/main/java/com/example/grpcdemo/grpc/OrderGrpcService.java
src/main/java/com/example/grpcdemo/client/OrderClientRunner.java
```

## Production notes

For production, do not keep `static://localhost:9090`. Replace it with service discovery or environment-driven config:

```yaml
spring:
  grpc:
    client:
      channel:
        order-service:
          target: static://${ORDER_GRPC_HOST:localhost}:${ORDER_GRPC_PORT:9090}
```

Also consider TLS/mTLS, deadlines, retries, observability, and message size limits before using this in a real distributed system.
