import java.io.*;
import java.util.*;

public class A72 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int S = Integer.parseInt(st.nextToken());
        int T = Integer.parseInt(st.nextToken());

        List<List<long[]>> adj = new ArrayList<>();
        for (int i = 0; i <= N; i++) adj.add(new ArrayList<>());

        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            int w = Integer.parseInt(st.nextToken());
            adj.get(u).add(new long[]{v, w});
        }

        long[] distS = dijkstra(N, S, adj);
        long[] distT = dijkstra(N, T, adj);

        long best = Long.MAX_VALUE;
        int bestNode = -1;

        for (int node = 1; node <= N; node++) {
            if (distS[node] == Long.MAX_VALUE || distT[node] == Long.MAX_VALUE) continue;
            long meetTime = Math.max(distS[node], distT[node]);
            if (meetTime < best) {
                best = meetTime;
                bestNode = node;
            }
        }

        PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

        if (bestNode == -1) {
            out.println(-1);
        } else {
            out.println(best + " " + bestNode);
        }

        out.flush();
    }

    static long[] dijkstra(int N, int src, List<List<long[]>> adj) {
        long[] dist = new long[N + 1];
        Arrays.fill(dist, Long.MAX_VALUE);
        boolean[] visited = new boolean[N + 1];
        dist[src] = 0;

        PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));
        pq.add(new long[]{0, src});

        while (!pq.isEmpty()) {
            long[] cur = pq.poll();
            int node = (int) cur[1];
            if (visited[node]) continue;
            visited[node] = true;

            for (long[] edge : adj.get(node)) {
                int next = (int) edge[0];
                long weight = edge[1];
                if (dist[node] + weight < dist[next]) {
                    dist[next] = dist[node] + weight;
                    pq.add(new long[]{dist[next], next});
                }
            }
        }
        return dist;
    }
}