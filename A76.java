import java.io.*;
import java.util.*;

public class A76
 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int S = Integer.parseInt(st.nextToken());
        int D = Integer.parseInt(st.nextToken());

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

        long[] dist1 = new long[N + 1];
        long[] dist2 = new long[N + 1];
        Arrays.fill(dist1, Long.MAX_VALUE);
        Arrays.fill(dist2, Long.MAX_VALUE);

        PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));
        dist1[S] = 0;
        pq.add(new long[]{0, S});

        while (!pq.isEmpty()) {
            long[] cur = pq.poll();
            long d = cur[0];
            int node = (int) cur[1];

            if (d > dist2[node]) continue;

            for (long[] edge : adj.get(node)) {
                int next = (int) edge[0];
                long weight = edge[1];
                long newDist = d + weight;

                if (newDist < dist1[next]) {
                    dist2[next] = dist1[next];
                    dist1[next] = newDist;
                    pq.add(new long[]{newDist, next});
                    if (dist2[next] != Long.MAX_VALUE) pq.add(new long[]{dist2[next], next});
                } else if (newDist > dist1[next] && newDist < dist2[next]) {
                    dist2[next] = newDist;
                    pq.add(new long[]{newDist, next});
                }
            }
        }

        PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));
        if (dist2[D] == Long.MAX_VALUE) out.println(-1);
        else out.println(dist2[D]);
        out.flush();
    }
}