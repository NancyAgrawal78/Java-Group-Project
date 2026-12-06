import com.sun.net.httpserver.HttpServer;
import java.io.OutputStream;
import java.net.InetSocketAddress;

public class QuizBackend {
    public static void main(String[] args) throws Exception {
        // Website (index.html) se connect karne ke liye chhota server
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        server.createContext("/rank", exchange -> {
            exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
            exchange.getResponseHeaders().add("Access-Control-Allow-Methods", "POST, OPTIONS");
            exchange.getResponseHeaders().add("Access-Control-Allow-Headers", "Content-Type");

            if (exchange.getRequestMethod().equalsIgnoreCase("OPTIONS")) {
                exchange.sendResponseHeaders(204, -1);
                return;
            }

            // Website se aaya hua data padhna
            String data = new String(exchange.getRequestBody().readAllBytes());
            String[] students = data.split("\\|");
            int n = students.length;

            // =================================================================
            // YAHAN SE AAP CHARO MEMBERS KA ASLI GITHUB CODE SHURU HOTA HAI
            // =================================================================

            // Member 1 & 3: Simple Arrays
            int[] ids = new int[n];
            String[] names = new String[n];
            int[] r1 = new int[n];
            int[] r2 = new int[n];
            int[] r3 = new int[n];
            int[] total = new int[n];
            int[] time = new int[n]; // Member 4: Time array

            // Data bharna aur Member 2 ka Validation check karna
            for (int i = 0; i < n; i++) {
                String[] details = students[i].split(",");
                ids[i] = Integer.parseInt(details[0]);
                names[i] = details[1];
                r1[i] = Integer.parseInt(details[2]);
                r2[i] = Integer.parseInt(details[3]);
                r3[i] = Integer.parseInt(details[4]);
                time[i] = Integer.parseInt(details[5]);

                // Member 2: Score (0-50) aur Time (>0) Validation
                if (r1[i] < 0 || r1[i] > 50 || r2[i] < 0 || r2[i] > 50 || r3[i] < 0 || r3[i] > 50 || time[i] <= 0) {
                    String warning = "Warning: Score 0-50 ke beech aur Time > 0 hona chahiye!";
                    exchange.sendResponseHeaders(400, warning.length());
                    OutputStream os = exchange.getResponseBody();
                    os.write(warning.getBytes());
                    os.close();
                    return;
                }

                // Member 3: Total Score calculate karna
                total[i] = r1[i] + r2[i] + r3[i];
            }

            // Member 3 & Member 4: Bubble Sort + Tie-Breaker Logic
            for (int i = 0; i < n - 1; i++) {
                for (int j = 0; j < n - 1 - i; j++) {

                    // Member 3: Jiska total score zyada ho, wo upar aayega
                    if (total[j] < total[j + 1]) {
                        swap(ids, names, r3, total, time, j);
                    } 
                    // Member 4 (Aapka Tie-Breaker): Jab total score barabar ho
                    else if (total[j] == total[j + 1]) {
                        
                        // Rule 1: Jiske Round 3 mein zyada marks hain, wo upar aayega
                        if (r3[j] < r3[j + 1]) {
                            swap(ids, names, r3, total, time, j);
                        } 
                        // Rule 2: Agar Round 3 bhi barabar hai, to jiska time kam hai wo upar aayega
                        else if (r3[j] == r3[j + 1] && time[j] > time[j + 1]) {
                            swap(ids, names, r3, total, time, j);
                        }
                    }
                }
            }

            // =================================================================
            // YAHAN AAPKA CODE KHATAM HOTA HAI - AB RESULT WEBSITE KO BHEJNA HAI
            // =================================================================

            String result = "";
            for (int i = 0; i < n; i++) {
                result = result + (i + 1) + "," + ids[i] + "," + names[i] + "," + r3[i] + "," + total[i] + "," + time[i];
                if (i < n - 1) {
                    result = result + "|";
                }
            }

            exchange.sendResponseHeaders(200, result.length());
            OutputStream os = exchange.getResponseBody();
            os.write(result.getBytes());
            os.close();
        });

        server.start();
        System.out.println("Backend Server is running! Now open index.html in your browser.");
    }

    // Member 3 & 4: Swapping ke liye simple method
    static void swap(int[] ids, String[] names, int[] r3, int[] total, int[] time, int j) {
        int tempId = ids[j];
        ids[j] = ids[j + 1];
        ids[j + 1] = tempId;

        String tempName = names[j];
        names[j] = names[j + 1];
        names[j + 1] = tempName;

        int tempR3 = r3[j];
        r3[j] = r3[j + 1];
        r3[j + 1] = tempR3;

        int tempTotal = total[j];
        total[j] = total[j + 1];
        total[j + 1] = tempTotal;

        int tempTime = time[j];
        time[j] = time[j + 1];
        time[j + 1] = tempTime;
    }
}