package DAY_21_Dec_2026;

import java.util.Scanner;

public class University_Ending_Score_and_Honors_Standing_Converter {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Subject 1 Marks: ");
        double mark1 = sc.nextDouble();

        System.out.print("Enter Subject 2 Marks: ");
        double mark2 = sc.nextDouble();

        System.out.print("Enter Subject 3 Marks: ");
        double mark3 = sc.nextDouble();

        double percentage = (mark1 + mark2 + mark3) / 3.0;
        double score = percentage / 10.0;
        String standing;

        if (mark1 < 40 || mark2 < 40 || mark3 < 40 || score < 4.0) {
            standing = "Fail";
        } else if (score >= 8.5 && mark1 >= 50 && mark2 >= 50 && mark3 >= 50) {
            standing = "First Division with Distinction";
        } else if (score >= 6.0) {
            standing = "First Division";
        } else {
            standing = "Pass";
        }

        double roundedPercentage = Math.round(percentage * 100.0) / 100.0;
        double roundedScore = Math.round(score * 100.0) / 100.0;

        System.out.println("Percentage: " + roundedPercentage + "% | Score: " + roundedScore + "/10 | Standing: " + standing);

    }
}
