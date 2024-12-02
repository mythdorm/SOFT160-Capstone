package edu.unl.cse.soft160.group03.burnplan.evaluator;

public class Weather {
    private double windGustSpeed;
    private double windSpeed;
    private double humidityPercent;
    private double airTemperature;
    private double probabilityOfRain;
    private boolean isColdFrontExpected;
    private double amountOfRain;
    private String windDirection;

    public Weather(double windGustSpeed, double windSpeed, double humidityPercent, double airTemperature, double probabilityOfRain, boolean isColdFrontExpected, double amountOfRain, String windDirection) {
        this.windGustSpeed = windGustSpeed;
        this.windSpeed = windSpeed;
        this.humidityPercent = humidityPercent;
        this.airTemperature = airTemperature;
        this.probabilityOfRain = probabilityOfRain;
        this.isColdFrontExpected = isColdFrontExpected;
        this.amountOfRain = amountOfRain;
        this.windDirection = windDirection;
    }

    public double getWindGustSpeed() {
        return windGustSpeed;
    }

    public void setWindGustSpeed(double windGustSpeed) {
        this.windGustSpeed = windGustSpeed;
    }

    public double getWindSpeed() {
        return windSpeed;
    }

    public void setWindSpeed(double windSpeed) {
        this.windSpeed = windSpeed;
    }

    public double getHumidityPercent() {
        return humidityPercent;
    }

    public void setHumidityPercent(double humidityPercent) {
        this.humidityPercent = humidityPercent;
    }

    public double getAirTemperature() {
        return airTemperature;
    }

    public void setAirTemperature(double airTemperature) {
        this.airTemperature = airTemperature;
    }

    public double getProbabilityOfRain() {
        return probabilityOfRain;
    }

    public void setProbabilityOfRain(double probabilityOfRain) {
        this.probabilityOfRain = probabilityOfRain;
    }

    public boolean isColdFrontExpected() {
        return isColdFrontExpected;
    }

    public void setColdFrontExpected(boolean coldFrontExpected) {
        isColdFrontExpected = coldFrontExpected;
    }

    public double getAmountOfRain() {
        return amountOfRain;
    }

    public void setAmountOfRain(double amountOfRain) {
        this.amountOfRain = amountOfRain;
    }

    public String getWindDirection() {
        return windDirection;
    }

    public void setWindDirection(String windDirection) {
        this.windDirection = windDirection;
    }
}
