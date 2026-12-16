import java.io.IOException;
import java.util.Scanner;

public class TheMovie_1963 {
 
    public static void main(String[] args) throws IOException {
 
        Scanner sc = new Scanner(System.in);
        
        double a = 0, b = 0, percent = 0;
        
        a = sc.nextDouble();
        b = sc.nextDouble();
        
        percent = ((b - a) / a) * 100;
        
        System.out.println(String.format("%.2f", percent) + "%");
 
    }
}
