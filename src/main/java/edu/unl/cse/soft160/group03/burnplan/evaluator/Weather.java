package edu.unl.cse.soft160.group03.burnplan.evaluator;

public class Weather {
    private double probabilityOfRain;
    private double totalRainfall;
    private double humidity;
    private double temperature;
    private double windSpeed;
    private WindDirection windDirection;
    private boolean isColdFrontPassing;
    private double probabilityOfRainDayBefore;

    public void setProbabilityOFRainDayBefore(double probability) {
        this.probabilityOfRainDayBefore = probability;
    }

    public double getProbabilityOfRainDayBefore() {
        return probabilityOfRainDayBefore;
    }

    public boolean isIsColdFrontPassing() {
        return isColdFrontPassing;
    }

    public void setIsColdFrontPassing(boolean isColdFrontPassing) {
        this.isColdFrontPassing = isColdFrontPassing;
    }

    public WindDirection getWindDirection() {
        return windDirection;
    }

    public void setWindDirection(WindDirection windDirection) {
        this.windDirection = windDirection;
    }

    public double getWindSpeed() {
        return windSpeed;
    }

    public void setWindSpeed(double windSpeed) {
        this.windSpeed = windSpeed;
    }

    public double getTemperature() {
        return temperature;
    }

    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }

    public double getHumidity() {
        return humidity;
    }

    public void setHumidity(double humidity) {
        this.humidity = humidity;
    }

    public double getTotalRainfall() {
        return totalRainfall;
    }

    public void setTotalRainfall(double totalRainfall) {
        this.totalRainfall = totalRainfall;
    }

    public double getProbabilityOfRain() {
        return probabilityOfRain;
    }

    public void setProbabilityOfRain(double probabilityOfRain) {
        this.probabilityOfRain = probabilityOfRain;
    }

    public Weather(double probabilityOfRain, double totalRainfall, double temperature, double humidity,
                   double windSpeed, WindDirection windDirection, boolean isColdFrontPassing, double probabilityOfRainDayBefore) {
        this.probabilityOfRain = probabilityOfRain;
        this.totalRainfall = totalRainfall;
        this.temperature = temperature;
        this.humidity = humidity;
        this.windSpeed = windSpeed;
        this.windDirection = windDirection;
        this.isColdFrontPassing = isColdFrontPassing;
        this.probabilityOfRainDayBefore = probabilityOfRainDayBefore;
    }
}
