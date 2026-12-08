import java.io.*;
import java.util.*;

public class A73 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        List<List<long[]>> adj = new ArrayList<>();
        for (int i = 0; i <= N; i++) adj.add(new ArrayList<>());

        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            int w = Integer.parseInt(st.nextToken());
            adj.get(u).add(new long[]{v, w});
            adj.get(v).add(new long[]{u, w});
        }

        long[] dist = new long[N + 1];
        Arrays.fill(dist, Long.MAX_VALUE);
        boolean[] visited = new boolean[N + 1];
        dist[1] = 0;

        PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));
        pq.add(new long[]{0, 1});

        while (!pq.isEmpty()) {
            long[] cur = pq.poll();
            int node = (int) cur[1];
            if (visited[node]) continue;
            visited[node] = true;

            for (long[] edge : adj.get(node)) {
                int next = (int) edge[0];
                long weight = edge[1];
                long newDanger = Math.max(dist[node], weight);
                if (newDanger < dist[next]) {
                    dist[next] = newDanger;
                    pq.add(new long[]{newDanger, next});
                }
            }
        }

        PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= N; i++) {
            if (dist[i] == Long.MAX_VALUE) sb.append(-1);
            else sb.append(dist[i]);
            if (i != N) sb.append(" ");
        }
        out.println(sb.toString());
        out.flush();
    }
}