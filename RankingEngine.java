import java.util.Scanner;
public class RankingEngine{
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.print("Student no."+"-");
    int n = sc.nextInt();
    
    String[] names = new String[n];
    int[] r1 = new int[n];
    int[] r2 = new int[n];
    int[] r3 = new int[n];
    int[] total = new int[n];
    for(int i = 0; i < n; i++){
     System.out.println("\nStudent" +" "+ (i+1) +" "+ "details");
     System.out.println("Name: ");
      names[i] = sc.next();
     System.out.println("Round 1 marks: ");
      r1[i] = sc.nextInt();

       System.out.println("Round 2 marks: ");
      r2[i] = sc.nextInt();

       System.out.println("Round 3 marks: ");
      r3[i] = sc.nextInt();

      total[i] = r1[i] + r2[i] + r3[i];
    }
    for(int i = 0; i < n-1; i++){
      for(int j = 0; j < n-1; j++){
        if(total[i] < total[j+1]){
          int t = total[j];
          total[j] = total[j +1];
          total[j +1] = t;

          String tempName = names[j];
          names[j] = names[j+1];
          names[j+1] = tempName;
        }
      }
    }
     System.out.println("\n---Final Rank---");
     for(int i =0; i<n; i++){
        System.out.println("Rank" + (i+ 1) +":"+names[i] + "-" +total[i]);
  
     }
      sc.close();
      
      }
}
