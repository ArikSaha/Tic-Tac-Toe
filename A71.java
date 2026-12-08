import java.io.*;
import java.util.*;

public class A71 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int S = Integer.parseInt(st.nextToken());
        int D = Integer.parseInt(st.nextToken());

        int[] u = new int[M];
        int[] v = new int[M];
        int[] w = new int[M];

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < M; i++) u[i] = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < M; i++) v[i] = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < M; i++) w[i] = Integer.parseInt(st.nextToken());

        List<List<long[]>> adj = new ArrayList<>();
        for (int i = 0; i <= N; i++) adj.add(new ArrayList<>());

        for (int i = 0; i < M; i++) {
            adj.get(u[i]).add(new long[]{v[i], w[i]});
        }

        long[] dist = new long[N + 1];
        Arrays.fill(dist, Long.MAX_VALUE);
        int[] parent = new int[N + 1];
        Arrays.fill(parent, -1);
        boolean[] visited = new boolean[N + 1];

        dist[S] = 0;
        PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));
        pq.add(new long[]{0, S});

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
                    parent[next] = node;
                    pq.add(new long[]{dist[next], next});
                }
            }
        }

        PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

        if (dist[D] == Long.MAX_VALUE) {
            out.println(-1);
        } else {
            out.println(dist[D]);
            List<Integer> path = new ArrayList<>();
            int cur = D;
            while (cur != -1) {
                path.add(cur);
                cur = parent[cur];
            }
            Collections.reverse(path);
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < path.size(); i++) {
                sb.append(path.get(i));
                if (i != path.size() - 1) sb.append(" ");
            }
            out.println(sb.toString());
        }

        out.flush();
    }
}