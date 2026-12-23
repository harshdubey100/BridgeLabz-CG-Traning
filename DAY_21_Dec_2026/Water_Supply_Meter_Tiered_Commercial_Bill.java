package DAY_21_Dec_2026;

import java.util.Scanner;

public class Water_Supply_Meter_Tiered_Commercial_Bill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter water usage in kL: ");
        double usage = sc.nextDouble();

        double usageCharge;

        if (usage <= 20) {
            usageCharge = usage * 15;
        } else if (usage <= 50) {
            usageCharge = (20 * 15) + ((usage - 20) * 28);
        } else {
            usageCharge = (20 * 15) + (30 * 28) + ((usage - 50) * 42);
        }


        double rebate = 0.0;
        double levy = 0.0;

        if (usage < 15) {
            rebate = 100.0;
        } else if (usage > 60) {
            levy = usageCharge * 0.12;
        }

        double totalBill = usageCharge - rebate + levy;
        if (totalBill < 0) {
            totalBill = 0.0;
        }

        double roundedUsage = Math.round(usageCharge * 100.0) / 100.0;
        double roundedLevy = Math.round(levy * 100.0) / 100.0;
        double roundedTotal = Math.round(totalBill * 100.0) / 100.0;

        if (usage > 60) {
            System.out.println("Usage Charge: Rs " + roundedUsage + " | Levy (12%): Rs " + roundedLevy + " | Total: Rs " + roundedTotal);
        } else if (usage < 15) {
            System.out.println("Usage Charge: Rs " + roundedUsage + " | Rebate: Rs " + rebate + " | Total: Rs " + roundedTotal);
        } else {
            System.out.println("Usage Charge: Rs " + roundedUsage + " | Total: Rs " + roundedTotal);
        }

    }
}
