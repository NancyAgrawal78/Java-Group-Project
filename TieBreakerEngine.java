import java.util.Scanner;

public class TieBreakerEngine {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        String[] names = new String[n];
        int[] r3 = new int[n];      // Tie-Break Rule 1 ke liye
        int[] total = new int[n];   // Total score ke liye
        int[] time = new int[n];    // Tie-Break Rule 2 ke liye

        // 1. Input lena
        for (int i = 0; i < n; i++) {
            System.out.println("\nStudent " + (i + 1) + " details:");
            System.out.print("Name: ");
            names[i] = sc.next();

            System.out.print("Round 1 marks: ");
            int r1 = sc.nextInt();

            System.out.print("Round 2 marks: ");
            int r2 = sc.nextInt();

            System.out.print("Round 3 marks: ");
            r3[i] = sc.nextInt();

            System.out.print("Time taken (in seconds): ");
            time[i] = sc.nextInt();

            total[i] = r1 + r2 + r3[i];
        }

        // 2. Sorting + Tie-Breaker Logic (Member 4 ka main kaam)
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {

                // Condition 1: Jiska total score zyada ho, wo upar aayega
                if (total[j] < total[j + 1]) {
                    swap(names, total, r3, time, j);
                } 
                // Condition 2 (Tie-Breaker): Agar total score barabar hai
                else if (total[j] == total[j + 1]) {
                    
                    // Rule 1: Jiske Round 3 mein zyada marks hain, wo upar aayega
                    if (r3[j] < r3[j + 1]) {
                        swap(names, total, r3, time, j);
                    } 
                    // Rule 2: Agar Round 3 bhi barabar hai, to jiska time kam hai wo upar aayega
                    else if (r3[j] == r3[j + 1] && time[j] > time[j + 1]) {
                        swap(names, total, r3, time, j);
                    }
                }
            }
        }

        // 3. Final Result Print karna
        System.out.println("\n--- FINAL RANKING ---");
        for (int i = 0; i < n; i++) {
            System.out.println("Rank " + (i + 1) + ": " + names[i] + 
                               " | Total: " + total[i] + 
                               " | Round 3: " + r3[i] + 
                               " | Time: " + time[i] + "s");
        }

        sc.close();
    }

    // Swapping ke liye chhota sa alag method (taaki loop ganda na dikhe)
    static void swap(String[] names, int[] total, int[] r3, int[] time, int j) {
        String tempName = names[j];
        names[j] = names[j + 1];
        names[j + 1] = tempName;

        int tempTotal = total[j];
        total[j] = total[j + 1];
        total[j + 1] = tempTotal;

        int tempR3 = r3[j];
        r3[j] = r3[j + 1];
        r3[j + 1] = tempR3;

        int tempTime = time[j];
        time[j] = time[j + 1];
        time[j + 1] = tempTime;
    }
}
