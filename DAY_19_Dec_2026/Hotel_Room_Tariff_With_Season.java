package DAY_19_Dec_2026;

import java.util.*;

public class Hotel_Room_Tariff_With_Season {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter room type S/D/U: ");
        Character room = sc.next().charAt(0);

        System.out.print("Enter stay nights: ");
        int nights = sc.nextInt();

        System.out.print("Is peak season YES/NO: ");
        String peak = sc.next();

        System.out.print("Is Weekend YES/NO: ");
        String weekend = sc.next();

        System.out.print("want to add breakfast YES/NO: ");
        String addBreakfast = sc.next();

        double baserate = 0.0;

        if(room.equals('S')){
            baserate = 2500;
        } else if(room.equals('D')){
            baserate = 5000;
        } else if(room.equals('U')){
            baserate = 7000;
        }

        if(weekend.equalsIgnoreCase("YES")){
            baserate = baserate+500;
        }
        if(addBreakfast.equalsIgnoreCase("YES")){
            baserate = baserate+350;
        }
        System.out.println(baserate);

        double nightlyrate = baserate;

        baserate = baserate*nights;

        if(peak.equals("YES")){
            baserate = baserate + baserate*0.25;
        }

        System.out.println("Nightly Rate : " + nightlyrate + " and " + nights + "-Night Total: " + baserate);
    }
}