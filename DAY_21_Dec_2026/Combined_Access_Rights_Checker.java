package DAY_21_Dec_2026;

import java.util.Scanner;

public class Combined_Access_Rights_Checker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Permission Code: ");
        int code = sc.nextInt();
        int temp = code;

        String canDelete = "No";
        String canEdit = "No";
        String canView = "No";

        if (temp >= 4) {
            canDelete = "Yes";
            temp = temp - 4;
        }
        if (temp >= 2) {
            canEdit = "Yes";
            temp = temp - 2;
        }
        if (temp >= 1) {
            canView = "Yes";
        }

        System.out.println("Code " + code + " -> View: " + canView + " | Edit: " + canEdit + " | Delete: " + canDelete);

    }
}
