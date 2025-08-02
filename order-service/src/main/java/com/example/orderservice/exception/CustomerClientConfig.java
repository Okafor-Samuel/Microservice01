package com.example.orderservice.exception;

import com.fasterxml.jackson.databind.ObjectMapper;
import feign.Util;
import feign.codec.ErrorDecoder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.IOException;
import java.io.InputStreamReader;

@Configuration
public class CustomerClientConfig {

    @Bean
    public ErrorDecoder errorDecoder() {
        return (methodKey, response) -> {
            try {
                if (response.body() == null) {
                    return new RuntimeException("No response body");
                }

                // Use InputStreamReader for proper Reader type
                String body = Util.toString(new InputStreamReader(response.body().asInputStream()));
                ObjectMapper objectMapper = new ObjectMapper();
                objectMapper.findAndRegisterModules();

                CustomProblemDetail problemDetail = objectMapper.readValue(body, CustomProblemDetail.class);

                if (response.status() == 404 && "CUSTOMER_NOT_FOUND".equals(problemDetail.getErrorCode())) {
                    Long customerId = problemDetail.getCustomerId();
                    throw new CustomerNotFoundException(problemDetail.getDetail(), customerId);
                }

                return new RuntimeException("Unhandled error: " + problemDetail.getDetail());

            } catch (IOException e) {
                return new RuntimeException("Error decoding error response", e);
            }
        };
    }
}
