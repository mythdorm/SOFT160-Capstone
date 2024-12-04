package edu.unl.cse.soft160.group03.burnplan.evaluator;

import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import static edu.unl.cse.soft160.group03.burnplan.evaluator.BurnPlanEvaluationAlgorithm.evaluate;
import static org.junit.Assert.*;

public class BlacklineEvaluationTest {
    @Test
    public void testBlacklineAllDesirable() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 50.0;
        double humidity = 45.0;
        double windSpeed = 7.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.BLACKLINE;
        Double widthOfBlackline = 100.0;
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
    public void testBlacklineAllAcceptableLowerTemperature() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 42.0;
        double humidity = 37.0;
        double windSpeed = 9.0;
        WindDirection windDirection = WindDirection.WEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.BLACKLINE;
        Double widthOfBlackline = 100.0;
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
    public void testBlacklineAllAcceptableHigherTemperature() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 62.5;
        double humidity = 37.0;
        double windSpeed = 10.0;
        WindDirection windDirection = WindDirection.WEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.BLACKLINE;
        Double widthOfBlackline = 100.0;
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
        BurnType burnType = BurnType.BLACKLINE;
        Double widthOfBlackline = 100.0;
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
        BurnType burnType = BurnType.BLACKLINE;
        Double widthOfBlackline = 100.0;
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
        BurnType burnType = BurnType.BLACKLINE;
        Double widthOfBlackline = 100.0;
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
        BurnType burnType = BurnType.BLACKLINE;
        Double widthOfBlackline = 500.0;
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
        double temperature = 50.5;
        double humidity = 45.0;
        double windSpeed = 7.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 51.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.BLACKLINE;
        Double widthOfBlackline = 100.0;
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
        BurnType burnType = BurnType.BLACKLINE;
        Double widthOfBlackline = 100.0;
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
    public void testBlacklineWindDirectionSouthwest() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 50.0;
        double humidity = 45.0;
        double windSpeed = 7.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.BLACKLINE;
        Double widthOfBlackline = 100.0;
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
    public void testBlacklineWindDirectionSouth() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 50.0;
        double humidity = 45.0;
        double windSpeed = 7.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.BLACKLINE;
        Double widthOfBlackline = 100.0;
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
    public void testBlacklineWindDirectionSoutheast() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 50.0;
        double humidity = 45.0;
        double windSpeed = 7.0;
        WindDirection windDirection = WindDirection.SOUTHEAST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.BLACKLINE;
        Double widthOfBlackline = 100.0;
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
    public void testBlacklineWindDirectionWest() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 50.0;
        double humidity = 45.0;
        double windSpeed = 7.0;
        WindDirection windDirection = WindDirection.WEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.BLACKLINE;
        Double widthOfBlackline = 100.0;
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
    public void testBlacklineWindDirectionEast() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 50.0;
        double humidity = 45.0;
        double windSpeed = 7.0;
        WindDirection windDirection = WindDirection.EAST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.BLACKLINE;
        Double widthOfBlackline = 100.0;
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
    public void testBlacklineWindDirectionNorth() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 50.0;
        double humidity = 45.0;
        double windSpeed = 7.0;
        WindDirection windDirection = WindDirection.NORTH;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.BLACKLINE;
        Double widthOfBlackline = 100.0;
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
    public void testBlacklineWindDirectionNorthwest() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 50.0;
        double humidity = 45.0;
        double windSpeed = 7.0;
        WindDirection windDirection = WindDirection.NORTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.BLACKLINE;
        Double widthOfBlackline = 100.0;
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
    public void testBlacklineWindDirectionNortheast() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 50.0;
        double humidity = 45.0;
        double windSpeed = 7.0;
        WindDirection windDirection = WindDirection.NORTHEAST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.BLACKLINE;
        Double widthOfBlackline = 100.0;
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
    public void testBlacklineColdFront() {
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
        BurnType burnType = BurnType.BLACKLINE;
        Double widthOfBlackline = 100.0;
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
    public void testBlacklineRedFlagWarning() {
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
        BurnType burnType = BurnType.BLACKLINE;
        Double widthOfBlackline = 100.0;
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
    public void testBlacklineAllDesirableTooLowHumidity() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 50.0;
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
        BurnType burnType = BurnType.BLACKLINE;
        Double widthOfBlackline = 100.0;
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
    public void testBlacklineAllDesirableTooHighHumidity() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 50.0;
        double humidity = 70.0;
        double windSpeed = 10.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.BLACKLINE;
        Double widthOfBlackline = 100.0;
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
    public void testBlacklineAllDesirableAcceptableHumidityLow() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 50.0;
        double humidity = 32.0;
        double windSpeed = 7.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.BLACKLINE;
        Double widthOfBlackline = 100.0;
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
    public void testBlacklineAllDesirableAcceptableHumidityHigh() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 50.0;
        double humidity = 62.0;
        double windSpeed = 7.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.BLACKLINE;
        Double widthOfBlackline = 100.0;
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
    public void testBlacklineAllDesirableAcceptableWindSpeed() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 50.0;
        double humidity = 50.0;
        double windSpeed = 9.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.BLACKLINE;
        Double widthOfBlackline = 100.0;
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
    public void testBlacklineWindSpeedTooHigh() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 50.0;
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
        BurnType burnType = BurnType.BLACKLINE;
        Double widthOfBlackline = 100.0;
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
    public void testBlacklineTooLittleWidthLightFuel() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 50.0;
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
        BurnType burnType = BurnType.BLACKLINE;
        Double widthOfBlackline = 99.0;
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
    public void testBlacklineTooLittleWidthHeavyFuel() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 50.0;
        double humidity = 30.0;
        double windSpeed = 21.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.HEAVY;
        BurnType burnType = BurnType.BLACKLINE;
        Double widthOfBlackline = 499.0;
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
    public void testBlacklineTooFewSupplies() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 50.0;
        double humidity = 45.0;
        double windSpeed = 7.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.BLACKLINE;
        Double widthOfBlackline = 100.0;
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
    public void testBlacklineTooFewPumpers() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 50.0;
        double humidity = 45.0;
        double windSpeed = 7.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.BLACKLINE;
        Double widthOfBlackline = 100.0;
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
    public void testBlacklineTooLittleFuel() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 50.0;
        double humidity = 45.0;
        double windSpeed = 7.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.BLACKLINE;
        Double widthOfBlackline = 100.0;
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
    public void testBlacklineTooFewTorches() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 50.0;
        double humidity = 45.0;
        double windSpeed = 7.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.BLACKLINE;
        Double widthOfBlackline = 100.0;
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
    public void testBlacklineTooFewRakes() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 50.0;
        double humidity = 45.0;
        double windSpeed = 7.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.BLACKLINE;
        Double widthOfBlackline = 100.0;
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
    public void testBlacklineTooFewBackpackPumps() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 50.0;
        double humidity = 45.0;
        double windSpeed = 7.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.BLACKLINE;
        Double widthOfBlackline = 100.0;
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
    public void testBlacklineTooFewDozers() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 50.0;
        double humidity = 45.0;
        double windSpeed = 7.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.BLACKLINE;
        Double widthOfBlackline = 100.0;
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
    public void testBlacklineRedFlagWarningNotOutside() {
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
        BurnType burnType = BurnType.BLACKLINE;
        Double widthOfBlackline = 100.0;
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
    public void testBlacklineRainProbabilityMissing() {
        Double probabilityOfRain = null;
        double totalRainfall = 0.0;
        double temperature = 50.0;
        double humidity = 45.0;
        double windSpeed = 7.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.BLACKLINE;
        Double widthOfBlackline = 100.0;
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
    public void testBlacklineTotalRainfallMissing() {
        double probabilityOfRain = 0.0;
        Double totalRainfall = null;
        double temperature = 50.0;
        double humidity = 45.0;
        double windSpeed = 7.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.BLACKLINE;
        Double widthOfBlackline = 100.0;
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
    public void testBlacklineTemperatureMissing() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        Double temperature = null;
        double humidity = 45.0;
        double windSpeed = 7.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.BLACKLINE;
        Double widthOfBlackline = 100.0;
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
    public void testBlacklineHumidityMissing() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 50.0;
        Double humidity = null;
        double windSpeed = 7.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.BLACKLINE;
        Double widthOfBlackline = 100.0;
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
    public void testBlacklineWindSpeedMissing() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 50.0;
        double humidity = 45.0;
        Double windSpeed = null;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.BLACKLINE;
        Double widthOfBlackline = 100.0;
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
    public void testBlacklineWindDirectionMissing() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 50.0;
        double humidity = 45.0;
        double windSpeed = 7.0;
        WindDirection windDirection = null;
        boolean isColdFrontPassing = false;
        double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.BLACKLINE;
        Double widthOfBlackline = 100.0;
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
    public void testBlacklineDayBeforeRainChanceMissing() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 50.0;
        double humidity = 45.0;
        double windSpeed = 7.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        Double probabilityOfRainDayBefore = null;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.BLACKLINE;
        Double widthOfBlackline = 100.0;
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
    public void testBlacklineBurnAreaMissing() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 50.0;
        double humidity = 45.0;
        double windSpeed = 7.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        Double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.BLACKLINE;
        Double widthOfBlackline = 100.0;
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
    public void testBlacklineWidthMissing() {
        double probabilityOfRain = 0.0;
        double totalRainfall = 0.0;
        double temperature = 50.0;
        double humidity = 45.0;
        double windSpeed = 7.0;
        WindDirection windDirection = WindDirection.SOUTHWEST;
        boolean isColdFrontPassing = false;
        Double probabilityOfRainDayBefore = 0.0;
        double latitude = 40.821462297000004;
        double longitude = -96.70127667400597;
        Date burnDate = new Date(2024, 12, 25);
        Date todayDate = new Date(2024, 12, 23);
        LandType landType = LandType.LIGHT;
        BurnType burnType = BurnType.BLACKLINE;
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
    public void testBlacklineAllValuesMissing() {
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
        BurnType burnType = BurnType.BLACKLINE;
        Double widthOfBlackline = 100.0;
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
