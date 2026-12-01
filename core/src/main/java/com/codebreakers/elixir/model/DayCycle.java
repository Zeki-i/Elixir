package com.codebreakers.elixir.model;

public class DayCycle {
    public static final int MAX_DAYS = 30;

    private int currentDay;
    private boolean tripTakenToday;

    public DayCycle() {
        currentDay = 1;
        tripTakenToday = false;
    }

    public void nextDay() {
        currentDay++;
        tripTakenToday = false;
    }

    public boolean isFinalDay() {
        return currentDay >= MAX_DAYS;
    }

    public int getRemainingDays() {
        return MAX_DAYS - currentDay + 1;
    }

    public void markTripTaken() {
        tripTakenToday = true;
    }

    public boolean isTripTakenToday() {
        return tripTakenToday;
    }

    public int getCurrentDay() {
        return currentDay;
    }

    public void restore(int day, boolean tripTaken) {
        if (day < 1) {
            day = 1;
        }
        if (day > MAX_DAYS) {
            day = MAX_DAYS;
        }
        currentDay = day;
        tripTakenToday = tripTaken;
    }
}
