package DAY_21_Dec_2026;

import java.util.Scanner;

public class Smart_Thermostat_Seasonal_Energy_Mode_Selector {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter season ('S' for Summer, 'W' for Winter): ");
        char season = Character.toUpperCase(sc.next().charAt(0));

        System.out.print("Enter current room temperature in Celsius: ");
        int roomTemp = sc.nextInt();

        String seasonName;
        String mode;

        if (season == 'S') {
            seasonName = "Summer";
            if (roomTemp > 28) {
                mode = "High Cool";
            } else if (roomTemp >= 23) {
                mode = "Eco Cool";
            } else {
                mode = "Fan Only";
            }
        } else if (season == 'W') {
            seasonName = "Winter";
            if (roomTemp < 16) {
                mode = "High Heat";
            } else if (roomTemp <= 22) {
                mode = "Eco Heat";
            } else {
                mode = "Fan Only";
            }
        } else {
            System.out.println("Invalid season code. Please enter 'S' or 'W'.");
            sc.close();
            return;
        }

        System.out.println("Season: " + seasonName + " | Temp: " + roomTemp + " C -> Mode: " + mode);
        sc.close();
    }
}
