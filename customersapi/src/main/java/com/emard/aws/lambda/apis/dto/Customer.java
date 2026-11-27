package com.emard.aws.lambda.apis.dto;

public record Customer (
        int id,
        String firstName,
        String lastName,
        int rewardPoints
                        ){
}
