package DAY_22_Dec_2026;

import java.util.Scanner;

public class Train_Arrival_24_Hour_Time_Addition_With_Day_Wrap {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter departure hour: ");
        int hour = sc.nextInt();

        System.out.print("Enter departure minute: ");
        int minute = sc.nextInt();

        System.out.print("Enter travel duration: ");
        int duration = sc.nextInt();

        int totalMinutes = hour * 60 + minute + duration;

        int days = totalMinutes / 1440;

        int remainingMinutes = totalMinutes % 1440;

        int arrivalHour = remainingMinutes / 60;
        int arrivalMinute = remainingMinutes % 60;

        System.out.println("Arrival Time: " + (arrivalHour / 10) + (arrivalHour % 10) + ":" + (arrivalMinute / 10) + (arrivalMinute % 10) + " (+" + days + " day)");
    }
}
