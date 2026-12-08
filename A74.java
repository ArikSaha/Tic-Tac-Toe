import java.io.*;
import java.util.*;

public class A74 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int S = Integer.parseInt(st.nextToken());
        int D = Integer.parseInt(st.nextToken());

        long[] w = new long[N + 1];
        st = new StringTokenizer(br.readLine());
        for (int i = 1; i <= N; i++) w[i] = Long.parseLong(st.nextToken());

        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i <= N; i++) adj.add(new ArrayList<>());

        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            adj.get(u).add(v);
        }

        long[] dist = new long[N + 1];
        Arrays.fill(dist, Long.MAX_VALUE);
        boolean[] visited = new boolean[N + 1];
        dist[S] = w[S];

        PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));
        pq.add(new long[]{dist[S], S});

        while (!pq.isEmpty()) {
            long[] cur = pq.poll();
            int node = (int) cur[1];
            if (visited[node]) continue;
            visited[node] = true;

            for (int next : adj.get(node)) {
                long newCost = dist[node] + w[next];
                if (newCost < dist[next]) {
                    dist[next] = newCost;
                    pq.add(new long[]{newCost, next});
                }
            }
        }

        PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

        if (dist[D] == Long.MAX_VALUE) {
            out.println(-1);
        } else {
            out.println(dist[D]);
        }

        out.flush();
    }
}