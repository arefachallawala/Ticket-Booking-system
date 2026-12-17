import java.util.HashMap;
import java.util.Map;

class FareCalculator {

    private static Map<String, Integer> sleeperFare = new HashMap<>();
    private static Map<String, Integer> acFare = new HashMap<>();

    static {
        addFare("Ahmedabad", "Surat", 150, 300);
        addFare("Ahmedabad", "Rajkot", 200, 400);
        addFare("Ahmedabad", "Vadodara", 100, 200);
        addFare("Surat", "Vadodara", 180, 260);
        addFare("Vadodara", "Anand", 80, 160);
        addFare("Rajkot", "Jamnagar", 200, 400);
        addFare("Rajkot", "Bhavnagar", 150, 300);
        addFare("Bhavnagar", "Anand", 350, 700);
        addFare("Jamnagar", "Bhuj", 500, 1000);
        addFare("Bhuj", "Ahmedabad", 600, 1200);
        addFare("Rajkot", "Bhuj", 550, 1100);
        addFare("Surat", "Anand", 150, 300);
         addFare("Jamnagar", "Surat", 500, 1000);
    }

    private static void addFare(String a, String b, int sl, int ac) {
        sleeperFare.put(a + "-" + b, sl);
        sleeperFare.put(b + "-" + a, sl);

        acFare.put(a + "-" + b, ac);
        acFare.put(b + "-" + a, ac);
    }

    public static int getFare(String source, String dest, String type) {
        String key = source + "-" + dest;
        if (type.equals("AC")) {
            return acFare.getOrDefault(key, 0);
        } else {
            return sleeperFare.getOrDefault(key, 0);
        }
    }
}