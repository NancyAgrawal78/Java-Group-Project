class RankingEngine{
  static int calculateTotal(Participant p){
    return p.round1 + p.round2 + p.round3;
  }
  static void sortParticipants(Participant[] list){
    for(int i = 0; i < list.length - 1; i++){
      for(int j = 0; j < list.length - 1 - i; i++){
        int total1 = calculateTotal(list[j]);
        int total2 = calculateTotal(list[j+1]);
                if (total1 < total2) {
                    Participant temp = list[j];
                    list[j] = list[j + 1];
                    list[j + 1] = temp;
                }
                else if (total1 == total2 &&
                         list[j].timeTaken > list[j + 1].timeTaken) {
                    Participant temp = list[j];
                    list[j] = list[j + 1];
                    list[j + 1] = temp;
                }
            }
        }
    }
    static void assignRanks(Participant[] list) {
        int rank = 1;
        for (int i = 0; i < list.length; i++) {
            if (i > 0) {
                int previousTotal = calculateTotal(list[i - 1]);
                int currentTotal = calculateTotal(list[i]);
                if (previousTotal != currentTotal ||
                    list[i - 1].timeTaken != list[i].timeTaken) {
                    rank = i + 1;
                }
            }
            System.out.println(
                "Rank: " + rank +
                " | ID: " + list[i].id +
                " | Name: " + list[i].name +
                " | Total Score: " + calculateTotal(list[i]) +
                " | Time: " + list[i].timeTaken + " seconds"
            );
        }
    }
    static void runRanking(Participant[] list) {
        if (list == null || list.length == 0) {
            System.out.println("No participants available.");
            return;
        }
        sortParticipants(list);
        System.out.println("\n===== FINAL LEADERBOARD =====");
        assignRanks(list);
    }
}
