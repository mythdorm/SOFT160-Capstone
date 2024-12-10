package edu.unl.cse.soft160.group03.burnplan.evaluator;

import java.util.*;

public class BurnPlanEvaluationAlgorithm {

    public static Desirability checkCondition(double current, double desiredLow, double desiredHigh,
                                              double acceptableLow, double acceptableHigh) {
        Desirability desirability = Desirability.UNACCEPTABLE;
        if (current <= desiredHigh && current >= desiredLow) {
            desirability = Desirability.DESIRABLE;
        } else if (current <= acceptableHigh && current >= acceptableLow) {
            desirability = Desirability.ACCEPTABLE;
        }
        return desirability;
    }

    public static Desirability checkWindDirection(WindDirection currentDirection, List<WindDirection> acceptableDirections,
                                                  List<WindDirection> desiredDirections) {
        Desirability directionDesirability = Desirability.UNACCEPTABLE;
        if (!desiredDirections.isEmpty()) {
            for (WindDirection direction : desiredDirections) {
                if (direction == currentDirection) {
                    directionDesirability = Desirability.DESIRABLE;
                    break;
                }
            }
        }
        if (directionDesirability != Desirability.DESIRABLE && !acceptableDirections.isEmpty()) {
            for (WindDirection direction : acceptableDirections) {
                if (direction == currentDirection) {
                    directionDesirability = Desirability.ACCEPTABLE;
                    break;
                }
            }
        }
        return directionDesirability;
    }

    public static BurnDetermination checkBurnTypeRequirements(BurnPlan burnPlan, Weather weather, BurnDetermination determination) {
        Desirability temperatureDesirability = getTemperatureDesirability(burnPlan, weather);
        Desirability humidityDesirability = getHumidityDesirability(burnPlan, weather);
        Desirability windDirectionDesirability = Desirability.DESIRABLE;
        if (burnPlan.getBurnType() == BurnType.HEADFIRE) {
            windDirectionDesirability = checkWindDirection(weather.getWindDirection(), Arrays.asList(WindDirection.SOUTH, WindDirection.WEST), List.of(WindDirection.SOUTHWEST));
        }
        Desirability windSpeedDesirability = getWindSpeedDesirability(burnPlan, weather);
        if (temperatureDesirability == Desirability.UNACCEPTABLE) {
            determination = BurnDetermination.NOT_RECOMMENDED_TEMPERATURE;
        } else if (windDirectionDesirability == Desirability.UNACCEPTABLE || windSpeedDesirability == Desirability.UNACCEPTABLE) {
            determination = BurnDetermination.NOT_RECOMMENDED_WIND;
        } else if (humidityDesirability == Desirability.UNACCEPTABLE) {
            determination = BurnDetermination.NOT_RECOMMENDED_OTHER;
        } else if (windDirectionDesirability == Desirability.DESIRABLE && temperatureDesirability == Desirability.DESIRABLE && humidityDesirability == Desirability.DESIRABLE && windSpeedDesirability == Desirability.DESIRABLE) {
            determination = BurnDetermination.DESIRED;
        } else if (windDirectionDesirability == Desirability.ACCEPTABLE || temperatureDesirability == Desirability.ACCEPTABLE || humidityDesirability == Desirability.ACCEPTABLE || windSpeedDesirability == Desirability.ACCEPTABLE) {
            determination = BurnDetermination.ACCEPTABLE;
        }
        return determination;
    }

    private static Desirability getWindSpeedDesirability(BurnPlan burnPlan, Weather weather) {
        Desirability windSpeedDesirability = null;
        if (burnPlan.getBurnType() == BurnType.HEADFIRE) {
            windSpeedDesirability = checkCondition(weather.getWindSpeed(), 8, 15, 5, 20);
        } else if (burnPlan.getBurnType() == BurnType.BLACKLINE) {
            windSpeedDesirability = checkCondition(weather.getWindSpeed(), 0, 8, 0, 10);
        } else if (burnPlan.getBurnType() == BurnType.BACKFIRE) {
            windSpeedDesirability = checkCondition(weather.getWindSpeed(), 0, 20, 0, 0);
        }
        return windSpeedDesirability;
    }

    private static Desirability getHumidityDesirability(BurnPlan burnPlan, Weather weather) {
        Desirability humidityDesirability = null;
        if (burnPlan.getBurnType() == BurnType.HEADFIRE) {
            humidityDesirability = checkCondition(weather.getHumidity(), 25, 40, 20, 45);
        } else if (burnPlan.getBurnType() == BurnType.BLACKLINE) {
            humidityDesirability = checkCondition(weather.getHumidity(), 40, 60, 30, 65);
        } else {
            humidityDesirability = checkCondition(weather.getHumidity(), 20, Double.MAX_VALUE, Double.MIN_VALUE, Double.MIN_VALUE);
        }
        return humidityDesirability;
    }

    private static Desirability getTemperatureDesirability(BurnPlan burnPlan, Weather weather) {
        Desirability temperatureDesirability;
        if (burnPlan.getBurnType() == BurnType.HEADFIRE) {
            temperatureDesirability = checkCondition(weather.getTemperature(), 70, 80, 65, 85);
        } else if (burnPlan.getBurnType() == BurnType.BLACKLINE) {
            temperatureDesirability = checkCondition(weather.getTemperature(), 40, 60, 35, 65);
        } else {
            temperatureDesirability = checkCondition(weather.getTemperature(), Double.MIN_VALUE, 80, Double.MIN_VALUE, Double.MIN_VALUE);
        }
        return temperatureDesirability;
    }

    public static boolean isRainFavorable(double precipitation, double probabilityOfRain) {
        return !(precipitation > 10) && !(probabilityOfRain > 50);
    }

    public static boolean isBlacklineProperWidth(BurnPlan burnPlan) {
        boolean result = false;
        if (burnPlan.getLandType() == LandType.HEAVY && burnPlan.getWidthOfBlackline() >= 500) {
            result = true;
        } else if (burnPlan.getLandType() == LandType.LIGHT && burnPlan.getWidthOfBlackline() >= 100) {
            result = true;
        }
        return result;
    }

    public static BurnDetermination checkRedFlagStatus(BurnPlan burnPlan, Weather weather, BurnDetermination determination) {
        if (weather.isIsColdFrontPassing() && weather.getHumidity() < 20 && weather.getTemperature() > 80 &&
                !isRainFavorable(weather.getProbabilityOfRain(), weather.getTotalRainfall())) {
            determination = BurnDetermination.BURNING_PROHIBITED;
        } else if (burnPlan.getRedFlagWarningPresent()) {
            determination = BurnDetermination.BURNING_PROHIBITED;
        }
        return determination;
    }

    public static BurnDetermination checkSupplies(BurnPlan burnPlan, BurnDetermination determination) {
        List<Supply> supplies = burnPlan.getSupplies();
        Supply pumpers = null;
        Supply fuel = null;
        Supply torches = null;
        Supply rakesOrFireSwatters = null;
        Supply backPackPumps = null;
        Supply dozers = null;
        for (Supply supply : supplies) {
            if (supply.getItemName().equals(EquipmentName.PUMPER)) {
                pumpers = supply;
            } else if (supply.getItemName().equals(EquipmentName.FUEL)) {
                fuel = supply;
            } else if (supply.getItemName().equals(EquipmentName.DRIP_TORCH)) {
                torches = supply;
            } else if (supply.getItemName().equals(EquipmentName.RAKE) || supply.getItemName().equals(EquipmentName.SWATTER)) {
                rakesOrFireSwatters = supply;
            } else if (supply.getItemName().equals(EquipmentName.BACKPACK_PUMP)) {
                backPackPumps = supply;
            } else if (supply.getItemName().equals(EquipmentName.DOZER)) {
                dozers = supply;
            }
            if (supply.getCapacityOfItem() != null && supply.getCapacityOfItem() < supply.getQuantityOfItem()) {
                determination = BurnDetermination.NOT_RECOMMENDED_OTHER;
            }
        }
        if (fuel == null || torches == null || pumpers == null || rakesOrFireSwatters == null || backPackPumps == null || dozers == null) {
            determination = BurnDetermination.NOT_RECOMMENDED_OTHER;
        } else if (fuel.getQuantityOfItem() < burnPlan.getBurnArea() / 10) {
            determination = BurnDetermination.NOT_RECOMMENDED_OTHER;
        } else if (torches.getQuantityOfItem() < fuel.getQuantityOfItem() / 10) {
            determination = BurnDetermination.NOT_RECOMMENDED_OTHER;
        } else if (pumpers.getQuantityOfItem() < burnPlan.getBurnArea() / 80) {
            determination = BurnDetermination.NOT_RECOMMENDED_OTHER;
        } else if (rakesOrFireSwatters.getQuantityOfItem() < burnPlan.getBurnArea() / 10) {
            determination = BurnDetermination.NOT_RECOMMENDED_OTHER;
        } else if (backPackPumps.getQuantityOfItem() < 1) {
            determination = BurnDetermination.NOT_RECOMMENDED_OTHER;
        } else if (dozers.getQuantityOfItem() != 1) {
            determination = BurnDetermination.NOT_RECOMMENDED_OTHER;
        }
        return determination;
    }

    public static boolean isMissingData(BurnPlan burnPlan, Weather weather) {
        boolean result = false;
        if (weather.getHumidity() == null) {
            result = true;
        } else if (weather.getWindSpeed() == null) {
            result = true;
        } else if (weather.getTemperature() == null) {
            result = true;
        } else if (weather.getWindDirection() == null && burnPlan.getBurnType() == BurnType.HEADFIRE) {
            result = true;
        } else if (weather.getTotalRainfall() == null) {
            result = true;
        } else if (weather.getProbabilityOfRain() == null) {
            result = true;
        } else if (weather.getProbabilityOfRainDayBefore() == null) {
            result = true;
        } else if (burnPlan.getBurnArea() == null) {
            result = true;
        } else if (burnPlan.getWidthOfBlackline() == null && burnPlan.getBurnType() == BurnType.BLACKLINE) {
            result = true;
        }
        return result;
    }

    public static BurnDetermination evaluate(BurnPlan burnPlan, Weather weather) {
        BurnDetermination determination;
        if (isMissingData(burnPlan, weather)) {
            return BurnDetermination.INDETERMINATE;
        }
        if (isRainFavorable(weather.getTotalRainfall(), weather.getProbabilityOfRain())) {
            determination = checkBurnTypeRequirements(burnPlan, weather, BurnDetermination.ACCEPTABLE);
        } else {
            determination = BurnDetermination.NOT_RECOMMENDED_OTHER;
        }
        if (!isRainFavorable(0.0, weather.getProbabilityOfRainDayBefore()) && burnPlan.getLandType() == LandType.HEAVY) {
            determination = BurnDetermination.NOT_RECOMMENDED_OTHER;
        }
        if (weather.isIsColdFrontPassing()) {
            determination = BurnDetermination.NOT_RECOMMENDED_OTHER;
        }
        if (burnPlan.getBurnType() == BurnType.BLACKLINE && !isBlacklineProperWidth(burnPlan)) {
            determination = BurnDetermination.NOT_RECOMMENDED_OTHER;
        }
        if (determination == BurnDetermination.DESIRED || determination == BurnDetermination.ACCEPTABLE) {
            determination = checkSupplies(burnPlan, determination);
        }
        determination = checkRedFlagStatus(burnPlan, weather, determination);

        return determination;
    }
}