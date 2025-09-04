
package com.mycompany.seriesapp;

import java.util.ArrayList;
import java.util.Scanner;

public class Series {

    private ArrayList<SeriesModel> seriesList = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    // ==== Parameter-based methods (for Unit Testing) ====
    public void addSeries(SeriesModel series) {
        seriesList.add(series);
    }

    public SeriesModel searchSeries(String id) {
        for (SeriesModel s : seriesList) {
            if (s.seriesId.equalsIgnoreCase(id)) return s;
        }
        return null;
    }

    public boolean updateSeries(String id, String newName, int newAge, int newEpisodes) {
        SeriesModel s = searchSeries(id);
        if (s != null) {
            s.seriesName = newName;
            s.seriesAge = newAge;
            s.seriesNumberOfEpisodes = newEpisodes;
            return true;
        }
        return false;
    }

    public boolean deleteSeries(String id) {
        SeriesModel s = searchSeries(id);
        if (s != null) {
            seriesList.remove(s);
            return true;
        }
        return false;
    }

    public boolean isAgeRestrictionValid(int age) {
        return age >= 2 && age <= 18;
    }

    public ArrayList<SeriesModel> getAllSeries() {
        return seriesList;
    }

    // ==== Console-based methods ====
    public void captureSeries() {
        System.out.println("Enter Series ID:");
        String id = scanner.nextLine();
        System.out.println("Enter Series Name:");
        String name = scanner.nextLine();

        int age;
        while (true) {
            try {
                System.out.println("Enter Age Restriction (2-18):");
                age = Integer.parseInt(scanner.nextLine());
                if (age >= 2 && age <= 18) break;
                else System.out.println("Invalid! Age must be between 2 and 18.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
            }
        }

        System.out.println("Enter Number of Episodes:");
        int episodes = Integer.parseInt(scanner.nextLine());

        seriesList.add(new SeriesModel(id, name, age, episodes));
        System.out.println("✅ Series successfully saved!");
    }

    public void updateSeriesConsole() {
        System.out.println("Enter Series ID to update:");
        String id = scanner.nextLine();
        SeriesModel s = searchSeries(id);

        if (s != null) {
            System.out.println("Enter new Name:");
            s.seriesName = scanner.nextLine();

            System.out.println("Enter new Age Restriction (2-18):");
            s.seriesAge = Integer.parseInt(scanner.nextLine());

            System.out.println("Enter new Number of Episodes:");
            s.seriesNumberOfEpisodes = Integer.parseInt(scanner.nextLine());

            System.out.println("✅ Series updated successfully!");
        } else {
            System.out.println("❌ No series found with that ID.");
        }
    }

    public void deleteSeriesConsole() {
        System.out.println("Enter Series ID to delete:");
        String id = scanner.nextLine();
        SeriesModel s = searchSeries(id);

        if (s != null) {
            System.out.println("Are you sure you want to delete this series? (Y/N)");
            String confirm = scanner.nextLine();
            if (confirm.equalsIgnoreCase("Y")) {
                seriesList.remove(s);
                System.out.println("✅ Series deleted successfully!");
            }
        } else {
            System.out.println("❌ No series found with that ID.");
        }
    }

    public void seriesReport() {
        System.out.println("=== Series Report ===");
        for (SeriesModel s : seriesList) {
            System.out.println("ID: " + s.seriesId +
                               " | Name: " + s.seriesName +
                               " | Age: " + s.seriesAge +
                               " | Episodes: " + s.seriesNumberOfEpisodes);
        }
    }

    public void exitSeriesApplication() {
        System.out.println("Exiting application. Goodbye!");
        System.exit(0);
    }
}
