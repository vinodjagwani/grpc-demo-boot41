package com.example.grpcdemo.client;

import com.example.grpcdemo.proto.GetOrderRequest;
import com.example.grpcdemo.proto.GetOrderResponse;
import com.example.grpcdemo.proto.OrderServiceGrpc;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Slf4j
@RequiredArgsConstructor
@Component
public class OrderClientRunner implements ApplicationRunner {

    private final OrderServiceGrpc.OrderServiceBlockingStub orderStub;

    @Override
    public void run(final ApplicationArguments args) {
        final GetOrderResponse response = orderStub.getOrder(
                GetOrderRequest.newBuilder()
                        .setOrderNo("WO26060900003390")
                        .build()
        );

        log.info("gRPC client call succeeded");
        log.info("Order No: {}", response.getOrderNo());
        log.info("Status: {}", response.getStatus());
        log.info("Total Qty: {}", response.getTotalQty());
    }
}
