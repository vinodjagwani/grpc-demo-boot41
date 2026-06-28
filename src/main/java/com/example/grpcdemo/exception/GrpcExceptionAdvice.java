package com.example.grpcdemo.exception;

import io.grpc.Status;
import lombok.extern.slf4j.Slf4j;
import org.springframework.grpc.server.advice.GrpcAdvice;
import org.springframework.grpc.server.advice.GrpcExceptionHandler;

@Slf4j
@GrpcAdvice
public class GrpcExceptionAdvice {

    @GrpcExceptionHandler(IllegalArgumentException.class)
    public Status handleInvalidArgument(final IllegalArgumentException ex) {
        log.warn("Invalid argument: {}", ex.getMessage());
        return Status.INVALID_ARGUMENT.withDescription(ex.getMessage());
    }

    @GrpcExceptionHandler(Exception.class)
    public Status handleGeneric(final Exception ex) {
        log.error("Unhandled gRPC error", ex);
        return Status.INTERNAL.withDescription("Internal server error");
    }
}
