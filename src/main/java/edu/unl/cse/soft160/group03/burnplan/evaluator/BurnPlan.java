package edu.unl.cse.soft160.group03.burnplan.evaluator;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class BurnPlan {
    private double burnLongitude;
    private double burnLatitude;
    private LandFuelType landFuelType;
    private LocalDateTime proposedBurnDate;
    private boolean isBurningBanned;
    private ArrayList<Supply> supplies;
    private Weather weather;
    private double acres;
    private FireType fireType;
    private Double blacklineWidth;
    private BlacklineFuelCondition blacklineFuelCondition;

    public BurnPlan(double burnLongitude, double burnLatitude, LandFuelType landFuelType, LocalDateTime proposedBurnDate, boolean isBurningBanned, ArrayList<Supply> supplies, Weather weather, double acres, FireType fireType, Double blacklineWidth, BlacklineFuelCondition blacklineFuelCondition) {
        this.burnLongitude = burnLongitude;
        this.burnLatitude = burnLatitude;
        this.landFuelType = landFuelType;
        this.proposedBurnDate = proposedBurnDate;
        this.isBurningBanned = isBurningBanned;
        this.supplies = supplies;
        this.weather = weather;
        this.acres = acres;
        this.fireType = fireType;
        this.blacklineWidth = blacklineWidth;
        this.blacklineFuelCondition = blacklineFuelCondition;
    }

    public double getBurnLongitude() {
        return burnLongitude;
    }

    public void setBurnLongitude(double burnLongitude) {
        this.burnLongitude = burnLongitude;
    }

    public double getBurnLatitude() {
        return burnLatitude;
    }

    public void setBurnLatitude(double burnLatitude) {
        this.burnLatitude = burnLatitude;
    }

    public LandFuelType getLandFuelType() {
        return landFuelType;
    }

    public void setLandFuelType(LandFuelType landFuelType) {
        this.landFuelType = landFuelType;
    }

    public LocalDateTime getProposedBurnDate() {
        return proposedBurnDate;
    }

    public void setProposedBurnDate(LocalDateTime proposedBurnDate) {
        this.proposedBurnDate = proposedBurnDate;
    }

    public boolean isBurningBanned() {
        return isBurningBanned;
    }

    public void setBurningBanned(boolean burningBanned) {
        isBurningBanned = burningBanned;
    }

    public ArrayList<Supply> getSupplies() {
        return supplies;
    }

    public void setSupplies(ArrayList<Supply> supplies) {
        this.supplies = supplies;
    }

    public Weather getWeather() {
        return weather;
    }

    public void setWeather(Weather weather) {
        this.weather = weather;
    }

    public double getAcres() {
        return acres;
    }

    public void setAcres(double acres) {
        this.acres = acres;
    }

    public FireType getFireType() {
        return fireType;
    }

    public void setFireType(FireType fireType) {
        this.fireType = fireType;
    }

    public Double getBlacklineWidth() {
        return blacklineWidth;
    }

    public void setBlacklineWidth(Double blacklineWidth) {
        this.blacklineWidth = blacklineWidth;
    }

    public BlacklineFuelCondition getBlacklineFuelCondition() {
        return blacklineFuelCondition;
    }

    public void setBlacklineFuelCondition(BlacklineFuelCondition blacklineFuelCondition) {
        this.blacklineFuelCondition = blacklineFuelCondition;
    }
}
