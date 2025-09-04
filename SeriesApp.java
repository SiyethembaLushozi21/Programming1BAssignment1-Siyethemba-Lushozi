package com.mycompany.seriesapp;

import java.util.Scanner;

public class SeriesApp {

    //  Main Application //
    public static void main(String[] args) {
        Series seriesApp = new Series();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== TV Series Management Menu ===");
            System.out.println("1. Capture a new Series");
            System.out.println("2. Search for a Series");
            System.out.println("3. Update a Series");
            System.out.println("4. Delete a Series");
            System.out.println("5. View Series Report");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid input! Please enter a number between 1-6.");
                continue;
            }

            switch (choice) {
                case 1: seriesApp.captureSeries(); break;
                case 2:
                    System.out.println("Enter Series ID to search:");
                    String id = scanner.nextLine();
                    SeriesModel result = seriesApp.searchSeries(id);
                    if (result != null) {
                        System.out.println("✅ Found: " + result.seriesName +
                                           " (Age " + result.seriesAge +
                                           ", Episodes " + result.seriesNumberOfEpisodes + ")");
                    } else {
                        System.out.println("❌ No series found.");
                    }
                    break;
                case 3: seriesApp.updateSeriesConsole(); break;
                case 4: seriesApp.deleteSeriesConsole(); break;
                case 5: seriesApp.seriesReport(); break;
                case 6: seriesApp.exitSeriesApplication(); break;
                default: System.out.println("❌ Invalid choice!");
            }
        }
    }
}
