package com.example.grpcdemo.grpc;

import com.example.grpcdemo.proto.GetOrderRequest;
import com.example.grpcdemo.proto.GetOrderResponse;
import com.example.grpcdemo.proto.OrderServiceGrpc;
import io.grpc.stub.StreamObserver;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.grpc.server.service.GrpcService;

@Slf4j
@GrpcService
public class OrderGrpcService extends OrderServiceGrpc.OrderServiceImplBase {

    @Override
    public void getOrder(
            final GetOrderRequest request,
            final StreamObserver<GetOrderResponse> responseObserver
    ) {
        final String orderNo = request.getOrderNo();
        log.info("Fetching order: {}", orderNo);

        if (StringUtils.isBlank(orderNo)) {
            throw new IllegalArgumentException("order_no is required");
        }

        final GetOrderResponse response = GetOrderResponse.newBuilder()
                .setOrderNo(orderNo)
                .setStatus("PICKING_COMPLETED")
                .setTotalQty(7)
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}
