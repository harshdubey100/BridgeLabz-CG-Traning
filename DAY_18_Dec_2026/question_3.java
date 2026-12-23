package DAY_18_Dec_2026;

import java.util.*;

public class question_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.next();
        String[] parts = input.split("-");
        int day = Integer.parseInt(parts[0]);
        int month = Integer.parseInt(parts[1]);
        int year = Integer.parseInt(parts[2]);

        HashSet<Integer> maxdays30 = new HashSet<>();
        maxdays30.add(4);
        maxdays30.add(6);
        maxdays30.add(9);
        maxdays30.add(11);
        HashSet<Integer> maxdays31 = new HashSet<>();
        maxdays31.add(1);
        maxdays31.add(3);
        maxdays31.add(5);
        maxdays31.add(7);
        maxdays31.add(8);
        maxdays31.add(10);
        maxdays31.add(12);

        int maxdays = 0;
        if (maxdays31.contains(month)) {
            maxdays = 31;
        } else if (maxdays30.contains(month)) {
            maxdays = 30;
        } else if (month == 2) {
            if( (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0) ) {
                maxdays = 29;
            } else{
                maxdays = 28;
            }
        }

        day++;
        if (day > maxdays) {
            day = 1;
            month++;
            if (month > 12) {
                month = 1;
                year++;
            }
        }

        System.out.println("Next Date: " + day + '-' + month + '-' + year);
    }
}
