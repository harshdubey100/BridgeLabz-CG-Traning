package DAY_22_Dec_2026;

import java.util.Scanner;

public class Parcel_Delivery_Priority_Lane_Score_Assigner {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Fragile: ");
        boolean fragile = sc.next().equalsIgnoreCase("Yes");

        System.out.print("Perishable: ");
        boolean perishable = sc.next().equalsIgnoreCase("Yes");

        System.out.print("Express: ");
        boolean express = sc.next().equalsIgnoreCase("Yes");

        System.out.print("Distance: ");
        int distance = sc.nextInt();

        int score = 0;

        if (fragile)
            score += 40;

        if (perishable)
            score += 50;

        if (express)
            score += 30;

        if (distance > 200)
            score += 20;

        String tier;

        if (score >= 80)
            tier = "Tier-1 Urgent";
        else if (score >= 40)
            tier = "Tier-2 Fast";
        else
            tier = "Tier-3 Standard";

        System.out.println("Priority Score: " + score + " | Tier: " + tier);
    }
}