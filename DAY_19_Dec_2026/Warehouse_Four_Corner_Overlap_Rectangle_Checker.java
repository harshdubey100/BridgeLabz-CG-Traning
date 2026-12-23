package DAY_19_Dec_2026;

import java.util.*;

public class Warehouse_Four_Corner_Overlap_Rectangle_Checker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter x1: ");
        int x1 = sc.nextInt();
        System.out.print("Enter y1: ");
        int y1 = sc.nextInt();

        System.out.print("Enter x2: ");
        int x2 = sc.nextInt();
        System.out.print("Enter y2: ");
        int y2 = sc.nextInt();

        System.out.print("Enter x3: ");
        int x3 = sc.nextInt();
        System.out.print("Enter y3: ");
        int y3 = sc.nextInt();

        System.out.print("Enter x4: ");
        int x4 = sc.nextInt();
        System.out.print("Enter y4: ");
        int y4 = sc.nextInt();


        int overlapwidth = Math.min(x2, x4) - Math.max(x1, x3);
        int overlapheight = Math.min(y2, y4) - Math.max(y1, y3);

        if (overlapwidth > 0 && overlapheight > 0) {
            int overlapArea = overlapwidth * overlapheight;
            System.out.println("Zones Overlap: Yes | Overlap Area: " + overlapArea + " sq.m");
        } else {
            System.out.println("Zones Overlap: No | Overlap Area: 0 sq.m");
        }
    }
}
