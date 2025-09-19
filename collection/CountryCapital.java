package collection;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

public class CountryCapital {
    public static void main(String[] args) {
        //Map<String, String> countryCapitalMap = new HashMap<>();
        Map<String, String> countryCapitalMap = new LinkedHashMap<>();
        countryCapitalMap.put("Nepal", "Kathmandu");
        countryCapitalMap.put("Japan", "Tokyo");
        countryCapitalMap.put("India", "New Delhi");
        countryCapitalMap.put("Bangladesh", "Dhaka");
        countryCapitalMap.put("Pakistan", "Islamabad");

        countryCapitalMap.put("Bangladesh", "Duplicate"); // duplicate xa vane yesle old value lai new bata change garxa
        countryCapitalMap.put("Pakistan", "Test");

        //System.out.println(countryCapitalMap.get("Nepal"));
        //System.out.println(countryCapitalMap.keySet().contains("India"));
        System.out.println(countryCapitalMap.keySet().contains("Duplicate"));

       /*
       System.out.println(countryCapitalMap.size());
        System.out.println(countryCapitalMap.keySet());
        System.out.println(countryCapitalMap.values());
        System.out.println(countryCapitalMap.isEmpty()); */

        Iterator iterator = countryCapitalMap.entrySet().iterator();
        while(iterator.hasNext()) {
            Map.Entry entry = (Map.Entry)iterator.next();
            System.out.println(entry.getKey()+" =>"+entry.getValue());
        }

    }
}
