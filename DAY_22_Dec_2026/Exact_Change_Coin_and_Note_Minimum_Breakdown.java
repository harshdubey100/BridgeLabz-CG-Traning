package DAY_22_Dec_2026;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Exact_Change_Coin_and_Note_Minimum_Breakdown {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of coins you want to change: ");
        int paid = sc.nextInt();
        System.out.print("Enter the ticketFare: ");
        int ticketFare = sc.nextInt();

        int change = paid - ticketFare;
        System.out.println("Change Owed: Rs " + change);

        int[] notes = {500, 200, 100, 50, 20, 10, 5, 2, 1};
        List<String> list = new ArrayList<>();

        for (int a : notes) {
            int count = change / a;
            if (count > 0) {
                list.add(a + "x" + count);
                change %= a;
            }
        }

        for(String i : list){
            System.out.print(i + " | ");
        }
    }
}
