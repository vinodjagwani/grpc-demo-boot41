package com.example.grpcdemo;

import com.example.grpcdemo.proto.OrderServiceGrpc;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.grpc.client.ImportGrpcClients;

@SpringBootApplication
@ImportGrpcClients(
    target = "order-service",
    types = OrderServiceGrpc.OrderServiceBlockingStub.class
)
public class GrpcDemoApplication {

    public static void main(final String... args) {
        SpringApplication.run(GrpcDemoApplication.class, args);
    }
}
