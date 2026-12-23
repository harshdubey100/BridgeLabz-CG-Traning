package DAY_19_Dec_2026;

import java.util.Scanner;

public class Quadratic_Equation_Roots_Nature_and_Value_Finder {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("a: ");
        int a = sc.nextInt();
        System.out.print("b: ");
        int b = sc.nextInt();
        System.out.print("c: ");
        int c = sc.nextInt();

        double d = b*b - 4*a*c;

        System.out.print("Descriminant: "+ d);
        if(d>0){
            System.out.print(" Nature: Two Real Roots");
        } else if (d<0) {
            System.out.print(" Nature: No Real Roots(complex roots)");
        } else if(d==0){
            System.out.print(" Nature: One Repeated Root");
        }

        double root1 = (-b + d)/2*a;
        double root2 = (-b - d)/2*a;

        System.out.print(" Root 1: " + root1 + " | " + "Root 2: " + root2);

    }
}
