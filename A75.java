import java.io.*;
import java.util.*;

public class A75 {
    public static void main(String[] args) throws IOException {
        DataInputStream in = new DataInputStream(new BufferedInputStream(System.in, 1 << 16));
        int N = nextInt(in);
        int M = nextInt(in);

        int[] eu = new int[M];
        int[] ev = new int[M];
        int[] ew = new int[M];

        for (int i = 0; i < M; i++) eu[i] = nextInt(in);
        for (int i = 0; i < M; i++) ev[i] = nextInt(in);
        for (int i = 0; i < M; i++) ew[i] = nextInt(in);

        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i <= N; i++) adj.add(new ArrayList<>());

        for (int i = 0; i < M; i++) {
            int parity = ew[i] % 2;
            adj.get(eu[i]).add(new int[]{ev[i], ew[i], parity});
        }

        long[][] dist = new long[N + 1][3];
        for (long[] row : dist) Arrays.fill(row, Long.MAX_VALUE);
        boolean[][] visited = new boolean[N + 1][3];

        dist[1][2] = 0;

        PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));
        pq.add(new long[]{0, 1, 2});

        while (!pq.isEmpty()) {
            long[] cur = pq.poll();
            int node = (int) cur[1];
            int state = (int) cur[2];
            if (visited[node][state]) continue;
            visited[node][state] = true;

            for (int[] edge : adj.get(node)) {
                int next = edge[0];
                int weight = edge[1];
                int parity = edge[2];

                if (state != 2 && state == parity) continue;

                long newDist = dist[node][state] + weight;
                if (newDist < dist[next][parity]) {
                    dist[next][parity] = newDist;
                    pq.add(new long[]{newDist, next, parity});
                }
            }
        }

        long ans = Math.min(dist[N][0], dist[N][1]);

        PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));
        if (ans == Long.MAX_VALUE) out.println(-1);
        else out.println(ans);
        out.flush();
    }

    private static int nextInt(DataInputStream in) throws IOException {
        int ret = 0;
        int b = in.read();
        while (b < '0' || b > '9') {
            if (b == '-') break;
            b = in.read();
        }
        boolean neg = false;
        if (b == '-') {
            neg = true;
            b = in.read();
        }
        while (b >= '0' && b <= '9') {
            ret = ret * 10 + (b - '0');
            b = in.read();
        }
        return neg ? -ret : ret;
    }
}