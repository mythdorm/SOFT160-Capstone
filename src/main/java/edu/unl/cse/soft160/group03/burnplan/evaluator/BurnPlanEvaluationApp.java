package edu.unl.cse.soft160.group03.burnplan.evaluator;

import edu.unl.cse.soft160.json_connections.connection.RestConnection;
import edu.unl.cse.soft160.json_connections.connector.OpenWeatherConnector;

import java.io.IOException;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;

public class BurnPlanEvaluationApp {
    private static LandType getLandFuelType(Scanner scanner) {
        System.out.println("1 - LIGHT (Grasses and shrubs)");
        System.out.println("2 - HEAVY (Limbs and tree trunks)");
        int choice = Validator.validateIntegerInBetweenRange("Select the land fuel type by entering a number: ", "Land fuel type", scanner, 1, 2);
        if (choice == 1) {
            return LandType.LIGHT;
        }
        return LandType.HEAVY;
    }

    /*
    Takes whatever time frame is given and turns it into an array of 2 different times on a given date
    The result, as said above, will be an array with only two date values; the start and end of the window.
     */
    private static Date[] getTimeFrame(TimeWindow window, Date burnDate) {
        Date[] timeFrame = new Date[2];
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(burnDate);
        if (window == TimeWindow.MIDMORNING_TO_LATE_AFTERNOON) {
            setTimes(calendar, 10, 0, 0);
            timeFrame[0] = calendar.getTime();
            setTimes(calendar, 16, 0, 0);
            timeFrame[1] = calendar.getTime();
        } else if (window == TimeWindow.MIDDAY_TO_LATE_AFTERNOON) {
            setTimes(calendar, 12, 0, 0);
            timeFrame[0] = calendar.getTime();
            setTimes(calendar, 4, 0, 0);
            timeFrame[1] = calendar.getTime();
        }
        return timeFrame;
    }

    private static void setTimes(Calendar calendar, int hour, int minute, int second) {
        calendar.set(Calendar.HOUR, hour);
        calendar.set(Calendar.MINUTE, minute);
        calendar.set(Calendar.SECOND, second);
    }

    private static TimeWindow getTimeWindow(BurnType burnType) {
        TimeWindow timeWindow;
        if (burnType == BurnType.HEADFIRE) {
            timeWindow = TimeWindow.MIDDAY_TO_LATE_AFTERNOON;
        } else if (burnType == BurnType.BLACKLINE) {
            timeWindow = TimeWindow.MIDMORNING_TO_LATE_AFTERNOON;
        } else {
            timeWindow = TimeWindow.MIDMORNING_TO_LATE_AFTERNOON;
        }
        return timeWindow;
    }

    /*
    Please be aware that this ONLY works with month, day, and year.
    If anything else is using this without first modifying the switch statement, it will spit out an error.
     */
    private static int getDateInput(Scanner scanner, String parse) {
        int result = 0;
        switch (parse) {
            case "month":
                do {
                    System.out.print("Please enter the month of the burn date (1-12): ");
                    String input = scanner.next();
                    try {
                        result = Integer.parseInt(input);
                    } catch (NumberFormatException e) {
                        System.out.println("Please enter the month as an integer number. \"" + input + "\" is not an integer number");
                    }
                } while (result < 1 || result > 12);
                break;
            case "day":
                System.out.print("Please enter the day of the burn (1-31): ");
                result = scanner.nextInt();
                break;
            case "year":
                System.out.print("Please enter the year of the burn date: ");
                result = scanner.nextInt();
                break;
            default:
                System.out.println("An error occurred and a method (getDateInput) was used improperly");
                System.exit(1);
        }
        return result;
    }

    /*
    Starts the process of getting the year, month, and date of when the burn will happen.
    It has an if statement at the end that will call itself if the date doesn't meet specifications,
    but it should only ever result in the last, correct, response.
     */
    private static Date getUserDate(Scanner scanner) {
        Date burnDate;
        String[] inputArray = new String[3];
        int year;
        int month;
        int day;
        System.out.print("Enter the burn date (yyyy-mm-dd): ");
        String input = scanner.next();
        if (input.contains("-")) {
            inputArray = input.split("-");
            try {
                year = Integer.parseInt(inputArray[0]);
                month = Integer.parseInt(inputArray[1]);
                day = Integer.parseInt(inputArray[2]);
                burnDate = new Calendar.Builder().setDate(year, month - 1, day).setTimeOfDay(0, 0, 0).build().getTime();
                Date today = Calendar.getInstance().getTime();
                Calendar calendar = Calendar.getInstance();
                calendar.add(Calendar.DATE, 1);
                setTimes(calendar, 0, 0, 0);
                Date startWindow = calendar.getTime();

                calendar = Calendar.getInstance();
                calendar.add(Calendar.DATE, 4);
                setTimes(calendar, 23, 59, 59);
                Date endWindow = calendar.getTime();

                if (burnDate.before(today)) {
                    System.out.println("Burn date must be after today.");
                    burnDate = getUserDate(scanner);
                } else if (burnDate.before(startWindow) || burnDate.after(endWindow)) {
                    System.out.println("Burn date must be between 2 and 5 days in the future.");
                    burnDate = getUserDate(scanner);
                }
            } catch (NumberFormatException numberFormatException) {
                System.out.println("The date must be in integer format.");
                burnDate = getUserDate(scanner);
            } catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                System.out.println("The date must be in a proper format");
                burnDate = getUserDate(scanner);
            }
        } else {
            System.out.println("Burn date is the wrong format.");
            burnDate = getUserDate(scanner);
        }

        return burnDate;
    }

    private static TimeWindow getUserTimeFrame() {
        Scanner scanner = new Scanner(System.in);
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("h:mm a");
        LocalTime burnStartTime = null;
        LocalTime burnEndTime = null;

        boolean isValidInput = false;
        TimeWindow timeWindow = null;

        while (!isValidInput) {
            try {
                System.out.print("Input the start time of your burn (hh:mm AM/PM): ");
                burnStartTime = LocalTime.parse(scanner.nextLine().toUpperCase(), timeFormatter);

                System.out.print("Input the end time of your burn (hh:mm AM/PM): ");
                burnEndTime = LocalTime.parse(scanner.nextLine().toUpperCase(), timeFormatter);

                if (burnStartTime.isBefore(LocalTime.of(10, 0))) { // Before 10:00 AM
                    System.out.println("Invalid: Burn start time cannot be before 10:00 AM.");
                } else if (burnEndTime.isAfter(LocalTime.of(16, 0))) { // After 4:00 PM
                    System.out.println("Invalid: Burn end time cannot be after 4:00 PM.");
                } else if (burnEndTime.isBefore(burnStartTime)) {
                    System.out.println("Invalid: Burn end time cannot be before burn start time.");
                } else {
                    System.out.println("Burn start time: " + burnStartTime.format(timeFormatter));
                    System.out.println("Burn end time: " + burnEndTime.format(timeFormatter));
                    timeWindow = determineTimeWindow(burnStartTime, burnEndTime);
                    isValidInput = true;
                }
            } catch (DateTimeParseException e) {
                System.out.println("Invalid time format. Please use the format 'Hour:Minutes AM/PM'.");
            }
        }
        return timeWindow;
    }

    private static TimeWindow determineTimeWindow(LocalTime burnStartTime, LocalTime burnEndTime) {
        LocalTime midMorningStart = LocalTime.of(10, 0); // 10:00 AM
        LocalTime lateAfternoonEnd = LocalTime.of(16, 0); // 4:00 PM
        LocalTime middayStart = LocalTime.of(12, 0); // 12:00 PM

        if (!burnStartTime.isBefore(midMorningStart) && !burnEndTime.isAfter(lateAfternoonEnd)) {
            if (!burnStartTime.isBefore(middayStart)) {
                return TimeWindow.MIDDAY_TO_LATE_AFTERNOON;
            } else {
                return TimeWindow.MIDMORNING_TO_LATE_AFTERNOON;
            }
        }
        return null;
    }

    private static double getLocation(String measurement, Scanner scanner) {
        double result;
        if (measurement.equals("Latitude")) {
            result = Validator.validateInBetweenRange("Enter the " + measurement + " of the location: ", measurement, scanner, -90, 90);
        } else {
            result = Validator.validateInBetweenRange("Enter the " + measurement + " of the location: ", measurement, scanner, -180, 180);
        }
        return result;
    }

    private static double getBlacklineWidth(Scanner scanner) {
        return Validator.validatePositiveNumber("Enter the width of the blackline: ", "Blackline width", scanner);
    }

    private static boolean getIsColdFrontExpected(Scanner scanner) {
        return Validator.validateYesOrNo("Is there a cold front expected to pass within 12 hours of the end of the burn window? (Y/N): ", scanner);
    }

    private static boolean getIsBanningBurned(Scanner scanner) {
        return Validator.validateYesOrNo("Is a ban on burning declared? (Y/N): ", scanner);
    }

    private static double getAcres(Scanner scanner) {
        return Validator.validatePositiveNumber("Enter the number of acres to be burned: ", "Acres", scanner);
    }

    private static BurnType getBurnType(Scanner scanner) {
        System.out.println("1 - HEADFIRE");
        System.out.println("2 - BACKFIRE");
        System.out.println("3 - BLACKLINE");
        int choice = Validator.validateIntegerInBetweenRange("Select the type of prescribed burn by entering a number: ", "Burn type", scanner, 1, 3);
        System.out.print("You selected: ");
        switch (choice) {
            case 1:
                System.out.println("HEADFIRE");
                return BurnType.HEADFIRE;
            case 2:
                System.out.println("BACKFIRE");
                return BurnType.BACKFIRE;
            default:
                System.out.println("BLACKLINE");
                return BurnType.BLACKLINE;
        }
    }

    private static List<Supply> getUserSupplies(Scanner scanner) {
        ArrayList<Supply> supplies = new ArrayList<>();

        System.out.println("For the following, input the number of the supply available on the day of the burn");

        // Watch this type casting for potential errors, especially at boundaries
        int pumpers = (int) Validator.validateNumberGreaterThanOrEqualToValue("How many pumpers do you have?: ", "Pumpers", scanner, 0);
        supplies.add(new Supply(EquipmentName.PUMPER, pumpers, null, "units"));

        int gallonsOfFuel = (int) Validator.validateNumberGreaterThanOrEqualToValue("How many gallons of fire starting fuel do you have?: ", "Gallons of fuel", scanner, 0);
        supplies.add(new Supply(EquipmentName.FUEL, gallonsOfFuel, null, "gallons"));

        int dripTorches = (int) Validator.validateNumberGreaterThanOrEqualToValue("How many drip torches do you have?: ", "Drip torches", scanner, 0);
        supplies.add(new Supply(EquipmentName.DRIP_TORCH, dripTorches, null, "units"));

        int rakesOrSwatters = (int) Validator.validateNumberGreaterThanOrEqualToValue("How many rakes/fire swatters do you have?: ", "Rakes/fire swatters", scanner, 0);
        supplies.add(new Supply(EquipmentName.RAKE, rakesOrSwatters, null, "units"));

        boolean hasBackpackPump = Validator.validateYesOrNo("Do you have at least one backpack pump? (Y/N): ", scanner);
        if (hasBackpackPump) {
            supplies.add(new Supply(EquipmentName.BACKPACK_PUMP, 1, null, "units"));
        }

        boolean hasDozer = Validator.validateYesOrNo("Do you have a dozer? (Y/N): ", scanner);
        if (hasDozer) {
            supplies.add(new Supply(EquipmentName.DOZER, 1, null, "units"));
        }

        boolean hasOtherSupplies = Validator.validateYesOrNo("Do you have any other supplies available? (Y/N): ", scanner);
        if (hasOtherSupplies) {
            supplies.add(new Supply(EquipmentName.OTHER, 1, null, "units"));
        }

        return supplies;
    }

    private static Weather getWeather(Date date, boolean isColdFrontExpected, OpenWeatherConnector connector) {
        Weather weather = null;

        try {
            double probabilityOfRain = connector.getProbabilityOfPrecipitation(date);

            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);

            calendar.set(Calendar.HOUR_OF_DAY, 0);
            calendar.set(Calendar.MINUTE, 0);
            calendar.set(Calendar.SECOND, 0);
            calendar.set(Calendar.MILLISECOND, 0);
            Date startOfBurnDay = calendar.getTime();

            calendar.set(Calendar.HOUR_OF_DAY, 23);
            calendar.set(Calendar.MINUTE, 59);
            calendar.set(Calendar.SECOND, 59);
            calendar.set(Calendar.MILLISECOND, 999);
            Date endOfBurnDay = calendar.getTime();

            List<Date> timestamps = connector.getTimestamps();
            double totalRainfall = 0.0;
            for (Date timestamp : timestamps) {
                if (timestamp.after(startOfBurnDay) && timestamp.before(endOfBurnDay)) {
                    totalRainfall += connector.getThreeHourRainfall(timestamp);
                }
            }

            double humidity = connector.getHumidity(date);

            double temperature = connector.getTemperature(date);

            double windSpeed = connector.getWindSpeed(date);

            long windDirectionDegrees = connector.getWindDirection(date);
            WindDirection windDirection = getWindCardinalDirection(windDirectionDegrees);

            calendar.setTime(date);
            calendar.add(Calendar.DAY_OF_YEAR, -1);
            Date dayBeforeDate = calendar.getTime();
            double probabilityOfRainDayBefore = connector.getProbabilityOfPrecipitation(dayBeforeDate);

            weather = new Weather(probabilityOfRain, totalRainfall, temperature, humidity, windSpeed, windDirection, isColdFrontExpected, probabilityOfRainDayBefore);

        } catch (NoSuchElementException noSuchElementException) {
            // Print the error message if data is not available
            System.out.println("The requested data is not available for " + date + ". Please ensure the date is valid and matches the data in the JSON file.");
            System.exit(2); // Exit early by returning null
        } catch (NullPointerException nullPointerException) {
            // Print the error message if data is not available
            System.out.println("The requested data is not available for " + date + ". Please ensure the date is valid and matches the data in the JSON file.");
            System.exit(2); // Exit early by returning null
        }

        return weather;
    }

    private static WindDirection getWindCardinalDirection(long windDirectionDegrees) {
        WindDirection windDirection;
        if (windDirectionDegrees >= 337.5 || windDirectionDegrees < 22.5) {
            windDirection = WindDirection.NORTH;
        } else if (windDirectionDegrees >= 22.5 && windDirectionDegrees < 67.5) {
            windDirection = WindDirection.NORTHEAST;
        } else if (windDirectionDegrees >= 67.5 && windDirectionDegrees < 112.5) {
            windDirection = WindDirection.EAST;
        } else if (windDirectionDegrees >= 112.5 && windDirectionDegrees < 157.5) {
            windDirection = WindDirection.SOUTHEAST;
        } else if (windDirectionDegrees >= 157.5 && windDirectionDegrees < 202.5) {
            windDirection = WindDirection.SOUTH;
        } else if (windDirectionDegrees >= 202.5 && windDirectionDegrees < 247.5) {
            windDirection = WindDirection.SOUTHWEST;
        } else if (windDirectionDegrees >= 247.5 && windDirectionDegrees < 292.5) {
            windDirection = WindDirection.WEST;
        } else {
            windDirection = WindDirection.NORTHWEST;
        }
        return windDirection;
    }

    private static String checkSupplyMeetsRequirements(Supply checkedSupply, Supply fuel, double landArea) {
        String result = "Meets Requirements";
        double required;

        switch (checkedSupply.getItemName()) {
            case FUEL:
                required = landArea / 10;
                if (checkedSupply.getQuantityOfItem() < required) {
                    result = "Does Not Meet Requirements";
                }
                break;
            case DRIP_TORCH:
                required = fuel.getQuantityOfItem() / 10;
                if (checkedSupply.getQuantityOfItem() < required) {
                    result = "Does Not Meet Requirements";
                }
                break;
            case PUMPER:
                required = landArea / 80;
                if (checkedSupply.getQuantityOfItem() < required) {
                    result = "Does Not Meet Requirements";
                }
                break;
            case RAKE:
            case SWATTER:
                required = landArea / 10;
                if (checkedSupply.getQuantityOfItem() < required) {
                    result = "Does Not Meet Requirements";
                }
                break;
            case BACKPACK_PUMP:
                if (checkedSupply.getQuantityOfItem() < 1) {
                    result = "Does Not Meet Requirements";
                }
                break;
            case DOZER:
                if (checkedSupply.getQuantityOfItem() != 1) {
                    result = "Does Not Meet Requirements";
                }
                break;
            case OTHER:
                result = "Has no effect on requirements";
                break;
            default:
                result = "Does Not Meet Requirements";
        }

        return result;
    }

    private static String getAcceptableWeatherRange(BurnType burnType, WeatherParameter weatherParameter) {
        String result = "";

        switch (burnType) {
            case BACKFIRE:
                switch (weatherParameter) {
                    case TEMPERATURE:
                        result = "maximum recommended 80°F";
                        break;
                    case WIND_SPEED:
                        result = "maximum recommended 20 mph";
                        break;
                    case HUMIDITY:
                        result = "minimum recommended 20%";
                        break;
                    case WIND_DIRECTION:
                        result = "Any wind direction";
                        break;
                }
                break;
            case BLACKLINE:
                switch (weatherParameter) {
                    case TEMPERATURE:
                        result = "40-60°F desired, 35-65°F accepted";
                        break;
                    case WIND_SPEED:
                        result = "0-8 mph desired, 0-10 mph accepted";
                        break;
                    case HUMIDITY:
                        result = "40-60% desired, 30-65% accepted";
                        break;
                    case WIND_DIRECTION:
                        result = "Any wind direction";
                        break;
                }
                break;
            case HEADFIRE:
                switch (weatherParameter) {
                    case TEMPERATURE:
                        result = "70-80°F desired, 60-85°F accepted";
                        break;
                    case WIND_SPEED:
                        result = "8-15 mph desired, 5-20 mph accepted";
                        break;
                    case HUMIDITY:
                        result = "25-40% desired, 20-45% accepted";
                        break;
                    case WIND_DIRECTION:
                        result = "Southwest desired, from South to West accepted";
                        break;
                }
                break;
        }

        return result;
    }


    private static void outputResults(String userBurnPlanEvaluationInput, Date todaysDate, Date burnDate, BurnPlan burnPlan, double acres, LandType landFuelType, BurnType burnType, List<Supply> supplies, Weather weather, BurnDetermination determination) {
        System.out.println("\n--------------------------------------");
        System.out.println("BURN PLAN REPORT FOR \"" + userBurnPlanEvaluationInput + "\"");
        System.out.println("Burn plan generated on: " + todaysDate);
        System.out.println("Proposed burn date: " + burnDate);
        System.out.println("\nBurn Location");
        System.out.println("Latitude: " + burnPlan.getLatitude());
        System.out.println("Longitude: " + burnPlan.getLongitude());
        System.out.println("Size of area: " + acres + " acres");
        System.out.println("\nLand fuel type: " + landFuelType);
        System.out.println("Type of burn: " + burnType);
        System.out.println("\nSupplies");
        for (Supply supply : supplies) {
            EquipmentName supplyName = supply.getItemName();
            switch (supplyName) {
                case PUMPER:
                    System.out.print("Pumper");
                    break;
                case FUEL:
                    System.out.print("Fire-starting fuel");
                    break;
                case DRIP_TORCH:
                    System.out.print("Drip torches");
                    break;
                case RAKE:
                    System.out.print("Rakes/swatters");
                    break;
                case BACKPACK_PUMP:
                    System.out.print("Backpack pumps");
                    break;
                case DOZER:
                    System.out.print("Dozers");
                    break;
                case OTHER:
                    System.out.print("Other supplies");
                    break;
            }
            System.out.println(": " + supply.getQuantityOfItem() + " (" + checkSupplyMeetsRequirements(supply, supplies.get(1), acres) + ")");
        }
        System.out.println("\nWeather");
        System.out.println("Probability of Rain: " + weather.getProbabilityOfRain() + "%");
        System.out.println("Total Rainfall: " + weather.getTotalRainfall() + " millimeters");
        System.out.println("Humidity: " + weather.getHumidity() + "% (" + getAcceptableWeatherRange(burnType, WeatherParameter.HUMIDITY) + ")");
        System.out.println("Temperature: " + weather.getTemperature() + "°F (" + getAcceptableWeatherRange(burnType, WeatherParameter.TEMPERATURE) + ")");
        System.out.println("Wind Speed: " + weather.getWindSpeed() + " mph (" + getAcceptableWeatherRange(burnType, WeatherParameter.WIND_SPEED) + ")");
        System.out.println("Wind Direction: " + weather.getWindDirection() + " (" + getAcceptableWeatherRange(burnType, WeatherParameter.WIND_DIRECTION) + ")");
        System.out.println("Cold Front Expected: " + weather.isIsColdFrontPassing());
        System.out.println("Probability of Rain on Day Before: " + weather.getProbabilityOfRainDayBefore() + "%");

        System.out.print("\nEvaluation: ");
        switch (determination) {
            case ACCEPTABLE:
                System.out.println("Acceptable\n(Conditions meet minimum requirements)");
                break;
            case DESIRED:
                System.out.println("Desired\n(Conditions are highly favorable)");
                break;
            case BURNING_PROHIBITED:
                System.out.println("Burning is prohibited\n(Outdoor banning is burned or there are red flag conditions)");
                break;
            case NOT_RECOMMENDED_TEMPERATURE:
                System.out.println("Not Recommended due to temperature\n(Unfavorable temperature conditions)");
                break;
            case NOT_RECOMMENDED_WIND:
                System.out.println("Not Recommended due to temperature\n(Unfavorable wind conditions)");
                break;
            case NOT_RECOMMENDED_OTHER:
                System.out.println("Not Recommended for other reason\n(Conditions or supplies do not meet minimum requirements)");
                break;
            case INDETERMINATE:
                System.out.println("Indeterminate\n(Too little data to make a determination)");
                break;
        }

        System.out.println("--------------------------------------");
    }


    public static void main(String[] args) {
        System.out.println("Welcome to the Burn Plan Evaluation app");

        String apiKey = null;
        try {
            apiKey = RestConnection.getApiKey("openweathermap");
        } catch (IOException ioException) {
            // If apikeys.json exists, with field "openweathermap" but no API key, then the
            // program will still attempt to run with a warning, but not be able to get any data
            // Not sure if there is a fix for this or not.
            System.out.println("Unable to get API key. Please make sure you have set it up correctly. Program will now exit.");
            System.exit(1);
        }

        OpenWeatherConnector connector = null;

        Scanner scanner = new Scanner(System.in);

        System.out.print("\nEnter \"New\" to generate a new Burn Plan evaluation using real weather forecast data, or enter the name of the JSON file (extension included) you would like to test: ");
        String userBurnPlanEvaluationInput = scanner.nextLine();
        boolean isValidInput = false;

        while (!isValidInput) {
            if (userBurnPlanEvaluationInput.equalsIgnoreCase("New")) {
                connector = new OpenWeatherConnector("forecast", apiKey);
                boolean continueGeneratingReports = true;
                int reportCount = 1;
                while (continueGeneratingReports) {
                    BurnType burnType = getBurnType(scanner);

                    Date burnDate = getUserDate(scanner);
                    Date[] timeFrame = getTimeFrame(getTimeWindow(burnType), burnDate);
                    double latitude = getLocation("Latitude", scanner);
                    double longitude = getLocation("Longitude", scanner);

                    TimeWindow timeWindow = getUserTimeFrame();

                    if (timeWindow != null) {
                        System.out.println("The burn time falls in: " + timeWindow);
                    } else {
                        System.out.println("The burn time is invalid.");
                    }

                    LandType landFuelType = getLandFuelType(scanner);

                    Double blacklineWidth = null;
                    if (burnType == BurnType.BLACKLINE) {
                        blacklineWidth = getBlacklineWidth(scanner);
                    }
                    double required = 0.0;
                    if (landFuelType == LandType.LIGHT) {
                        required = 100.0;
                    } else if (landFuelType == LandType.HEAVY) {
                        required = 500.0;
                    }

                    if (burnType == BurnType.BLACKLINE && blacklineWidth < required) {
                        do {
                            System.out.print("Blackline width must be at least ");
                            if (landFuelType == LandType.LIGHT) {
                                System.out.println("100 meters in width.");
                            } else {
                                System.out.println("500 meters in width.");
                            }
                            blacklineWidth = getBlacklineWidth(scanner);
                        } while (blacklineWidth < required);
                    }

                    boolean isBanningBurned = getIsBanningBurned(scanner);

                    double acres = getAcres(scanner);
                    List<Supply> supplies = getUserSupplies(scanner);

                    boolean isColdFrontExpected = getIsColdFrontExpected(scanner);
                    try {
                        connector.retrieveData("lat=" + latitude + "&lon=" + longitude + "&appid=" + apiKey + "&units=imperial");
                    } catch (IOException ioException) {
                        System.out.println("Unable to retrieve data");
                        System.exit(1);
                    }
                    Weather weather = getWeather(burnDate, isColdFrontExpected, connector);
                    Date todaysDate = Calendar.getInstance().getTime();
                    BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landFuelType, burnType, todaysDate, blacklineWidth, isBanningBurned, supplies, acres);
                    BurnDetermination determination = BurnPlanEvaluationAlgorithm.evaluate(burnPlan, weather);

                    outputResults(userBurnPlanEvaluationInput, todaysDate, burnDate, burnPlan, acres, landFuelType, burnType, supplies, weather, determination);

                    continueGeneratingReports = Validator.validateYesOrNo("\nWould you like to generate another burn plan? (Y/N): ", scanner);
                    reportCount++;
                }
                isValidInput = true;
            } else {
                try {
                    connector = new OpenWeatherConnector("forecast");
                    connector.retrieveData(userBurnPlanEvaluationInput);
                    // if the line before doesn't throw an error, then
                    isValidInput = true;

                    // Still get data from the user that isn't provided by the API
                    BurnType burnType = getBurnType(scanner);
                    LandType landFuelType = getLandFuelType(scanner);

                    Double blacklineWidth = null;
                    if (burnType == BurnType.BLACKLINE) {
                        blacklineWidth = getBlacklineWidth(scanner);
                    }
                    double required = 0.0;
                    if (landFuelType == LandType.LIGHT) {
                        required = 100.0;
                    } else if (landFuelType == LandType.HEAVY) {
                        required = 500.0;
                    }

                    if (burnType == BurnType.BLACKLINE && blacklineWidth < required) {
                        do {
                            System.out.print("Blackline width must be at least ");
                            if (landFuelType == LandType.LIGHT) {
                                System.out.println("100 meters in width.");
                            } else {
                                System.out.println("500 meters in width.");
                            }
                            blacklineWidth = getBlacklineWidth(scanner);
                        } while (blacklineWidth < required);
                    }

                    boolean isBanningBurned = getIsBanningBurned(scanner);

                    double acres = getAcres(scanner);
                    List<Supply> supplies = getUserSupplies(scanner);

                    boolean isColdFrontExpected = getIsColdFrontExpected(scanner);

                    double latitude = connector.getLatitude();
                    double longitude = connector.getLongitude();

                    Date firstTimestamp = connector.getTimestamps().get(0);
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTime(firstTimestamp);
                    calendar.set(Calendar.HOUR, 12);
                    calendar.set(Calendar.MINUTE, 0);
                    calendar.set(Calendar.SECOND, 0);
                    calendar.add(Calendar.DATE, 1);

                    Date burnDate = calendar.getTime();
                    Weather weather = getWeather(burnDate, isColdFrontExpected, connector);
                    Date todaysDate = Calendar.getInstance().getTime();
                    BurnPlan burnPlan = new BurnPlan(latitude, longitude, burnDate, landFuelType, burnType, todaysDate, blacklineWidth, isBanningBurned, supplies, acres);
                    BurnDetermination determination = BurnPlanEvaluationAlgorithm.evaluate(burnPlan, weather);

                    outputResults(userBurnPlanEvaluationInput, todaysDate, burnDate, burnPlan, acres, landFuelType, burnType, supplies, weather, determination);

                } catch (IOException ioException) {
                    System.out.println("Unable to retrieve data. Did you enter a valid JSON file? (i.e. \"______.json\")");
                    System.out.print("Please enter \"New\" or a valid JSON filename: ");
                    userBurnPlanEvaluationInput = scanner.nextLine();
                }
            }
        }
        scanner.close();
    }
}