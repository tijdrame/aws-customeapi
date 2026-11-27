package com.emard.aws.lambda.apis;

import com.amazonaws.services.dynamodbv2.AmazonDynamoDB;
import com.amazonaws.services.dynamodbv2.AmazonDynamoDBClientBuilder;
import com.amazonaws.services.dynamodbv2.model.ScanRequest;
import com.amazonaws.services.dynamodbv2.model.ScanResult;
import com.amazonaws.services.lambda.runtime.events.APIGatewayProxyRequestEvent;
import com.amazonaws.services.lambda.runtime.events.APIGatewayProxyResponseEvent;
import com.emard.aws.lambda.apis.dto.Customer;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.List;

public class ReadCustomersLambda {

    private final ObjectMapper mapper = new ObjectMapper();
    private final AmazonDynamoDB dynamoDB =  AmazonDynamoDBClientBuilder.defaultClient();
    public APIGatewayProxyResponseEvent getCustomers(APIGatewayProxyRequestEvent request)
            throws JsonProcessingException {

        ScanResult scanResult = dynamoDB.scan(new ScanRequest().withTableName(System.getenv("CUSTOMERS_TABLE")));
        List<Customer> customers = scanResult.getItems().stream().map(item ->
                new Customer(Integer.parseInt(item.get("id").getN()),
                        item.get("firstName").getS(),
                        item.get("lastName").getS(),
                        Integer.parseInt(item.get("rewardPoints").getN()))
        ).toList();
        String jsonOutput = mapper.writeValueAsString(customers);
        return new APIGatewayProxyResponseEvent()
                .withStatusCode(200)
                .withBody(jsonOutput);
    }
}
