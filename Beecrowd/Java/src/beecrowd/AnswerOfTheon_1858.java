import java.io.IOException;
import java.util.Scanner;

public class AnswerOfTheon_1858 {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);

        if (sc.hasNextInt()) {
            int n = sc.nextInt();
            
            int minHits = Integer.MAX_VALUE;
            int personPosition = 1;

            for (int i = 1; i <= n; i++) {
                int hits = sc.nextInt();
                
                if (hits < minHits) {
                    minHits = hits;
                    personPosition = i;
                }
            }

            System.out.println(personPosition);
        }

        sc.close();
    }
}
