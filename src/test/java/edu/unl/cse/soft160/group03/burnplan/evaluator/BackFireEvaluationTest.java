package edu.unl.cse.soft160.group03.burnplan.evaluator;

import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import static edu.unl.cse.soft160.group03.burnplan.evaluator.BurnPlanEvaluationAlgorithm.evaluate;
import static org.junit.Assert.*;

public class BackFireEvaluationTest {
    @Test
    public void testBackfireAllDesirable() {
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
        BurnType burnType = BurnType.BACKFIRE;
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
    public void testBackfireAllAcceptableTooHighTemperature() {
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
        BurnType burnType = BurnType.BACKFIRE;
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
        BurnDetermination expectedResult = BurnDetermination.NOT_RECOMMENDED_TEMPERATURE;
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
        BurnType burnType = BurnType.BACKFIRE;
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
        BurnType burnType = BurnType.BACKFIRE;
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
        BurnType burnType = BurnType.BACKFIRE;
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
        BurnType burnType = BurnType.BACKFIRE;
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
        BurnType burnType = BurnType.BACKFIRE;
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
        BurnType burnType = BurnType.BACKFIRE;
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
    public void testBackfiredWindDirectionSouthwest() {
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
        BurnType burnType = BurnType.BACKFIRE;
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
    public void testBackfiredWindDirectionSouth() {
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
        BurnType burnType = BurnType.BACKFIRE;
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
    public void testBackfiredWindDirectionSoutheast() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 75.0;
        double humidity = 30.0;
        double windSpeed = 10.0;
        WindDirection windDirection = WindDirection.SOUTHEAST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.BACKFIRE;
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
    public void testBackfiredWindDirectionWest() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 75.0;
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
        BurnType burnType = BurnType.BACKFIRE;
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
    public void testBackfiredWindDirectionEast() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 75.0;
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
        BurnType burnType = BurnType.BACKFIRE;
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
    public void testBackfiredWindDirectionNorth() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 75.0;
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
        BurnType burnType = BurnType.BACKFIRE;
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
    public void testBackfiredWindDirectionNorthwest() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 75.0;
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
        BurnType burnType = BurnType.BACKFIRE;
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
    public void testBackfiredWindDirectionNortheast() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 75.0;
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
        BurnType burnType = BurnType.BACKFIRE;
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
    public void testBackfireColdFront() {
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
        BurnType burnType = BurnType.BACKFIRE;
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
    public void testBackfireRedFlagWarning() {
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
        BurnType burnType = BurnType.BACKFIRE;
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
    public void testBackfireAllDesirableTooLowHumidity() {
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
        BurnType burnType = BurnType.BACKFIRE;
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
    public void testBackfireWindSpeedTooHigh() {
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
        BurnType burnType = BurnType.BACKFIRE;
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
    public void testBackfireTooFewSupplies() {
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
        BurnType burnType = BurnType.BACKFIRE;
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
    public void testBackfireTooFewPumpers() {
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
        BurnType burnType = BurnType.BACKFIRE;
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
    public void testBackfireTooLittleFuel() {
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
        BurnType burnType = BurnType.BACKFIRE;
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
    public void testBackfireTooFewTorches() {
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
        BurnType burnType = BurnType.BACKFIRE;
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
    public void testBackfireTooFewRakes() {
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
        BurnType burnType = BurnType.BACKFIRE;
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
    public void testBackfireTooFewBackpackPumps() {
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
        BurnType burnType = BurnType.BACKFIRE;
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
    public void testBackfireTooFewDozers() {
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
        BurnType burnType = BurnType.BACKFIRE;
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
    public void testBackfireRedFlagWarningNotOutside() {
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
        BurnType burnType = BurnType.BACKFIRE;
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
    public void testBackfireProbabilityMissing() {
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
        BurnType burnType = BurnType.BACKFIRE;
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
    public void testBackfireTotalRainfallMissing() {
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
        BurnType burnType = BurnType.BACKFIRE;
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
    public void testBackfireTemperatureMissing() {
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
        BurnType burnType = BurnType.BACKFIRE;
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
    public void testBackfireHumidityMissing() {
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
        BurnType burnType = BurnType.BACKFIRE;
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
    public void testBackfireWindSpeedMissing() {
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
        BurnType burnType = BurnType.BACKFIRE;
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
    public void testBackfireWindDirectionMissing() {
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
        BurnType burnType = BurnType.BACKFIRE;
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
    public void testBackfireDayBeforeRainProbabilityMissing() {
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
        BurnType burnType = BurnType.BACKFIRE;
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
    public void testBackfireBurnAreaMissing() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 75.0;
        double humidity = 30.0;
        double windSpeed = 10.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        Double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.BACKFIRE;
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
    public void testBackfireAllValuesMissing() {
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
        BurnType burnType = BurnType.BACKFIRE;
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
