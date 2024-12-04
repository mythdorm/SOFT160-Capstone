package edu.unl.cse.soft160.group03.burnplan.evaluator;

public class Weather {
    private Double probabilityOfRain;
    private Double totalRainfall;
    private Double humidity;
    private Double temperature;
    private Double windSpeed;
    private WindDirection windDirection;
    private boolean isColdFrontPassing;
    private Double probabilityOfRainDayBefore;

    public void setProbabilityOFRainDayBefore(double probability) {
        this.probabilityOfRainDayBefore = probability;
    }

    public Double getProbabilityOfRainDayBefore() {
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

    public Double getWindSpeed() {
        return windSpeed;
    }

    public void setWindSpeed(double windSpeed) {
        this.windSpeed = windSpeed;
    }

    public Double getTemperature() {
        return temperature;
    }

    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }

    public Double getHumidity() {
        return humidity;
    }

    public void setHumidity(double humidity) {
        this.humidity = humidity;
    }

    public Double getTotalRainfall() {
        return totalRainfall;
    }

    public void setTotalRainfall(double totalRainfall) {
        this.totalRainfall = totalRainfall;
    }

    public Double getProbabilityOfRain() {
        return probabilityOfRain;
    }

    public void setProbabilityOfRain(double probabilityOfRain) {
        this.probabilityOfRain = probabilityOfRain;
    }

    public Weather(Double probabilityOfRain, Double totalRainfall, Double temperature, Double humidity,
                   Double windSpeed, WindDirection windDirection, boolean isColdFrontPassing, Double probabilityOfRainDayBefore) {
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
