import java.io.*;
import java.util.*;

public class A77 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine().trim());

        StringBuilder sb = new StringBuilder();

        while (T-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int M = Integer.parseInt(st.nextToken());

            int[] u = new int[M];
            int[] v = new int[M];
            long[] w = new long[M];

            for (int i = 0; i < M; i++) {
                st = new StringTokenizer(br.readLine());
                u[i] = Integer.parseInt(st.nextToken());
                v[i] = Integer.parseInt(st.nextToken());
                w[i] = Long.parseLong(st.nextToken());
            }

            long[] dist = new long[N + 1];
            Arrays.fill(dist, Long.MAX_VALUE / 2);
            dist[1] = 0;

            for (int iter = 0; iter < N - 1; iter++) {
                boolean updated = false;
                for (int i = 0; i < M; i++) {
                    if (dist[u[i]] + w[i] < dist[v[i]]) {
                        dist[v[i]] = dist[u[i]] + w[i];
                        updated = true;
                    }
                }
                if (!updated) break;
            }

            sb.append(dist[N]).append("\n");
        }

        PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));
        out.print(sb);
        out.flush();
    }
}