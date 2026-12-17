import java.io.IOException;
import java.util.Scanner;

public class SquareRootOf10_2161 {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;

        int n = sc.nextInt();
        double ans = 0.0;

        for (int i = 0; i < n; i++) {
            ans += 6.0;
            ans = 1.0 / ans;
        }

        ans += 3.0;
        System.out.printf("%.10f%n", ans);
        sc.close();
    }
}
