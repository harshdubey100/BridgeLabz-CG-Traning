package DAY_18_Dec_2026;

import java.util.Scanner;

public class question_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        System.out.print("Time: ");
        String input = sc.nextLine().trim();
        int hour;
        int minute;

        String[] parts = input.split(":");
        hour = Integer.parseInt(parts[0].trim());
        minute = Integer.parseInt(parts[1].trim());


        double smallangle = smallAngle(hour, minute);

        System.out.println("Smaller Hand Angle at input -> " + smallangle + "degrees.");
    }

    public static double smallAngle(int hour, int minute) {
        double hourAngle = (hour % 12) * 30.0 + minute * 0.5;

        double minuteAngle = minute * 6.0;

        double diff = Math.abs(hourAngle - minuteAngle);

        return Math.min(diff, 360.0 - diff);
    }
}
