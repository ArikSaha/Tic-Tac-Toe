import java.io.*;
import java.util.*;

public class A84 {
    static int[] parent, rnk;

    static int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }

    static boolean union(int a, int b) {
        int ra = find(a), rb = find(b);
        if (ra == rb) return false;
        if (rnk[ra] < rnk[rb]) { int t = ra; ra = rb; rb = t; }
        parent[rb] = ra;
        if (rnk[ra] == rnk[rb]) rnk[ra]++;
        return true;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine().trim());
        StringBuilder sb = new StringBuilder();

        while (t-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());
            int s = Integer.parseInt(st.nextToken());
            int d = Integer.parseInt(st.nextToken());

            int[] eu = new int[m];
            int[] ev = new int[m];
            int[] ew = new int[m];
            Integer[] idx = new Integer[m];

            st = new StringTokenizer(br.readLine());
            for (int i = 0; i < m; i++) eu[i] = Integer.parseInt(st.nextToken());

            st = new StringTokenizer(br.readLine());
            for (int i = 0; i < m; i++) ev[i] = Integer.parseInt(st.nextToken());

            st = new StringTokenizer(br.readLine());
            for (int i = 0; i < m; i++) {
                ew[i] = Integer.parseInt(st.nextToken());
                idx[i] = i;
            }

            Arrays.sort(idx, (a, b) -> ew[b] - ew[a]);

            parent = new int[n + 1];
            rnk = new int[n + 1];
            for (int i = 1; i <= n; i++) parent[i] = i;

            int answer = 0;

            for (int i = 0; i < m; i++) {
                int e = idx[i];
                if (union(eu[e], ev[e]) && find(s) == find(d)) {
                    answer = ew[e];
                    break;
                }
            }

            sb.append(answer).append('\n');
        }

        System.out.print(sb);
    }
}