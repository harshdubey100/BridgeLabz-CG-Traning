package DAY_19_Dec_2026;

import java.util.*;

public class Three_Factor_Loan_Approval_Risk_Tier_Screener {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("score: ");
        int score = sc.nextInt();
        System.out.println("annual income: ");
        int annualincome = sc.nextInt();
        System.out.println("debt ratio: ");
        double debt = sc.nextDouble();

        System.out.print("Loan Decision: ");
        if(score<600){
            System.out.println("Rejected");
        } else if( (score>=600 && score<=749) && debt<=35 && annualincome>=400000){
            System.out.println("Approved (Standard 11.5%)");
        } else if (score>=749 && debt<=40) {
            System.out.println("Approved (Prime 9.0%)");
        } else{
            System.out.println("Manual review required.");
        }
    }
}
