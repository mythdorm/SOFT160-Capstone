package edu.unl.cse.soft160.group03.burnplan.evaluator;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class BurnPlan {
    private double latitude;
    private double longitude;
    private Date burnDate;
    private LandType landType;
    private LocalDate burnLocalDate;
    private BurnType burnType;
    private List<Date> burnWindow;
    private Date todayDate;
    private Double widthOfBlackline;
    private boolean redFlagWarningPresent;
    private List<Supply> supplies;
    private double burnArea;

    public double getBurnArea() {
        return burnArea;
    }

    public void setBurnArea(double burnArea) {
        this.burnArea = burnArea;
    }

    public List<Supply> getSupplies() {
        return supplies;
    }

    public void addSupplies(List<Supply> supplies) {
        this.supplies.addAll(supplies);
    }

    public void setSupplies(List<Supply> supplies) {
        this.supplies = supplies;
    }

    public boolean getRedFlagWarningPresent() {
        return redFlagWarningPresent;
    }

    public void setRedFlagWarningPresent(boolean redFlagWarning) {
        this.redFlagWarningPresent = redFlagWarning;
    }

    public void setWidthOfBlackline(Double widthOfBlackline) {
        this.widthOfBlackline = widthOfBlackline;
    }

    public Double getWidthOfBlackline() {
        return widthOfBlackline;
    }

    public LandType getLandType() {
        return landType;
    }

    public void setLandType(LandType landType) {
        this.landType = landType;
    }

    public void setLandType(Scanner scanner) {
        System.out.print("Enter the land type of the burn area: ");
        String input = scanner.nextLine();
        LandType result = null;
        if (input.equalsIgnoreCase("Heavy")) {
            result = LandType.HEAVY;
        } else if (input.equalsIgnoreCase("Light")) {
            result = LandType.LIGHT;
        } else {
            System.out.println("\"" + input + "\"" + " is not a valid land type.");
            setLandType(scanner);
        }
        this.landType = result;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public Date getBurnDate() {
        return burnDate;
    }


    public void setBurnDate(Date burnDate) {
        this.burnDate = burnDate;
    }

    public Date setBurnDate(Scanner scanner) {

        Date burnDate = new Date();
        Date today = new Date();
        Date requiredAfterDate = new Date();
        requiredAfterDate.setDate(today.getDate() + 1);
        Date maxBurnDate = new Date();
        maxBurnDate.setDate(today.getDate() + 5);
        System.out.print("Enter the burn date (yyyy-mm-dd): ");
        String input = scanner.nextLine();
        String[] burnDateArray = input.split("-");
        int year = Integer.parseInt(burnDateArray[0]);
        int month = Integer.parseInt(burnDateArray[1]);
        int day = Integer.parseInt(burnDateArray[2]);
        if (month > 12) {
            System.out.println(month + " is not a valid month of the year.");
            setBurnDate(scanner);
        } else if (month == 2 && day > 29) {
            System.out.println(day + " is not a valid day in February.");
            setBurnDate(scanner);
        } else if (day > 31 || day < 1) {
            System.out.println(day + " is not a valid day in any month.");
            setBurnDate(scanner);
        } else {
            burnDate.setYear(year - 1900);
            burnDate.setMonth(month - 1);
            burnDate.setDate(day);
        }

        if (burnDate.before(today)) {
            System.out.println("Burn date must be after today's current date. " + burnDate + " is before today's date.");
            burnDate = setBurnDate(scanner);
        } else if (burnDate.after(maxBurnDate)) {
            System.out.println("Burn date must be within 5 days of today. " + burnDate + " is outside of that range.");
            burnDate = setBurnDate(scanner);
        } else if (burnDate.before(requiredAfterDate)) {
            System.out.println("Burn date must be at least 2 days after today. " + burnDate + " is not.");
            burnDate = setBurnDate(scanner);
        }
        this.burnDate = burnDate;
        return burnDate;
    }

    public void setBurnType(Scanner scanner) {
        System.out.println("Enter the type of fire to be used: ");
        String input = scanner.nextLine();
        if (input.equalsIgnoreCase("Blackline")) {
            this.burnType = BurnType.BLACKLINE;
        } else if (input.equalsIgnoreCase("Backfire")) {
            this.burnType = BurnType.BACKFIRE;
        } else if (input.equalsIgnoreCase("Headfire")) {
            this.burnType = BurnType.HEADFIRE;
        } else {
            System.out.println(input + " is not a valid fire type. Please enter a valid fire type (BLACKLINE, BACKFIRE, HEADFIRE).");
            setBurnType(scanner);
        }
    }

    public BurnType getBurnType() {
        return this.burnType;
    }

    public List<Date> getBurnWindow() {
        return burnWindow;
    }

    public void setBurnTime() {
        if (burnType == BurnType.HEADFIRE) {

        } else if (burnType == BurnType.BLACKLINE) {
            for (int i = 0; i < 3; i++) {
                Date date = burnDate;
                date.setHours(10 + (3 * i));
                burnWindow.add(date);
            }
        }
    }

    public void setHour(int hour) {
        burnDate.setHours(hour);
    }

    public BurnPlan(double latitude, double longitude) {
        // This constructor should be used when attempting to create a Burn Plan that the user inputs
        Scanner scanner = new Scanner(System.in);
        setLatitude(latitude);
        setLongitude(longitude);
        setLandType(scanner);
        setBurnType(scanner);
        setBurnDate(scanner);
//        setBurnTime();
    }

    public BurnPlan(double latitude, double longitude, Date burnDate, LandType landType,
                    BurnType burnType, Date todayDate, Double widthOfBlackline, boolean redFlagWarningPresent, List<Supply> supplies, double burnArea) {
        this.latitude = latitude;
        this.longitude = longitude;
        this.burnDate = burnDate;
        this.landType = landType;
        this.burnType = burnType;
        this.todayDate = todayDate;
        this.widthOfBlackline = widthOfBlackline;
        this.redFlagWarningPresent = redFlagWarningPresent;
        this.supplies = supplies;
        this.burnArea = burnArea;
    }
}
