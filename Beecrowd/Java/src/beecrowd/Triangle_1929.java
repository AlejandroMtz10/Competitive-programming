import java.io.IOException;
import java.util.Arrays;
import java.util.Scanner;

public class Triangle_1929 {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        
        int[] sides = new int[4];
        for (int i = 0; i < 4; i++) {
            sides[i] = sc.nextInt();
        }
        
        Arrays.sort(sides);
        
        if (sides[0] + sides[1] > sides[2] || sides[1] + sides[2] > sides[3]) {
            System.out.println("S");
        } else {
            System.out.println("N");
        }
        
        sc.close();
    }
}
