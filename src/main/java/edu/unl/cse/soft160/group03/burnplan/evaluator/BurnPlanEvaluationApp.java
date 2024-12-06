package edu.unl.cse.soft160.group03.burnplan.evaluator;

import edu.unl.cse.soft160.json_connections.connection.RestConnection;

import java.io.IOException;

public class BurnPlanEvaluationApp {
    public static void main(String[] args) {
        String apiKey = null;
        try {
            apiKey = RestConnection.getApiKey("openweathermap");
        } catch (IOException ioException) {
            System.out.println("Unable to get API key");
            System.exit(1);
        }

        
    }
}
