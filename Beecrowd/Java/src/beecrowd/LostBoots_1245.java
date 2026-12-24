import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class LostBoots_1245 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line;

        while ((line = br.readLine()) != null) {
            line = line.trim();
            if (line.isEmpty()) {
                continue;
            }

            int n = Integer.parseInt(line);
            int[] leftBoots = new int[61];
            int[] rightBoots = new int[61];

            for (int i = 0; i < n; i++) {
                StringTokenizer st = new StringTokenizer(br.readLine());
                int size = Integer.parseInt(st.nextToken());
                char foot = st.nextToken().charAt(0);

                if (foot == 'E') {
                    leftBoots[size]++;
                } else if (foot == 'D') {
                    rightBoots[size]++;
                }
            }

            int totalPairs = 0;
            for (int size = 30; size <= 60; size++) {
                totalPairs += Math.min(leftBoots[size], rightBoots[size]);
            }

            System.out.println(totalPairs);
        }
    }
}
