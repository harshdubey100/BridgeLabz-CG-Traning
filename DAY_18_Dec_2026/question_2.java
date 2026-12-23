package DAY_18_Dec_2026;

import java.util.*;


public class question_2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter zone: ");
        Character zone = sc.nextLine().charAt(0);
        System.out.println("Enter weight: ");
        int weight  = sc.nextInt();
        System.out.println("hazardous?: ");
        String hazardous = sc.next();
        System.out.println("priority?: ");
        String priority = sc.next();
        HashMap<Character, Integer> map = new HashMap<>();
        map.put('N', 12);
        map.put('S', 15);
        map.put('E', 18);
        map.put('W', 14);

        double zone_base_charge = weight * map.get(zone);
        double hazard_escort_fee = 500;
        double heavy_fee = 0;
        double priority_total = 0;

        System.out.println(zone_base_charge);
        double total_fee=zone_base_charge;

        if(weight>50){
            heavy_fee = zone_base_charge * 0.10;
            total_fee += heavy_fee;
        }
        System.out.println("zone_base_charge: " + zone_base_charge);
        System.out.println("heavy_fee: " + heavy_fee);
        if(hazardous.equals("YES")){
            total_fee += 500;
        }
        System.out.println("hazard_escort_fee: " + hazard_escort_fee);
        if(priority.equals("YES")){
            priority_total = total_fee * 1.25;
        }

        System.out.println("priority_total: " + priority_total);
    }
}
