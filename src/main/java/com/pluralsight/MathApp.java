package com.pluralsight;

public class MathApp {
    public static void main(String[] args) {
        double bobSalary = 500.95;
        double garySalary = 600.95;
        double highestSalary = Math.max(bobSalary, garySalary);
        System.out.println("The highest salary is " + highestSalary + ".");

        double carPrice = 855.98;
        double truckPrice = 976.95;
        double lowestPrice = Math.min(carPrice, truckPrice);
        System.out.println("The lowest price is " + lowestPrice + ".");

        double pi = 3.14;
        double radius = 7.25;
        double total = pi * Math.pow(7.25, 2);
        System.out.println("The area of a circle is " + total + ".");

        double number = 5;
        double squareRoot = Math.sqrt(number);
        System.out.println("The square root is " + squareRoot + ".");

        double x1 = 5, x2 = 10;
        double y1 = 10, y2 = 50;
        double distance = Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
        System.out.println("The distance between two points is " + distance + "inches.");

        double number1 = -3.80;
        double absoluteValue = Math.abs(number1);
        System.out.println("The absolute value is " + absoluteValue + ".");

        double randomNumber = Math.random();
        System.out.println("A random number is " + randomNumber + ".");

        //Calculate how many minutes and milliseconds there are in 24 days.
        int days = 24;
        int hoursPerDay = 24;
        int minutesPerHour = 60;
        int secondsPerMinute = 60;
        int millisecondsPerSecond = 1000;
        int hours = Math.multiplyExact(days, hoursPerDay);
        int minutes = Math.multiplyExact(hours, minutesPerHour);
        int seconds = Math.multiplyExact(minutes, secondsPerMinute);
        long milliseconds = Math.multiplyExact(seconds, millisecondsPerSecond);
        System.out.println("Minutes in " + days + " days: " + minutes);
        System.out.println("Milliseconds in " + days + " days: " + milliseconds);
    }
}

