package edu.unl.cse.soft160.group03.burnplan.evaluator;

import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import static edu.unl.cse.soft160.group03.burnplan.evaluator.BurnPlanEvaluationAlgorithm.evaluate;
import static org.junit.Assert.*;

public class HeadfireEvaluationTest {

    @Test
    public void testHeadfireAllDesirable() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 75.0;
        double humidity = 30.0;
        double windSpeed = 10.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.HEADFIRE;
        Double widthOfBlackline = null;
        boolean redFlagWarning = false;
        double burnArea = 80.0;
        Supply pumpers = new Supply(EquipmentName.PUMPER, 1, null, null);
        Supply fuel = new Supply(EquipmentName.FUEL, 8, null, "gallons");
        Supply torches = new Supply(EquipmentName.DRIP_TORCH, 1, null, null);
        Supply rakes = new Supply(EquipmentName.RAKE, 8, null, null);
        Supply backpackPumps = new Supply(EquipmentName.BACKPACK_PUMP, 1, null, null);
        Supply dozers = new Supply(EquipmentName.DOZER, 1, 1, null);
        List<Supply> supplies = new ArrayList<>(Arrays.asList(pumpers, fuel, torches, rakes, backpackPumps, dozers));
        Weather weather = new Weather(probabilityOfRain, totalRainfall, temperature, humidity,
                windSpeed, windDirection, isColdFrontPassing, probabilityOfRainDayBefore);
        BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landType, burnType, todayDate, widthOfBlackline, redFlagWarning, supplies, burnArea);
        BurnDetermination expectedResult = BurnDetermination.DESIRED;
        BurnDetermination actualResult = evaluate(burnPlan, weather);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testHeadfireAllAcceptableLowerTemperature() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 65.0;
        double humidity = 30.0;
        double windSpeed = 10.0;
        WindDirection windDirection = WindDirection.WEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.HEADFIRE;
        Double widthOfBlackline = null;
        boolean redFlagWarning = false;
        double burnArea = 80.0;
        Supply pumpers = new Supply(EquipmentName.PUMPER, 1, null, null);
        Supply fuel = new Supply(EquipmentName.FUEL, 8, null, "gallons");
        Supply torches = new Supply(EquipmentName.DRIP_TORCH, 1, null, null);
        Supply rakes = new Supply(EquipmentName.RAKE, 8, null, null);
        Supply backpackPumps = new Supply(EquipmentName.BACKPACK_PUMP, 1, null, null);
        Supply dozers = new Supply(EquipmentName.DOZER, 1, 1, null);
        List<Supply> supplies = new ArrayList<>(Arrays.asList(pumpers, fuel, torches, rakes, backpackPumps, dozers));
        Weather weather = new Weather(probabilityOfRain, totalRainfall, temperature, humidity,
                windSpeed, windDirection, isColdFrontPassing, probabilityOfRainDayBefore);
        BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landType, burnType, todayDate, widthOfBlackline, redFlagWarning, supplies, burnArea);
        BurnDetermination expectedResult = BurnDetermination.ACCEPTABLE;
        BurnDetermination actualResult = evaluate(burnPlan, weather);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testHeadfireAllAcceptableHigherTemperature() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 84.5;
        double humidity = 30.0;
        double windSpeed = 10.0;
        WindDirection windDirection = WindDirection.WEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.HEADFIRE;
        Double widthOfBlackline = null;
        boolean redFlagWarning = false;
        double burnArea = 80.0;
        Supply pumpers = new Supply(EquipmentName.PUMPER, 1, null, null);
        Supply fuel = new Supply(EquipmentName.FUEL, 8, null, "gallons");
        Supply torches = new Supply(EquipmentName.DRIP_TORCH, 1, null, null);
        Supply rakes = new Supply(EquipmentName.RAKE, 8, null, null);
        Supply backpackPumps = new Supply(EquipmentName.BACKPACK_PUMP, 1, null, null);
        Supply dozers = new Supply(EquipmentName.DOZER, 1, 1, null);
        List<Supply> supplies = new ArrayList<>(Arrays.asList(pumpers, fuel, torches, rakes, backpackPumps, dozers));
        Weather weather = new Weather(probabilityOfRain, totalRainfall, temperature, humidity,
                windSpeed, windDirection, isColdFrontPassing, probabilityOfRainDayBefore);
        BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landType, burnType, todayDate, widthOfBlackline, redFlagWarning, supplies, burnArea);
        BurnDetermination expectedResult = BurnDetermination.ACCEPTABLE;
        BurnDetermination actualResult = evaluate(burnPlan, weather);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testTooHighRainProbabilityDayOf() {
        double probabilityOfRain = 51.0;
        double totalRainfall = 0.0;
        double temperature = 84.5;
        double humidity = 30.0;
        double windSpeed = 10.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.HEADFIRE;
        Double widthOfBlackline = null;
        boolean redFlagWarning = false;
        double burnArea = 80.0;
        Supply pumpers = new Supply(EquipmentName.PUMPER, 1, null, null);
        Supply fuel = new Supply(EquipmentName.FUEL, 8, null, "gallons");
        Supply torches = new Supply(EquipmentName.DRIP_TORCH, 1, null, null);
        Supply rakes = new Supply(EquipmentName.RAKE, 8, null, null);
        Supply backpackPumps = new Supply(EquipmentName.BACKPACK_PUMP, 1, null, null);
        Supply dozers = new Supply(EquipmentName.DOZER, 1, 1, null);
        List<Supply> supplies = new ArrayList<>(Arrays.asList(pumpers, fuel, torches, rakes, backpackPumps, dozers));
        Weather weather = new Weather(probabilityOfRain, totalRainfall, temperature, humidity,
                windSpeed, windDirection, isColdFrontPassing, probabilityOfRainDayBefore);
        BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landType, burnType, todayDate, widthOfBlackline, redFlagWarning, supplies, burnArea);
        BurnDetermination expectedResult = BurnDetermination.NOT_RECOMMENDED_OTHER;
        BurnDetermination actualResult = evaluate(burnPlan, weather);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testTooHighPrecipitationDayOf() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 11.0;
        double temperature = 84.5;
        double humidity = 30.0;
        double windSpeed = 10.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.HEADFIRE;
        Double widthOfBlackline = null;
        boolean redFlagWarning = false;
        double burnArea = 80.0;
        Supply pumpers = new Supply(EquipmentName.PUMPER, 1, null, null);
        Supply fuel = new Supply(EquipmentName.FUEL, 8, null, "gallons");
        Supply torches = new Supply(EquipmentName.DRIP_TORCH, 1, null, null);
        Supply rakes = new Supply(EquipmentName.RAKE, 8, null, null);
        Supply backpackPumps = new Supply(EquipmentName.BACKPACK_PUMP, 1, null, null);
        Supply dozers = new Supply(EquipmentName.DOZER, 1, 1, null);
        List<Supply> supplies = new ArrayList<>(Arrays.asList(pumpers, fuel, torches, rakes, backpackPumps, dozers));
        Weather weather = new Weather(probabilityOfRain, totalRainfall, temperature, humidity,
                windSpeed, windDirection, isColdFrontPassing, probabilityOfRainDayBefore);
        BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landType, burnType, todayDate, widthOfBlackline, redFlagWarning, supplies, burnArea);
        BurnDetermination expectedResult = BurnDetermination.NOT_RECOMMENDED_OTHER;
        BurnDetermination actualResult = evaluate(burnPlan, weather);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testTooHighBothRainProbabilityAndPrecipitationDayOf() {
        double probabilityOfRain = 51.0;
        double totalRainfall = 11.0;
        double temperature = 84.5;
        double humidity = 30.0;
        double windSpeed = 10.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.HEADFIRE;
        Double widthOfBlackline = null;
        boolean redFlagWarning = false;
        double burnArea = 80.0;
        Supply pumpers = new Supply(EquipmentName.PUMPER, 1, null, null);
        Supply fuel = new Supply(EquipmentName.FUEL, 8, null, "gallons");
        Supply torches = new Supply(EquipmentName.DRIP_TORCH, 1, null, null);
        Supply rakes = new Supply(EquipmentName.RAKE, 8, null, null);
        Supply backpackPumps = new Supply(EquipmentName.BACKPACK_PUMP, 1, null, null);
        Supply dozers = new Supply(EquipmentName.DOZER, 1, 1, null);
        List<Supply> supplies = new ArrayList<>(Arrays.asList(pumpers, fuel, torches, rakes, backpackPumps, dozers));
        Weather weather = new Weather(probabilityOfRain, totalRainfall, temperature, humidity,
                windSpeed, windDirection, isColdFrontPassing, probabilityOfRainDayBefore);
        BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landType, burnType, todayDate, widthOfBlackline, redFlagWarning, supplies, burnArea);
        BurnDetermination expectedResult = BurnDetermination.NOT_RECOMMENDED_OTHER;
        BurnDetermination actualResult = evaluate(burnPlan, weather);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testTooHighRainProbabilityDayBeforeHeavyLand() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 84.5;
        double humidity = 30.0;
        double windSpeed = 10.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 51.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.HEAVY;
        BurnType burnType = BurnType.HEADFIRE;
        Double widthOfBlackline = null;
        boolean redFlagWarning = false;
        double burnArea = 80.0;
        Supply pumpers = new Supply(EquipmentName.PUMPER, 1, null, null);
        Supply fuel = new Supply(EquipmentName.FUEL, 8, null, "gallons");
        Supply torches = new Supply(EquipmentName.DRIP_TORCH, 1, null, null);
        Supply rakes = new Supply(EquipmentName.RAKE, 8, null, null);
        Supply backpackPumps = new Supply(EquipmentName.BACKPACK_PUMP, 1, null, null);
        Supply dozers = new Supply(EquipmentName.DOZER, 1, 1, null);
        List<Supply> supplies = new ArrayList<>(Arrays.asList(pumpers, fuel, torches, rakes, backpackPumps, dozers));
        Weather weather = new Weather(probabilityOfRain, totalRainfall, temperature, humidity,
                windSpeed, windDirection, isColdFrontPassing, probabilityOfRainDayBefore);
        BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landType, burnType, todayDate, widthOfBlackline, redFlagWarning, supplies, burnArea);
        BurnDetermination expectedResult = BurnDetermination.NOT_RECOMMENDED_OTHER;
        BurnDetermination actualResult = evaluate(burnPlan, weather);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testTooHighRainProbabilityDayBeforeLightLand() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 79.5;
        double humidity = 30.0;
        double windSpeed = 10.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 51.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.HEADFIRE;
        Double widthOfBlackline = null;
        boolean redFlagWarning = false;
        double burnArea = 80.0;
        Supply pumpers = new Supply(EquipmentName.PUMPER, 1, null, null);
        Supply fuel = new Supply(EquipmentName.FUEL, 8, null, "gallons");
        Supply torches = new Supply(EquipmentName.DRIP_TORCH, 1, null, null);
        Supply rakes = new Supply(EquipmentName.RAKE, 8, null, null);
        Supply backpackPumps = new Supply(EquipmentName.BACKPACK_PUMP, 1, null, null);
        Supply dozers = new Supply(EquipmentName.DOZER, 1, 1, null);
        List<Supply> supplies = new ArrayList<>(Arrays.asList(pumpers, fuel, torches, rakes, backpackPumps, dozers));
        Weather weather = new Weather(probabilityOfRain, totalRainfall, temperature, humidity,
                windSpeed, windDirection, isColdFrontPassing, probabilityOfRainDayBefore);
        BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landType, burnType, todayDate, widthOfBlackline, redFlagWarning, supplies, burnArea);
        BurnDetermination expectedResult = BurnDetermination.DESIRED;
        BurnDetermination actualResult = evaluate(burnPlan, weather);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testTooMuchRain() {
        double probabilityOfRain = 51.0;
        double totalRainfall = 11.0;
        double temperature = 84.5;
        double humidity = 30.0;
        double windSpeed = 10.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 51.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.HEADFIRE;
        Double widthOfBlackline = null;
        boolean redFlagWarning = false;
        double burnArea = 80.0;
        Supply pumpers = new Supply(EquipmentName.PUMPER, 1, null, null);
        Supply fuel = new Supply(EquipmentName.FUEL, 8, null, "gallons");
        Supply torches = new Supply(EquipmentName.DRIP_TORCH, 1, null, null);
        Supply rakes = new Supply(EquipmentName.RAKE, 8, null, null);
        Supply backpackPumps = new Supply(EquipmentName.BACKPACK_PUMP, 1, null, null);
        Supply dozers = new Supply(EquipmentName.DOZER, 1, 1, null);
        List<Supply> supplies = new ArrayList<>(Arrays.asList(pumpers, fuel, torches, rakes, backpackPumps, dozers));
        Weather weather = new Weather(probabilityOfRain, totalRainfall, temperature, humidity,
                windSpeed, windDirection, isColdFrontPassing, probabilityOfRainDayBefore);
        BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landType, burnType, todayDate, widthOfBlackline, redFlagWarning, supplies, burnArea);
        BurnDetermination expectedResult = BurnDetermination.NOT_RECOMMENDED_OTHER;
        BurnDetermination actualResult = evaluate(burnPlan, weather);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testHeadfireWrongWindDirectionNorth() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 65.0;
        double humidity = 30.0;
        double windSpeed = 10.0;
        WindDirection windDirection = WindDirection.NORTH;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.HEADFIRE;
        Double widthOfBlackline = null;
        boolean redFlagWarning = false;
        double burnArea = 80.0;
        Supply pumpers = new Supply(EquipmentName.PUMPER, 1, null, null);
        Supply fuel = new Supply(EquipmentName.FUEL, 8, null, "gallons");
        Supply torches = new Supply(EquipmentName.DRIP_TORCH, 1, null, null);
        Supply rakes = new Supply(EquipmentName.RAKE, 8, null, null);
        Supply backpackPumps = new Supply(EquipmentName.BACKPACK_PUMP, 1, null, null);
        Supply dozers = new Supply(EquipmentName.DOZER, 1, 1, null);
        List<Supply> supplies = new ArrayList<>(Arrays.asList(pumpers, fuel, torches, rakes, backpackPumps, dozers));
        Weather weather = new Weather(probabilityOfRain, totalRainfall, temperature, humidity,
                windSpeed, windDirection, isColdFrontPassing, probabilityOfRainDayBefore);
        BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landType, burnType, todayDate, widthOfBlackline, redFlagWarning, supplies, burnArea);
        BurnDetermination expectedResult = BurnDetermination.NOT_RECOMMENDED_WIND;
        BurnDetermination actualResult = evaluate(burnPlan, weather);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testHeadfireWrongWindDirectionNortheast() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 65.0;
        double humidity = 30.0;
        double windSpeed = 10.0;
        WindDirection windDirection = WindDirection.NORTHEAST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.HEADFIRE;
        Double widthOfBlackline = null;
        boolean redFlagWarning = false;
        double burnArea = 80.0;
        Supply pumpers = new Supply(EquipmentName.PUMPER, 1, null, null);
        Supply fuel = new Supply(EquipmentName.FUEL, 8, null, "gallons");
        Supply torches = new Supply(EquipmentName.DRIP_TORCH, 1, null, null);
        Supply rakes = new Supply(EquipmentName.RAKE, 8, null, null);
        Supply backpackPumps = new Supply(EquipmentName.BACKPACK_PUMP, 1, null, null);
        Supply dozers = new Supply(EquipmentName.DOZER, 1, 1, null);
        List<Supply> supplies = new ArrayList<>(Arrays.asList(pumpers, fuel, torches, rakes, backpackPumps, dozers));
        Weather weather = new Weather(probabilityOfRain, totalRainfall, temperature, humidity,
                windSpeed, windDirection, isColdFrontPassing, probabilityOfRainDayBefore);
        BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landType, burnType, todayDate, widthOfBlackline, redFlagWarning, supplies, burnArea);
        BurnDetermination expectedResult = BurnDetermination.NOT_RECOMMENDED_WIND;
        BurnDetermination actualResult = evaluate(burnPlan, weather);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testHeadfireWrongWindDirectionNorthwest() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 65.0;
        double humidity = 30.0;
        double windSpeed = 10.0;
        WindDirection windDirection = WindDirection.NORTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.HEADFIRE;
        Double widthOfBlackline = null;
        boolean redFlagWarning = false;
        double burnArea = 80.0;
        Supply pumpers = new Supply(EquipmentName.PUMPER, 1, null, null);
        Supply fuel = new Supply(EquipmentName.FUEL, 8, null, "gallons");
        Supply torches = new Supply(EquipmentName.DRIP_TORCH, 1, null, null);
        Supply rakes = new Supply(EquipmentName.RAKE, 8, null, null);
        Supply backpackPumps = new Supply(EquipmentName.BACKPACK_PUMP, 1, null, null);
        Supply dozers = new Supply(EquipmentName.DOZER, 1, 1, null);
        List<Supply> supplies = new ArrayList<>(Arrays.asList(pumpers, fuel, torches, rakes, backpackPumps, dozers));
        Weather weather = new Weather(probabilityOfRain, totalRainfall, temperature, humidity,
                windSpeed, windDirection, isColdFrontPassing, probabilityOfRainDayBefore);
        BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landType, burnType, todayDate, widthOfBlackline, redFlagWarning, supplies, burnArea);
        BurnDetermination expectedResult = BurnDetermination.NOT_RECOMMENDED_WIND;
        BurnDetermination actualResult = evaluate(burnPlan, weather);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testHeadfireWrongWindDirectionEast() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 65.0;
        double humidity = 30.0;
        double windSpeed = 10.0;
        WindDirection windDirection = WindDirection.EAST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.HEADFIRE;
        Double widthOfBlackline = null;
        boolean redFlagWarning = false;
        double burnArea = 80.0;
        Supply pumpers = new Supply(EquipmentName.PUMPER, 1, null, null);
        Supply fuel = new Supply(EquipmentName.FUEL, 8, null, "gallons");
        Supply torches = new Supply(EquipmentName.DRIP_TORCH, 1, null, null);
        Supply rakes = new Supply(EquipmentName.RAKE, 8, null, null);
        Supply backpackPumps = new Supply(EquipmentName.BACKPACK_PUMP, 1, null, null);
        Supply dozers = new Supply(EquipmentName.DOZER, 1, 1, null);
        List<Supply> supplies = new ArrayList<>(Arrays.asList(pumpers, fuel, torches, rakes, backpackPumps, dozers));
        Weather weather = new Weather(probabilityOfRain, totalRainfall, temperature, humidity,
                windSpeed, windDirection, isColdFrontPassing, probabilityOfRainDayBefore);
        BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landType, burnType, todayDate, widthOfBlackline, redFlagWarning, supplies, burnArea);
        BurnDetermination expectedResult = BurnDetermination.NOT_RECOMMENDED_WIND;
        BurnDetermination actualResult = evaluate(burnPlan, weather);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testHeadfireDesiredWindDirectionSouthwest() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 75.0;
        double humidity = 30.0;
        double windSpeed = 10.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.HEADFIRE;
        Double widthOfBlackline = null;
        boolean redFlagWarning = false;
        double burnArea = 80.0;
        Supply pumpers = new Supply(EquipmentName.PUMPER, 1, null, null);
        Supply fuel = new Supply(EquipmentName.FUEL, 8, null, "gallons");
        Supply torches = new Supply(EquipmentName.DRIP_TORCH, 1, null, null);
        Supply rakes = new Supply(EquipmentName.RAKE, 8, null, null);
        Supply backpackPumps = new Supply(EquipmentName.BACKPACK_PUMP, 1, null, null);
        Supply dozers = new Supply(EquipmentName.DOZER, 1, 1, null);
        List<Supply> supplies = new ArrayList<>(Arrays.asList(pumpers, fuel, torches, rakes, backpackPumps, dozers));
        Weather weather = new Weather(probabilityOfRain, totalRainfall, temperature, humidity,
                windSpeed, windDirection, isColdFrontPassing, probabilityOfRainDayBefore);
        BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landType, burnType, todayDate, widthOfBlackline, redFlagWarning, supplies, burnArea);
        BurnDetermination expectedResult = BurnDetermination.DESIRED;
        BurnDetermination actualResult = evaluate(burnPlan, weather);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testHeadfireAcceptableWindDirectionSouth() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 65.0;
        double humidity = 30.0;
        double windSpeed = 10.0;
        WindDirection windDirection = WindDirection.SOUTH;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.HEADFIRE;
        Double widthOfBlackline = null;
        boolean redFlagWarning = false;
        double burnArea = 80.0;
        Supply pumpers = new Supply(EquipmentName.PUMPER, 1, null, null);
        Supply fuel = new Supply(EquipmentName.FUEL, 8, null, "gallons");
        Supply torches = new Supply(EquipmentName.DRIP_TORCH, 1, null, null);
        Supply rakes = new Supply(EquipmentName.RAKE, 8, null, null);
        Supply backpackPumps = new Supply(EquipmentName.BACKPACK_PUMP, 1, null, null);
        Supply dozers = new Supply(EquipmentName.DOZER, 1, 1, null);
        List<Supply> supplies = new ArrayList<>(Arrays.asList(pumpers, fuel, torches, rakes, backpackPumps, dozers));
        Weather weather = new Weather(probabilityOfRain, totalRainfall, temperature, humidity,
                windSpeed, windDirection, isColdFrontPassing, probabilityOfRainDayBefore);
        BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landType, burnType, todayDate, widthOfBlackline, redFlagWarning, supplies, burnArea);
        BurnDetermination expectedResult = BurnDetermination.ACCEPTABLE;
        BurnDetermination actualResult = evaluate(burnPlan, weather);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testHeadfireAcceptableWindDirectionWest() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 65.0;
        double humidity = 30.0;
        double windSpeed = 10.0;
        WindDirection windDirection = WindDirection.WEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.HEADFIRE;
        Double widthOfBlackline = null;
        boolean redFlagWarning = false;
        double burnArea = 80.0;
        Supply pumpers = new Supply(EquipmentName.PUMPER, 1, null, null);
        Supply fuel = new Supply(EquipmentName.FUEL, 8, null, "gallons");
        Supply torches = new Supply(EquipmentName.DRIP_TORCH, 1, null, null);
        Supply rakes = new Supply(EquipmentName.RAKE, 8, null, null);
        Supply backpackPumps = new Supply(EquipmentName.BACKPACK_PUMP, 1, null, null);
        Supply dozers = new Supply(EquipmentName.DOZER, 1, 1, null);
        List<Supply> supplies = new ArrayList<>(Arrays.asList(pumpers, fuel, torches, rakes, backpackPumps, dozers));
        Weather weather = new Weather(probabilityOfRain, totalRainfall, temperature, humidity,
                windSpeed, windDirection, isColdFrontPassing, probabilityOfRainDayBefore);
        BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landType, burnType, todayDate, widthOfBlackline, redFlagWarning, supplies, burnArea);
        BurnDetermination expectedResult = BurnDetermination.ACCEPTABLE;
        BurnDetermination actualResult = evaluate(burnPlan, weather);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testHeadfireColdFront() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 75.0;
        double humidity = 30.0;
        double windSpeed = 10.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = true;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.HEADFIRE;
        Double widthOfBlackline = null;
        boolean redFlagWarning = false;
        double burnArea = 80.0;
        Supply pumpers = new Supply(EquipmentName.PUMPER, 1, null, null);
        Supply fuel = new Supply(EquipmentName.FUEL, 8, null, "gallons");
        Supply torches = new Supply(EquipmentName.DRIP_TORCH, 1, null, null);
        Supply rakes = new Supply(EquipmentName.RAKE, 8, null, null);
        Supply backpackPumps = new Supply(EquipmentName.BACKPACK_PUMP, 1, null, null);
        Supply dozers = new Supply(EquipmentName.DOZER, 1, 1, null);
        List<Supply> supplies = new ArrayList<>(Arrays.asList(pumpers, fuel, torches, rakes, backpackPumps, dozers));
        Weather weather = new Weather(probabilityOfRain, totalRainfall, temperature, humidity,
                windSpeed, windDirection, isColdFrontPassing, probabilityOfRainDayBefore);
        BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landType, burnType, todayDate, widthOfBlackline, redFlagWarning, supplies, burnArea);
        BurnDetermination expectedResult = BurnDetermination.NOT_RECOMMENDED_OTHER;
        BurnDetermination actualResult = evaluate(burnPlan, weather);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testHeadfireRedFlagWarning() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 75.0;
        double humidity = 30.0;
        double windSpeed = 10.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.HEADFIRE;
        Double widthOfBlackline = null;
        boolean redFlagWarning = true;
        double burnArea = 80.0;
        Supply pumpers = new Supply(EquipmentName.PUMPER, 1, null, null);
        Supply fuel = new Supply(EquipmentName.FUEL, 8, null, "gallons");
        Supply torches = new Supply(EquipmentName.DRIP_TORCH, 1, null, null);
        Supply rakes = new Supply(EquipmentName.RAKE, 8, null, null);
        Supply backpackPumps = new Supply(EquipmentName.BACKPACK_PUMP, 1, null, null);
        Supply dozers = new Supply(EquipmentName.DOZER, 1, 1, null);
        List<Supply> supplies = new ArrayList<>(Arrays.asList(pumpers, fuel, torches, rakes, backpackPumps, dozers));
        Weather weather = new Weather(probabilityOfRain, totalRainfall, temperature, humidity,
                windSpeed, windDirection, isColdFrontPassing, probabilityOfRainDayBefore);
        BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landType, burnType, todayDate, widthOfBlackline, redFlagWarning, supplies, burnArea);
        BurnDetermination expectedResult = BurnDetermination.BURNING_PROHIBITED;
        BurnDetermination actualResult = evaluate(burnPlan, weather);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testHeadfireAllDesirableTooLowHumidity() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 75.0;
        double humidity = 19.0;
        double windSpeed = 10.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.HEADFIRE;
        Double widthOfBlackline = null;
        boolean redFlagWarning = false;
        double burnArea = 80.0;
        Supply pumpers = new Supply(EquipmentName.PUMPER, 1, null, null);
        Supply fuel = new Supply(EquipmentName.FUEL, 8, null, "gallons");
        Supply torches = new Supply(EquipmentName.DRIP_TORCH, 1, null, null);
        Supply rakes = new Supply(EquipmentName.RAKE, 8, null, null);
        Supply backpackPumps = new Supply(EquipmentName.BACKPACK_PUMP, 1, null, null);
        Supply dozers = new Supply(EquipmentName.DOZER, 1, 1, null);
        List<Supply> supplies = new ArrayList<>(Arrays.asList(pumpers, fuel, torches, rakes, backpackPumps, dozers));
        Weather weather = new Weather(probabilityOfRain, totalRainfall, temperature, humidity,
                windSpeed, windDirection, isColdFrontPassing, probabilityOfRainDayBefore);
        BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landType, burnType, todayDate, widthOfBlackline, redFlagWarning, supplies, burnArea);
        BurnDetermination expectedResult = BurnDetermination.NOT_RECOMMENDED_OTHER;
        BurnDetermination actualResult = evaluate(burnPlan, weather);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testHeadfireAllDesirableTooHighHumidity() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 75.0;
        double humidity = 46.0;
        double windSpeed = 10.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.HEADFIRE;
        Double widthOfBlackline = null;
        boolean redFlagWarning = false;
        double burnArea = 80.0;
        Supply pumpers = new Supply(EquipmentName.PUMPER, 1, null, null);
        Supply fuel = new Supply(EquipmentName.FUEL, 8, null, "gallons");
        Supply torches = new Supply(EquipmentName.DRIP_TORCH, 1, null, null);
        Supply rakes = new Supply(EquipmentName.RAKE, 8, null, null);
        Supply backpackPumps = new Supply(EquipmentName.BACKPACK_PUMP, 1, null, null);
        Supply dozers = new Supply(EquipmentName.DOZER, 1, 1, null);
        List<Supply> supplies = new ArrayList<>(Arrays.asList(pumpers, fuel, torches, rakes, backpackPumps, dozers));
        Weather weather = new Weather(probabilityOfRain, totalRainfall, temperature, humidity,
                windSpeed, windDirection, isColdFrontPassing, probabilityOfRainDayBefore);
        BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landType, burnType, todayDate, widthOfBlackline, redFlagWarning, supplies, burnArea);
        BurnDetermination expectedResult = BurnDetermination.NOT_RECOMMENDED_OTHER;
        BurnDetermination actualResult = evaluate(burnPlan, weather);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testHeadfireAllDesirableAcceptableHumidityLow() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 75.0;
        double humidity = 22.0;
        double windSpeed = 10.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.HEADFIRE;
        Double widthOfBlackline = null;
        boolean redFlagWarning = false;
        double burnArea = 80.0;
        Supply pumpers = new Supply(EquipmentName.PUMPER, 1, null, null);
        Supply fuel = new Supply(EquipmentName.FUEL, 8, null, "gallons");
        Supply torches = new Supply(EquipmentName.DRIP_TORCH, 1, null, null);
        Supply rakes = new Supply(EquipmentName.RAKE, 8, null, null);
        Supply backpackPumps = new Supply(EquipmentName.BACKPACK_PUMP, 1, null, null);
        Supply dozers = new Supply(EquipmentName.DOZER, 1, 1, null);
        List<Supply> supplies = new ArrayList<>(Arrays.asList(pumpers, fuel, torches, rakes, backpackPumps, dozers));
        Weather weather = new Weather(probabilityOfRain, totalRainfall, temperature, humidity,
                windSpeed, windDirection, isColdFrontPassing, probabilityOfRainDayBefore);
        BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landType, burnType, todayDate, widthOfBlackline, redFlagWarning, supplies, burnArea);
        BurnDetermination expectedResult = BurnDetermination.ACCEPTABLE;
        BurnDetermination actualResult = evaluate(burnPlan, weather);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testHeadfireAllDesirableAcceptableHumidityHigh() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 75.0;
        double humidity = 42.0;
        double windSpeed = 10.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.HEADFIRE;
        Double widthOfBlackline = null;
        boolean redFlagWarning = false;
        double burnArea = 80.0;
        Supply pumpers = new Supply(EquipmentName.PUMPER, 1, null, null);
        Supply fuel = new Supply(EquipmentName.FUEL, 8, null, "gallons");
        Supply torches = new Supply(EquipmentName.DRIP_TORCH, 1, null, null);
        Supply rakes = new Supply(EquipmentName.RAKE, 8, null, null);
        Supply backpackPumps = new Supply(EquipmentName.BACKPACK_PUMP, 1, null, null);
        Supply dozers = new Supply(EquipmentName.DOZER, 1, 1, null);
        List<Supply> supplies = new ArrayList<>(Arrays.asList(pumpers, fuel, torches, rakes, backpackPumps, dozers));
        Weather weather = new Weather(probabilityOfRain, totalRainfall, temperature, humidity,
                windSpeed, windDirection, isColdFrontPassing, probabilityOfRainDayBefore);
        BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landType, burnType, todayDate, widthOfBlackline, redFlagWarning, supplies, burnArea);
        BurnDetermination expectedResult = BurnDetermination.ACCEPTABLE;
        BurnDetermination actualResult = evaluate(burnPlan, weather);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testHeadfireAllDesirableAcceptableWindSpeedHigh() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 75.0;
        double humidity = 30.0;
        double windSpeed = 17.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.HEADFIRE;
        Double widthOfBlackline = null;
        boolean redFlagWarning = false;
        double burnArea = 80.0;
        Supply pumpers = new Supply(EquipmentName.PUMPER, 1, null, null);
        Supply fuel = new Supply(EquipmentName.FUEL, 8, null, "gallons");
        Supply torches = new Supply(EquipmentName.DRIP_TORCH, 1, null, null);
        Supply rakes = new Supply(EquipmentName.RAKE, 8, null, null);
        Supply backpackPumps = new Supply(EquipmentName.BACKPACK_PUMP, 1, null, null);
        Supply dozers = new Supply(EquipmentName.DOZER, 1, 1, null);
        List<Supply> supplies = new ArrayList<>(Arrays.asList(pumpers, fuel, torches, rakes, backpackPumps, dozers));
        Weather weather = new Weather(probabilityOfRain, totalRainfall, temperature, humidity,
                windSpeed, windDirection, isColdFrontPassing, probabilityOfRainDayBefore);
        BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landType, burnType, todayDate, widthOfBlackline, redFlagWarning, supplies, burnArea);
        BurnDetermination expectedResult = BurnDetermination.ACCEPTABLE;
        BurnDetermination actualResult = evaluate(burnPlan, weather);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testHeadfireAllDesirableAcceptableWindSpeedLow() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 75.0;
        double humidity = 30.0;
        double windSpeed = 7.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.HEADFIRE;
        Double widthOfBlackline = null;
        boolean redFlagWarning = false;
        double burnArea = 80.0;
        Supply pumpers = new Supply(EquipmentName.PUMPER, 1, null, null);
        Supply fuel = new Supply(EquipmentName.FUEL, 8, null, "gallons");
        Supply torches = new Supply(EquipmentName.DRIP_TORCH, 1, null, null);
        Supply rakes = new Supply(EquipmentName.RAKE, 8, null, null);
        Supply backpackPumps = new Supply(EquipmentName.BACKPACK_PUMP, 1, null, null);
        Supply dozers = new Supply(EquipmentName.DOZER, 1, 1, null);
        List<Supply> supplies = new ArrayList<>(Arrays.asList(pumpers, fuel, torches, rakes, backpackPumps, dozers));
        Weather weather = new Weather(probabilityOfRain, totalRainfall, temperature, humidity,
                windSpeed, windDirection, isColdFrontPassing, probabilityOfRainDayBefore);
        BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landType, burnType, todayDate, widthOfBlackline, redFlagWarning, supplies, burnArea);
        BurnDetermination expectedResult = BurnDetermination.ACCEPTABLE;
        BurnDetermination actualResult = evaluate(burnPlan, weather);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testHeadfireWindSpeedTooLow() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 75.0;
        double humidity = 30.0;
        double windSpeed = 4.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.HEADFIRE;
        Double widthOfBlackline = null;
        boolean redFlagWarning = false;
        double burnArea = 80.0;
        Supply pumpers = new Supply(EquipmentName.PUMPER, 1, null, null);
        Supply fuel = new Supply(EquipmentName.FUEL, 8, null, "gallons");
        Supply torches = new Supply(EquipmentName.DRIP_TORCH, 1, null, null);
        Supply rakes = new Supply(EquipmentName.RAKE, 8, null, null);
        Supply backpackPumps = new Supply(EquipmentName.BACKPACK_PUMP, 1, null, null);
        Supply dozers = new Supply(EquipmentName.DOZER, 1, 1, null);
        List<Supply> supplies = new ArrayList<>(Arrays.asList(pumpers, fuel, torches, rakes, backpackPumps, dozers));
        Weather weather = new Weather(probabilityOfRain, totalRainfall, temperature, humidity,
                windSpeed, windDirection, isColdFrontPassing, probabilityOfRainDayBefore);
        BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landType, burnType, todayDate, widthOfBlackline, redFlagWarning, supplies, burnArea);
        BurnDetermination expectedResult = BurnDetermination.NOT_RECOMMENDED_WIND;
        BurnDetermination actualResult = evaluate(burnPlan, weather);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testHeadfireWindSpeedTooHigh() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 75.0;
        double humidity = 30.0;
        double windSpeed = 21.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.HEADFIRE;
        Double widthOfBlackline = null;
        boolean redFlagWarning = false;
        double burnArea = 80.0;
        Supply pumpers = new Supply(EquipmentName.PUMPER, 1, null, null);
        Supply fuel = new Supply(EquipmentName.FUEL, 8, null, "gallons");
        Supply torches = new Supply(EquipmentName.DRIP_TORCH, 1, null, null);
        Supply rakes = new Supply(EquipmentName.RAKE, 8, null, null);
        Supply backpackPumps = new Supply(EquipmentName.BACKPACK_PUMP, 1, null, null);
        Supply dozers = new Supply(EquipmentName.DOZER, 1, 1, null);
        List<Supply> supplies = new ArrayList<>(Arrays.asList(pumpers, fuel, torches, rakes, backpackPumps, dozers));
        Weather weather = new Weather(probabilityOfRain, totalRainfall, temperature, humidity,
                windSpeed, windDirection, isColdFrontPassing, probabilityOfRainDayBefore);
        BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landType, burnType, todayDate, widthOfBlackline, redFlagWarning, supplies, burnArea);
        BurnDetermination expectedResult = BurnDetermination.NOT_RECOMMENDED_WIND;
        BurnDetermination actualResult = evaluate(burnPlan, weather);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testHeadfireTooFewSupplies() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 75.0;
        double humidity = 30.0;
        double windSpeed = 10.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.HEADFIRE;
        Double widthOfBlackline = null;
        boolean redFlagWarning = false;
        double burnArea = 80.0;
        Supply pumpers = new Supply(EquipmentName.PUMPER, 0, null, null);
        Supply fuel = new Supply(EquipmentName.FUEL, 7, null, "gallons");
        Supply torches = new Supply(EquipmentName.DRIP_TORCH, 0, null, null);
        Supply rakes = new Supply(EquipmentName.RAKE, 7, null, null);
        Supply backpackPumps = new Supply(EquipmentName.BACKPACK_PUMP, 0, null, null);
        Supply dozers = new Supply(EquipmentName.DOZER, 0, 1, null);
        List<Supply> supplies = new ArrayList<>(Arrays.asList(pumpers, fuel, torches, rakes, backpackPumps, dozers));
        Weather weather = new Weather(probabilityOfRain, totalRainfall, temperature, humidity,
                windSpeed, windDirection, isColdFrontPassing, probabilityOfRainDayBefore);
        BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landType, burnType, todayDate, widthOfBlackline, redFlagWarning, supplies, burnArea);
        BurnDetermination expectedResult = BurnDetermination.NOT_RECOMMENDED_OTHER;
        BurnDetermination actualResult = evaluate(burnPlan, weather);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testHeadfireTooFewPumpers() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 75.0;
        double humidity = 30.0;
        double windSpeed = 10.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.HEADFIRE;
        Double widthOfBlackline = null;
        boolean redFlagWarning = false;
        double burnArea = 80.0;
        Supply pumpers = new Supply(EquipmentName.PUMPER, 0, null, null);
        Supply fuel = new Supply(EquipmentName.FUEL, 8, null, "gallons");
        Supply torches = new Supply(EquipmentName.DRIP_TORCH, 1, null, null);
        Supply rakes = new Supply(EquipmentName.RAKE, 8, null, null);
        Supply backpackPumps = new Supply(EquipmentName.BACKPACK_PUMP, 1, null, null);
        Supply dozers = new Supply(EquipmentName.DOZER, 1, 1, null);
        List<Supply> supplies = new ArrayList<>(Arrays.asList(pumpers, fuel, torches, rakes, backpackPumps, dozers));
        Weather weather = new Weather(probabilityOfRain, totalRainfall, temperature, humidity,
                windSpeed, windDirection, isColdFrontPassing, probabilityOfRainDayBefore);
        BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landType, burnType, todayDate, widthOfBlackline, redFlagWarning, supplies, burnArea);
        BurnDetermination expectedResult = BurnDetermination.NOT_RECOMMENDED_OTHER;
        BurnDetermination actualResult = evaluate(burnPlan, weather);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testHeadfireTooLittleFuel() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 75.0;
        double humidity = 30.0;
        double windSpeed = 10.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.HEADFIRE;
        Double widthOfBlackline = null;
        boolean redFlagWarning = false;
        double burnArea = 80.0;
        Supply pumpers = new Supply(EquipmentName.PUMPER, 1, null, null);
        Supply fuel = new Supply(EquipmentName.FUEL, 7, null, "gallons");
        Supply torches = new Supply(EquipmentName.DRIP_TORCH, 1, null, null);
        Supply rakes = new Supply(EquipmentName.RAKE, 8, null, null);
        Supply backpackPumps = new Supply(EquipmentName.BACKPACK_PUMP, 1, null, null);
        Supply dozers = new Supply(EquipmentName.DOZER, 1, 1, null);
        List<Supply> supplies = new ArrayList<>(Arrays.asList(pumpers, fuel, torches, rakes, backpackPumps, dozers));
        Weather weather = new Weather(probabilityOfRain, totalRainfall, temperature, humidity,
                windSpeed, windDirection, isColdFrontPassing, probabilityOfRainDayBefore);
        BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landType, burnType, todayDate, widthOfBlackline, redFlagWarning, supplies, burnArea);
        BurnDetermination expectedResult = BurnDetermination.NOT_RECOMMENDED_OTHER;
        BurnDetermination actualResult = evaluate(burnPlan, weather);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testHeadfireTooFewTorches() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 75.0;
        double humidity = 30.0;
        double windSpeed = 10.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.HEADFIRE;
        Double widthOfBlackline = null;
        boolean redFlagWarning = false;
        double burnArea = 80.0;
        Supply pumpers = new Supply(EquipmentName.PUMPER, 1, null, null);
        Supply fuel = new Supply(EquipmentName.FUEL, 8, null, "gallons");
        Supply torches = new Supply(EquipmentName.DRIP_TORCH, 0, null, null);
        Supply rakes = new Supply(EquipmentName.RAKE, 8, null, null);
        Supply backpackPumps = new Supply(EquipmentName.BACKPACK_PUMP, 1, null, null);
        Supply dozers = new Supply(EquipmentName.DOZER, 1, 1, null);
        List<Supply> supplies = new ArrayList<>(Arrays.asList(pumpers, fuel, torches, rakes, backpackPumps, dozers));
        Weather weather = new Weather(probabilityOfRain, totalRainfall, temperature, humidity,
                windSpeed, windDirection, isColdFrontPassing, probabilityOfRainDayBefore);
        BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landType, burnType, todayDate, widthOfBlackline, redFlagWarning, supplies, burnArea);
        BurnDetermination expectedResult = BurnDetermination.NOT_RECOMMENDED_OTHER;
        BurnDetermination actualResult = evaluate(burnPlan, weather);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testHeadfireTooFewRakes() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 75.0;
        double humidity = 30.0;
        double windSpeed = 10.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.HEADFIRE;
        Double widthOfBlackline = null;
        boolean redFlagWarning = false;
        double burnArea = 80.0;
        Supply pumpers = new Supply(EquipmentName.PUMPER, 1, null, null);
        Supply fuel = new Supply(EquipmentName.FUEL, 8, null, "gallons");
        Supply torches = new Supply(EquipmentName.DRIP_TORCH, 1, null, null);
        Supply rakes = new Supply(EquipmentName.RAKE, 7, null, null);
        Supply backpackPumps = new Supply(EquipmentName.BACKPACK_PUMP, 1, null, null);
        Supply dozers = new Supply(EquipmentName.DOZER, 1, 1, null);
        List<Supply> supplies = new ArrayList<>(Arrays.asList(pumpers, fuel, torches, rakes, backpackPumps, dozers));
        Weather weather = new Weather(probabilityOfRain, totalRainfall, temperature, humidity,
                windSpeed, windDirection, isColdFrontPassing, probabilityOfRainDayBefore);
        BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landType, burnType, todayDate, widthOfBlackline, redFlagWarning, supplies, burnArea);
        BurnDetermination expectedResult = BurnDetermination.NOT_RECOMMENDED_OTHER;
        BurnDetermination actualResult = evaluate(burnPlan, weather);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testHeadfireTooFewBackpackPumps() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 75.0;
        double humidity = 30.0;
        double windSpeed = 10.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.HEADFIRE;
        Double widthOfBlackline = null;
        boolean redFlagWarning = false;
        double burnArea = 80.0;
        Supply pumpers = new Supply(EquipmentName.PUMPER, 1, null, null);
        Supply fuel = new Supply(EquipmentName.FUEL, 8, null, "gallons");
        Supply torches = new Supply(EquipmentName.DRIP_TORCH, 1, null, null);
        Supply rakes = new Supply(EquipmentName.RAKE, 8, null, null);
        Supply backpackPumps = new Supply(EquipmentName.BACKPACK_PUMP, 0, null, null);
        Supply dozers = new Supply(EquipmentName.DOZER, 1, 1, null);
        List<Supply> supplies = new ArrayList<>(Arrays.asList(pumpers, fuel, torches, rakes, backpackPumps, dozers));
        Weather weather = new Weather(probabilityOfRain, totalRainfall, temperature, humidity,
                windSpeed, windDirection, isColdFrontPassing, probabilityOfRainDayBefore);
        BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landType, burnType, todayDate, widthOfBlackline, redFlagWarning, supplies, burnArea);
        BurnDetermination expectedResult = BurnDetermination.NOT_RECOMMENDED_OTHER;
        BurnDetermination actualResult = evaluate(burnPlan, weather);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testHeadfireTooFewDozers() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 75.0;
        double humidity = 30.0;
        double windSpeed = 10.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.HEADFIRE;
        Double widthOfBlackline = null;
        boolean redFlagWarning = false;
        double burnArea = 80.0;
        Supply pumpers = new Supply(EquipmentName.PUMPER, 1, null, null);
        Supply fuel = new Supply(EquipmentName.FUEL, 8, null, "gallons");
        Supply torches = new Supply(EquipmentName.DRIP_TORCH, 1, null, null);
        Supply rakes = new Supply(EquipmentName.RAKE, 8, null, null);
        Supply backpackPumps = new Supply(EquipmentName.BACKPACK_PUMP, 1, null, null);
        Supply dozers = new Supply(EquipmentName.DOZER, 0, 1, null);
        List<Supply> supplies = new ArrayList<>(Arrays.asList(pumpers, fuel, torches, rakes, backpackPumps, dozers));
        Weather weather = new Weather(probabilityOfRain, totalRainfall, temperature, humidity,
                windSpeed, windDirection, isColdFrontPassing, probabilityOfRainDayBefore);
        BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landType, burnType, todayDate, widthOfBlackline, redFlagWarning, supplies, burnArea);
        BurnDetermination expectedResult = BurnDetermination.NOT_RECOMMENDED_OTHER;
        BurnDetermination actualResult = evaluate(burnPlan, weather);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testHeadfireSupplyOverCapacity() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 75.0;
        double humidity = 30.0;
        double windSpeed = 10.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.HEADFIRE;
        Double widthOfBlackline = null;
        boolean redFlagWarning = false;
        double burnArea = 80.0;
        Supply pumpers = new Supply(EquipmentName.PUMPER, 1, null, null);
        Supply fuel = new Supply(EquipmentName.FUEL, 10, 8, "gallons");
        Supply torches = new Supply(EquipmentName.DRIP_TORCH, 1, null, null);
        Supply rakes = new Supply(EquipmentName.RAKE, 8, null, null);
        Supply backpackPumps = new Supply(EquipmentName.BACKPACK_PUMP, 1, null, null);
        Supply dozers = new Supply(EquipmentName.DOZER, 1, 1, null);
        List<Supply> supplies = new ArrayList<>(Arrays.asList(pumpers, fuel, torches, rakes, backpackPumps, dozers));
        Weather weather = new Weather(probabilityOfRain, totalRainfall, temperature, humidity,
                windSpeed, windDirection, isColdFrontPassing, probabilityOfRainDayBefore);
        BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landType, burnType, todayDate, widthOfBlackline, redFlagWarning, supplies, burnArea);
        BurnDetermination expectedResult = BurnDetermination.NOT_RECOMMENDED_OTHER;
        BurnDetermination actualResult = evaluate(burnPlan, weather);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testHeadfireSupplyMissingPumpers() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 75.0;
        double humidity = 30.0;
        double windSpeed = 10.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.HEADFIRE;
        Double widthOfBlackline = null;
        boolean redFlagWarning = false;
        double burnArea = 80.0;
        Supply fuel = new Supply(EquipmentName.FUEL, 8, null, "gallons");
        Supply torches = new Supply(EquipmentName.DRIP_TORCH, 1, null, null);
        Supply rakes = new Supply(EquipmentName.RAKE, 8, null, null);
        Supply backpackPumps = new Supply(EquipmentName.BACKPACK_PUMP, 1, null, null);
        Supply dozers = new Supply(EquipmentName.DOZER, 1, 1, null);
        List<Supply> supplies = new ArrayList<>(Arrays.asList(fuel, torches, rakes, backpackPumps, dozers));
        Weather weather = new Weather(probabilityOfRain, totalRainfall, temperature, humidity,
                windSpeed, windDirection, isColdFrontPassing, probabilityOfRainDayBefore);
        BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landType, burnType, todayDate, widthOfBlackline, redFlagWarning, supplies, burnArea);
        BurnDetermination expectedResult = BurnDetermination.NOT_RECOMMENDED_OTHER;
        BurnDetermination actualResult = evaluate(burnPlan, weather);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testHeadfireSupplyMissingFuel() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 75.0;
        double humidity = 30.0;
        double windSpeed = 10.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.HEADFIRE;
        Double widthOfBlackline = null;
        boolean redFlagWarning = false;
        double burnArea = 80.0;
        Supply pumpers = new Supply(EquipmentName.PUMPER, 1, null, null);

        Supply torches = new Supply(EquipmentName.DRIP_TORCH, 1, null, null);
        Supply rakes = new Supply(EquipmentName.RAKE, 8, null, null);
        Supply backpackPumps = new Supply(EquipmentName.BACKPACK_PUMP, 1, null, null);
        Supply dozers = new Supply(EquipmentName.DOZER, 1, 1, null);
        List<Supply> supplies = new ArrayList<>(Arrays.asList(pumpers, torches, rakes, backpackPumps, dozers));
        Weather weather = new Weather(probabilityOfRain, totalRainfall, temperature, humidity,
                windSpeed, windDirection, isColdFrontPassing, probabilityOfRainDayBefore);
        BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landType, burnType, todayDate, widthOfBlackline, redFlagWarning, supplies, burnArea);
        BurnDetermination expectedResult = BurnDetermination.NOT_RECOMMENDED_OTHER;
        BurnDetermination actualResult = evaluate(burnPlan, weather);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testHeadfireSupplyMissingTorches() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 75.0;
        double humidity = 30.0;
        double windSpeed = 10.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.HEADFIRE;
        Double widthOfBlackline = null;
        boolean redFlagWarning = false;
        double burnArea = 80.0;
        Supply pumpers = new Supply(EquipmentName.PUMPER, 1, null, null);
        Supply fuel = new Supply(EquipmentName.FUEL, 8, null, "gallons");

        Supply rakes = new Supply(EquipmentName.RAKE, 8, null, null);
        Supply backpackPumps = new Supply(EquipmentName.BACKPACK_PUMP, 1, null, null);
        Supply dozers = new Supply(EquipmentName.DOZER, 1, 1, null);
        List<Supply> supplies = new ArrayList<>(Arrays.asList(pumpers, fuel, rakes, backpackPumps, dozers));
        Weather weather = new Weather(probabilityOfRain, totalRainfall, temperature, humidity,
                windSpeed, windDirection, isColdFrontPassing, probabilityOfRainDayBefore);
        BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landType, burnType, todayDate, widthOfBlackline, redFlagWarning, supplies, burnArea);
        BurnDetermination expectedResult = BurnDetermination.NOT_RECOMMENDED_OTHER;
        BurnDetermination actualResult = evaluate(burnPlan, weather);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testHeadfireSupplyMissingRakes() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 75.0;
        double humidity = 30.0;
        double windSpeed = 10.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.HEADFIRE;
        Double widthOfBlackline = null;
        boolean redFlagWarning = false;
        double burnArea = 80.0;
        Supply pumpers = new Supply(EquipmentName.PUMPER, 1, null, null);
        Supply fuel = new Supply(EquipmentName.FUEL, 8, null, "gallons");
        Supply torches = new Supply(EquipmentName.DRIP_TORCH, 1, null, null);

        Supply backpackPumps = new Supply(EquipmentName.BACKPACK_PUMP, 1, null, null);
        Supply dozers = new Supply(EquipmentName.DOZER, 1, 1, null);
        List<Supply> supplies = new ArrayList<>(Arrays.asList(pumpers, fuel, torches, backpackPumps, dozers));
        Weather weather = new Weather(probabilityOfRain, totalRainfall, temperature, humidity,
                windSpeed, windDirection, isColdFrontPassing, probabilityOfRainDayBefore);
        BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landType, burnType, todayDate, widthOfBlackline, redFlagWarning, supplies, burnArea);
        BurnDetermination expectedResult = BurnDetermination.NOT_RECOMMENDED_OTHER;
        BurnDetermination actualResult = evaluate(burnPlan, weather);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testHeadfireSupplyMissingBackpackPump() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 75.0;
        double humidity = 30.0;
        double windSpeed = 10.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.HEADFIRE;
        Double widthOfBlackline = null;
        boolean redFlagWarning = false;
        double burnArea = 80.0;
        Supply pumpers = new Supply(EquipmentName.PUMPER, 1, null, null);
        Supply fuel = new Supply(EquipmentName.FUEL, 8, null, "gallons");
        Supply torches = new Supply(EquipmentName.DRIP_TORCH, 1, null, null);
        Supply rakes = new Supply(EquipmentName.RAKE, 8, null, null);

        Supply dozers = new Supply(EquipmentName.DOZER, 1, 1, null);
        List<Supply> supplies = new ArrayList<>(Arrays.asList(pumpers, fuel, torches, rakes, dozers));
        Weather weather = new Weather(probabilityOfRain, totalRainfall, temperature, humidity,
                windSpeed, windDirection, isColdFrontPassing, probabilityOfRainDayBefore);
        BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landType, burnType, todayDate, widthOfBlackline, redFlagWarning, supplies, burnArea);
        BurnDetermination expectedResult = BurnDetermination.NOT_RECOMMENDED_OTHER;
        BurnDetermination actualResult = evaluate(burnPlan, weather);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testHeadfireSupplyMissingDozers() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 75.0;
        double humidity = 30.0;
        double windSpeed = 10.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.HEADFIRE;
        Double widthOfBlackline = null;
        boolean redFlagWarning = false;
        double burnArea = 80.0;
        Supply pumpers = new Supply(EquipmentName.PUMPER, 1, null, null);
        Supply fuel = new Supply(EquipmentName.FUEL, 8, null, "gallons");
        Supply torches = new Supply(EquipmentName.DRIP_TORCH, 1, null, null);
        Supply rakes = new Supply(EquipmentName.RAKE, 8, null, null);
        Supply backpackPumps = new Supply(EquipmentName.BACKPACK_PUMP, 1, null, null);

        List<Supply> supplies = new ArrayList<>(Arrays.asList(pumpers, fuel, torches, rakes, backpackPumps));
        Weather weather = new Weather(probabilityOfRain, totalRainfall, temperature, humidity,
                windSpeed, windDirection, isColdFrontPassing, probabilityOfRainDayBefore);
        BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landType, burnType, todayDate, widthOfBlackline, redFlagWarning, supplies, burnArea);
        BurnDetermination expectedResult = BurnDetermination.NOT_RECOMMENDED_OTHER;
        BurnDetermination actualResult = evaluate(burnPlan, weather);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testHeadfireSupplySwattersInsteadOfRakes() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 75.0;
        double humidity = 30.0;
        double windSpeed = 10.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.HEADFIRE;
        Double widthOfBlackline = null;
        boolean redFlagWarning = false;
        double burnArea = 80.0;
        Supply pumpers = new Supply(EquipmentName.PUMPER, 1, null, null);
        Supply fuel = new Supply(EquipmentName.FUEL, 8, null, "gallons");
        Supply torches = new Supply(EquipmentName.DRIP_TORCH, 1, null, null);
        Supply swatters = new Supply(EquipmentName.SWATTER, 8, null, null);
        Supply backpackPumps = new Supply(EquipmentName.BACKPACK_PUMP, 1, null, null);
        Supply dozers = new Supply(EquipmentName.DOZER, 1, 1, null);
        List<Supply> supplies = new ArrayList<>(Arrays.asList(pumpers, fuel, torches, swatters, backpackPumps, dozers));
        Weather weather = new Weather(probabilityOfRain, totalRainfall, temperature, humidity,
                windSpeed, windDirection, isColdFrontPassing, probabilityOfRainDayBefore);
        BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landType, burnType, todayDate, widthOfBlackline, redFlagWarning, supplies, burnArea);
        BurnDetermination expectedResult = BurnDetermination.DESIRED;
        BurnDetermination actualResult = evaluate(burnPlan, weather);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testHeadfireSupplyHandheldPumpInsteadOfBackpackPump() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 75.0;
        double humidity = 30.0;
        double windSpeed = 10.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.HEADFIRE;
        Double widthOfBlackline = null;
        boolean redFlagWarning = false;
        double burnArea = 80.0;
        Supply pumpers = new Supply(EquipmentName.PUMPER, 1, null, null);
        Supply fuel = new Supply(EquipmentName.FUEL, 8, null, "gallons");
        Supply torches = new Supply(EquipmentName.DRIP_TORCH, 1, null, null);
        Supply swatters = new Supply(EquipmentName.SWATTER, 8, null, null);
        Supply backpackPumps = new Supply(EquipmentName.BACKPACK_PUMP, 1, null, null);
        Supply dozers = new Supply(EquipmentName.DOZER, 1, 1, null);
        List<Supply> supplies = new ArrayList<>(Arrays.asList(pumpers, fuel, torches, swatters, backpackPumps, dozers));
        Weather weather = new Weather(probabilityOfRain, totalRainfall, temperature, humidity,
                windSpeed, windDirection, isColdFrontPassing, probabilityOfRainDayBefore);
        BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landType, burnType, todayDate, widthOfBlackline, redFlagWarning, supplies, burnArea);
        BurnDetermination expectedResult = BurnDetermination.DESIRED;
        BurnDetermination actualResult = evaluate(burnPlan, weather);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testHeadfireSupplyExtraNonRequiredThing() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 75.0;
        double humidity = 30.0;
        double windSpeed = 10.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.HEADFIRE;
        Double widthOfBlackline = null;
        boolean redFlagWarning = false;
        double burnArea = 80.0;
        Supply pumpers = new Supply(EquipmentName.PUMPER, 1, null, null);
        Supply fuel = new Supply(EquipmentName.FUEL, 8, null, "gallons");
        Supply torches = new Supply(EquipmentName.DRIP_TORCH, 1, null, null);
        Supply swatters = new Supply(EquipmentName.SWATTER, 8, null, null);
        Supply backpackPumps = new Supply(EquipmentName.BACKPACK_PUMP, 1, null, null);
        Supply dozers = new Supply(EquipmentName.DOZER, 1, 1, null);
        Supply lunches = new Supply(EquipmentName.OTHER, 4, 10, null);
        List<Supply> supplies = new ArrayList<>(Arrays.asList(pumpers, fuel, torches, swatters, backpackPumps, dozers, lunches));
        Weather weather = new Weather(probabilityOfRain, totalRainfall, temperature, humidity,
                windSpeed, windDirection, isColdFrontPassing, probabilityOfRainDayBefore);
        BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landType, burnType, todayDate, widthOfBlackline, redFlagWarning, supplies, burnArea);
        BurnDetermination expectedResult = BurnDetermination.DESIRED;
        BurnDetermination actualResult = evaluate(burnPlan, weather);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testHeadfireRedFlagNoOutside() {
        double probabilityOfRain = 51.0;
        double totalRainfall = 11.0;
        double temperature = 85.0;
        double humidity = 15.0;
        double windSpeed = 25.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = true;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.HEADFIRE;
        Double widthOfBlackline = null;
        boolean redFlagWarning = false;
        double burnArea = 80.0;
        Supply pumpers = new Supply(EquipmentName.PUMPER, 1, null, null);
        Supply fuel = new Supply(EquipmentName.FUEL, 8, null, "gallons");
        Supply torches = new Supply(EquipmentName.DRIP_TORCH, 1, null, null);
        Supply rakes = new Supply(EquipmentName.RAKE, 8, null, null);
        Supply backpackPumps = new Supply(EquipmentName.BACKPACK_PUMP, 1, null, null);
        Supply dozers = new Supply(EquipmentName.DOZER, 1, 1, null);
        List<Supply> supplies = new ArrayList<>(Arrays.asList(pumpers, fuel, torches, rakes, backpackPumps, dozers));
        Weather weather = new Weather(probabilityOfRain, totalRainfall, temperature, humidity,
                windSpeed, windDirection, isColdFrontPassing, probabilityOfRainDayBefore);
        BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landType, burnType, todayDate, widthOfBlackline, redFlagWarning, supplies, burnArea);
        BurnDetermination expectedResult = BurnDetermination.BURNING_PROHIBITED;
        BurnDetermination actualResult = evaluate(burnPlan, weather);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testHeadfireRainProbabilityMissing() {
        Double probabilityOfRain = null;
        double totalRainfall = 0.0;
        double temperature = 75.0;
        double humidity = 30.0;
        double windSpeed = 10.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.HEADFIRE;
        Double widthOfBlackline = null;
        boolean redFlagWarning = false;
        double burnArea = 80.0;
        Supply pumpers = new Supply(EquipmentName.PUMPER, 1, null, null);
        Supply fuel = new Supply(EquipmentName.FUEL, 8, null, "gallons");
        Supply torches = new Supply(EquipmentName.DRIP_TORCH, 1, null, null);
        Supply rakes = new Supply(EquipmentName.RAKE, 8, null, null);
        Supply backpackPumps = new Supply(EquipmentName.BACKPACK_PUMP, 1, null, null);
        Supply dozers = new Supply(EquipmentName.DOZER, 1, 1, null);
        List<Supply> supplies = new ArrayList<>(Arrays.asList(pumpers, fuel, torches, rakes, backpackPumps, dozers));
        Weather weather = new Weather(probabilityOfRain, totalRainfall, temperature, humidity,
                windSpeed, windDirection, isColdFrontPassing, probabilityOfRainDayBefore);
        BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landType, burnType, todayDate, widthOfBlackline, redFlagWarning, supplies, burnArea);
        BurnDetermination expectedResult = BurnDetermination.INDETERMINATE;
        BurnDetermination actualResult = evaluate(burnPlan, weather);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testHeadfireTotalRainfallMissing() {
        double probabilityOfRain = 0.0;
        Double totalRainfall = null;
        double temperature = 75.0;
        double humidity = 30.0;
        double windSpeed = 10.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.HEADFIRE;
        Double widthOfBlackline = null;
        boolean redFlagWarning = false;
        double burnArea = 80.0;
        Supply pumpers = new Supply(EquipmentName.PUMPER, 1, null, null);
        Supply fuel = new Supply(EquipmentName.FUEL, 8, null, "gallons");
        Supply torches = new Supply(EquipmentName.DRIP_TORCH, 1, null, null);
        Supply rakes = new Supply(EquipmentName.RAKE, 8, null, null);
        Supply backpackPumps = new Supply(EquipmentName.BACKPACK_PUMP, 1, null, null);
        Supply dozers = new Supply(EquipmentName.DOZER, 1, 1, null);
        List<Supply> supplies = new ArrayList<>(Arrays.asList(pumpers, fuel, torches, rakes, backpackPumps, dozers));
        Weather weather = new Weather(probabilityOfRain, totalRainfall, temperature, humidity,
                windSpeed, windDirection, isColdFrontPassing, probabilityOfRainDayBefore);
        BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landType, burnType, todayDate, widthOfBlackline, redFlagWarning, supplies, burnArea);
        BurnDetermination expectedResult = BurnDetermination.INDETERMINATE;
        BurnDetermination actualResult = evaluate(burnPlan, weather);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testHeadfireTemperatureMissing() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        Double temperature = null;
        double humidity = 30.0;
        double windSpeed = 10.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.HEADFIRE;
        Double widthOfBlackline = null;
        boolean redFlagWarning = false;
        double burnArea = 80.0;
        Supply pumpers = new Supply(EquipmentName.PUMPER, 1, null, null);
        Supply fuel = new Supply(EquipmentName.FUEL, 8, null, "gallons");
        Supply torches = new Supply(EquipmentName.DRIP_TORCH, 1, null, null);
        Supply rakes = new Supply(EquipmentName.RAKE, 8, null, null);
        Supply backpackPumps = new Supply(EquipmentName.BACKPACK_PUMP, 1, null, null);
        Supply dozers = new Supply(EquipmentName.DOZER, 1, 1, null);
        List<Supply> supplies = new ArrayList<>(Arrays.asList(pumpers, fuel, torches, rakes, backpackPumps, dozers));
        Weather weather = new Weather(probabilityOfRain, totalRainfall, temperature, humidity,
                windSpeed, windDirection, isColdFrontPassing, probabilityOfRainDayBefore);
        BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landType, burnType, todayDate, widthOfBlackline, redFlagWarning, supplies, burnArea);
        BurnDetermination expectedResult = BurnDetermination.INDETERMINATE;
        BurnDetermination actualResult = evaluate(burnPlan, weather);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testHeadfireHumidityMissing() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 75.0;
        Double humidity = null;
        double windSpeed = 10.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.HEADFIRE;
        Double widthOfBlackline = null;
        boolean redFlagWarning = false;
        double burnArea = 80.0;
        Supply pumpers = new Supply(EquipmentName.PUMPER, 1, null, null);
        Supply fuel = new Supply(EquipmentName.FUEL, 8, null, "gallons");
        Supply torches = new Supply(EquipmentName.DRIP_TORCH, 1, null, null);
        Supply rakes = new Supply(EquipmentName.RAKE, 8, null, null);
        Supply backpackPumps = new Supply(EquipmentName.BACKPACK_PUMP, 1, null, null);
        Supply dozers = new Supply(EquipmentName.DOZER, 1, 1, null);
        List<Supply> supplies = new ArrayList<>(Arrays.asList(pumpers, fuel, torches, rakes, backpackPumps, dozers));
        Weather weather = new Weather(probabilityOfRain, totalRainfall, temperature, humidity,
                windSpeed, windDirection, isColdFrontPassing, probabilityOfRainDayBefore);
        BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landType, burnType, todayDate, widthOfBlackline, redFlagWarning, supplies, burnArea);
        BurnDetermination expectedResult = BurnDetermination.INDETERMINATE;
        BurnDetermination actualResult = evaluate(burnPlan, weather);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testHeadfireWindSpeedMissing() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 75.0;
        double humidity = 30.0;
        Double windSpeed = null;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.HEADFIRE;
        Double widthOfBlackline = null;
        boolean redFlagWarning = false;
        double burnArea = 80.0;
        Supply pumpers = new Supply(EquipmentName.PUMPER, 1, null, null);
        Supply fuel = new Supply(EquipmentName.FUEL, 8, null, "gallons");
        Supply torches = new Supply(EquipmentName.DRIP_TORCH, 1, null, null);
        Supply rakes = new Supply(EquipmentName.RAKE, 8, null, null);
        Supply backpackPumps = new Supply(EquipmentName.BACKPACK_PUMP, 1, null, null);
        Supply dozers = new Supply(EquipmentName.DOZER, 1, 1, null);
        List<Supply> supplies = new ArrayList<>(Arrays.asList(pumpers, fuel, torches, rakes, backpackPumps, dozers));
        Weather weather = new Weather(probabilityOfRain, totalRainfall, temperature, humidity,
                windSpeed, windDirection, isColdFrontPassing, probabilityOfRainDayBefore);
        BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landType, burnType, todayDate, widthOfBlackline, redFlagWarning, supplies, burnArea);
        BurnDetermination expectedResult = BurnDetermination.INDETERMINATE;
        BurnDetermination actualResult = evaluate(burnPlan, weather);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testHeadfireWindDirectionMissing() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 75.0;
        double humidity = 30.0;
        double windSpeed = 10.0;
        WindDirection windDirection = null;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.HEADFIRE;
        Double widthOfBlackline = null;
        boolean redFlagWarning = false;
        double burnArea = 80.0;
        Supply pumpers = new Supply(EquipmentName.PUMPER, 1, null, null);
        Supply fuel = new Supply(EquipmentName.FUEL, 8, null, "gallons");
        Supply torches = new Supply(EquipmentName.DRIP_TORCH, 1, null, null);
        Supply rakes = new Supply(EquipmentName.RAKE, 8, null, null);
        Supply backpackPumps = new Supply(EquipmentName.BACKPACK_PUMP, 1, null, null);
        Supply dozers = new Supply(EquipmentName.DOZER, 1, 1, null);
        List<Supply> supplies = new ArrayList<>(Arrays.asList(pumpers, fuel, torches, rakes, backpackPumps, dozers));
        Weather weather = new Weather(probabilityOfRain, totalRainfall, temperature, humidity,
                windSpeed, windDirection, isColdFrontPassing, probabilityOfRainDayBefore);
        BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landType, burnType, todayDate, widthOfBlackline, redFlagWarning, supplies, burnArea);
        BurnDetermination expectedResult = BurnDetermination.INDETERMINATE;
        BurnDetermination actualResult = evaluate(burnPlan, weather);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testHeadfireDayBeforeRainChanceMissing() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 75.0;
        double humidity = 30.0;
        double windSpeed = 10.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        Double probabilityOfRainDayBefore = null;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.HEADFIRE;
        Double widthOfBlackline = null;
        boolean redFlagWarning = false;
        double burnArea = 80.0;
        Supply pumpers = new Supply(EquipmentName.PUMPER, 1, null, null);
        Supply fuel = new Supply(EquipmentName.FUEL, 8, null, "gallons");
        Supply torches = new Supply(EquipmentName.DRIP_TORCH, 1, null, null);
        Supply rakes = new Supply(EquipmentName.RAKE, 8, null, null);
        Supply backpackPumps = new Supply(EquipmentName.BACKPACK_PUMP, 1, null, null);
        Supply dozers = new Supply(EquipmentName.DOZER, 1, 1, null);
        List<Supply> supplies = new ArrayList<>(Arrays.asList(pumpers, fuel, torches, rakes, backpackPumps, dozers));
        Weather weather = new Weather(probabilityOfRain, totalRainfall, temperature, humidity,
                windSpeed, windDirection, isColdFrontPassing, probabilityOfRainDayBefore);
        BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landType, burnType, todayDate, widthOfBlackline, redFlagWarning, supplies, burnArea);
        BurnDetermination expectedResult = BurnDetermination.INDETERMINATE;
        BurnDetermination actualResult = evaluate(burnPlan, weather);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testHeadfireBurnAreaMissing() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 75.0;
        double humidity = 30.0;
        double windSpeed = 10.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.HEADFIRE;
        Double widthOfBlackline = null;
        boolean redFlagWarning = false;
        Double burnArea = null;
        Supply pumpers = new Supply(EquipmentName.PUMPER, 1, null, null);
        Supply fuel = new Supply(EquipmentName.FUEL, 8, null, "gallons");
        Supply torches = new Supply(EquipmentName.DRIP_TORCH, 1, null, null);
        Supply rakes = new Supply(EquipmentName.RAKE, 8, null, null);
        Supply backpackPumps = new Supply(EquipmentName.BACKPACK_PUMP, 1, null, null);
        Supply dozers = new Supply(EquipmentName.DOZER, 1, 1, null);
        List<Supply> supplies = new ArrayList<>(Arrays.asList(pumpers, fuel, torches, rakes, backpackPumps, dozers));
        Weather weather = new Weather(probabilityOfRain, totalRainfall, temperature, humidity,
                windSpeed, windDirection, isColdFrontPassing, probabilityOfRainDayBefore);
        BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landType, burnType, todayDate, widthOfBlackline, redFlagWarning, supplies, burnArea);
        BurnDetermination expectedResult = BurnDetermination.INDETERMINATE;
        BurnDetermination actualResult = evaluate(burnPlan, weather);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void testHeadfireAllValuesMissing() {
        Double probabilityOfRain = null;
        Double totalRainfall = null;
        Double temperature = null;
        Double humidity = null;
        Double windSpeed = null;
        WindDirection windDirection = null;
        boolean isColdFrontPassing = false;
        Double probabilityOfRainDayBefore = null;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.HEADFIRE;
        Double widthOfBlackline = null;
        boolean redFlagWarning = false;
        Double burnArea = null;
        Supply pumpers = new Supply(EquipmentName.PUMPER, 1, null, null);
        Supply fuel = new Supply(EquipmentName.FUEL, 8, null, "gallons");
        Supply torches = new Supply(EquipmentName.DRIP_TORCH, 1, null, null);
        Supply rakes = new Supply(EquipmentName.RAKE, 8, null, null);
        Supply backpackPumps = new Supply(EquipmentName.BACKPACK_PUMP, 1, null, null);
        Supply dozers = new Supply(EquipmentName.DOZER, 1, 1, null);
        List<Supply> supplies = new ArrayList<>(Arrays.asList(pumpers, fuel, torches, rakes, backpackPumps, dozers));
        Weather weather = new Weather(probabilityOfRain, totalRainfall, temperature, humidity,
                windSpeed, windDirection, isColdFrontPassing, probabilityOfRainDayBefore);
        BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landType, burnType, todayDate, widthOfBlackline, redFlagWarning, supplies, burnArea);
        BurnDetermination expectedResult = BurnDetermination.INDETERMINATE;
        BurnDetermination actualResult = evaluate(burnPlan, weather);
        assertEquals(expectedResult, actualResult);
    }
}
