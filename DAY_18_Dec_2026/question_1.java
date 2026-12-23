package DAY_18_Dec_2026;

import java.util.*;

public class question_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double n = sc.nextInt();
        double base_tax = 0;
        if(n>1200000){
            base_tax += (n-1200000) * (0.15);
            base_tax += (1200000-700000) * (0.10);
            base_tax += (700000-300000) * (0.05);
        } else if(n>700000){
            base_tax += (n-700000) * (0.10);
            base_tax += (700000-300000) * (0.05);
        } else if(n>300000){
            base_tax += (n-300000) * (0.05);
        }

        double cess = base_tax * 0.04;
        double total_tax = base_tax + cess;
        double net_annual_take_home = n-total_tax;
        System.out.println("base_tax: " + base_tax);
        System.out.println("cess: "+ cess);
        System.out.println("total_tax: " + total_tax);
        System.out.println("net_annual_take_home: " + net_annual_take_home);
    }
}
