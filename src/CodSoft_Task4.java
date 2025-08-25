import java.util.Scanner;

//new libraries learned
import java.net.HttpURLConnection;
import java.net.URL;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class CodSoft_Task4 {
    public static double getExchangeRate(String base, String target) {
        double rate = 0.0;
        try {
            String apiKey = "5c498e70f0d9758bb2d997f9";
            String urlStr = "https://v6.exchangerate-api.com/v6/" + apiKey + "/latest/" + base;
            URL url = new URL(urlStr);
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("GET");

            BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
            StringBuilder content = new StringBuilder();
            String inputLine;

            while ((inputLine = in.readLine()) != null) {
                content.append(inputLine);
            }
            in.close();
            con.disconnect();

            String text = content.toString();
            String search = "\"" + target + "\":";
            int index = text.indexOf(search);
            if (index != -1) {
                int start = index + search.length();
                int end = text.indexOf(",", start);
                if (end == -1) end = text.indexOf("}", start);
                String rateStr = text.substring(start, end).trim();
                rate = Double.parseDouble(rateStr);
            }

        } catch (Exception e) {
            System.out.println("Error fetching exchange rate: " + e.getMessage());
        }
        return rate;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter base currency (e.g., USD, INR, EUR): ");
        String base = sc.next().toUpperCase();

        System.out.print("Enter target currency (e.g., USD, INR, EUR): ");
        String target = sc.next().toUpperCase();

        System.out.print("Enter amount to convert: ");
        double amount = sc.nextDouble();

        double rate = getExchangeRate(base, target);

        if (rate > 0) {
            double converted = amount * rate;
            System.out.printf("%.2f %s = %.2f %s\n", amount, base, converted, target);
        } else {
            System.out.println("Conversion failed. Check currency codes or API key.");
        }

    }
}
