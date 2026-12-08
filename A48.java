import java.io.*;
import java.util.*;

public class A48 {
    static int gcd(int a, int b) {
        while (b != 0) {
            int t = a % b;
            a = b;
            b = t;
        }
        return a;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int q = Integer.parseInt(st.nextToken());

        int[][] neighbors = new int[n + 1][];

        for (int i = 1; i <= n; i++) {
            int cnt = 0;
            for (int j = 1; j <= n; j++) {
                if (j != i && gcd(i, j) == 1) cnt++;
            }
            neighbors[i] = new int[cnt];
            int idx = 0;
            for (int j = 1; j <= n; j++) {
                if (j != i && gcd(i, j) == 1) {
                    neighbors[i][idx++] = j;
                }
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int qq = 0; qq < q; qq++) {
            st = new StringTokenizer(br.readLine());
            int x = Integer.parseInt(st.nextToken());
            int k = Integer.parseInt(st.nextToken());
            if (k <= neighbors[x].length) {
                sb.append(neighbors[x][k - 1]).append('\n');
            } else {
                sb.append(-1).append('\n');
            }
        }


        pw.print(sb);
        pw.flush();
    }
}