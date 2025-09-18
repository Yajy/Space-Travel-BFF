package com.example.bff.config;

import org.springframework.context.annotation.Configuration;

import javax.annotation.PostConstruct;

@Configuration
public class GrpcConfiguration {

    @PostConstruct
    public void configureGrpc() {
        // Set system property to disable gRPC context storage override
        // This fixes the ClassNotFoundException: io.grpc.override.ContextStorageOverride
        // which occurs with Java 21 and gRPC 1.58+
        System.setProperty("io.grpc.Context.failOnContextMissing", "false");
        System.setProperty("io.grpc.Context.enablePropagationWithThread", "false");

        // Disable the problematic context storage override
        System.setProperty("io.grpc.override.ContextStorageOverride", "");
    }
}
