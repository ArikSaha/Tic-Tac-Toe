import java.io.*;
import java.util.*;

public class A83 {
    static int[] parent, sizeArr;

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
        if (sizeArr[ra] < sizeArr[rb]) { int t = ra; ra = rb; rb = t; }
        parent[rb] = ra;
        sizeArr[ra] += sizeArr[rb];
        return true;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        int[] eu = new int[m];
        int[] ev = new int[m];
        int[] ew = new int[m];
        Integer[] idx = new Integer[m];

        for (int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            eu[i] = Integer.parseInt(st.nextToken());
            ev[i] = Integer.parseInt(st.nextToken());
            ew[i] = Integer.parseInt(st.nextToken());
            idx[i] = i;
        }

        Arrays.sort(idx, (a, b) -> ew[a] - ew[b]);

        parent = new int[n + 1];
        sizeArr = new int[n + 1];
        for (int i = 1; i <= n; i++) { parent[i] = i; sizeArr[i] = 1; }

        boolean[] used = new boolean[m];
        List<List<int[]>> tree = new ArrayList<>();
        for (int i = 0; i <= n; i++) tree.add(new ArrayList<>());

        long mstCost = 0;
        int edgesUsed = 0;

        for (int i = 0; i < m && edgesUsed < n - 1; i++) {
            int e = idx[i];
            if (union(eu[e], ev[e])) {
                used[e] = true;
                mstCost += ew[e];
                edgesUsed++;
                tree.get(eu[e]).add(new int[]{ev[e], ew[e]});
                tree.get(ev[e]).add(new int[]{eu[e], ew[e]});
            }
        }

        if (edgesUsed != n - 1) {
            System.out.println(-1);
            return;
        }

        int[][] max1 = new int[n + 1][n + 1];
        int[][] max2 = new int[n + 1][n + 1];

        for (int s = 1; s <= n; s++) {
            Arrays.fill(max1[s], -1);
            Arrays.fill(max2[s], -1);
            boolean[] visited = new boolean[n + 1];
            visited[s] = true;
            ArrayDeque<Integer> queue = new ArrayDeque<>();
            queue.add(s);
            while (!queue.isEmpty()) {
                int cur = queue.poll();
                for (int[] edge : tree.get(cur)) {
                    int next = edge[0];
                    int weight = edge[1];
                    if (!visited[next]) {
                        visited[next] = true;
                        int curMax1 = max1[s][cur];
                        int curMax2 = max2[s][cur];
                        int newMax1, newMax2;
                        if (weight > curMax1) {
                            newMax1 = weight;
                            newMax2 = curMax1;
                        } else if (weight == curMax1) {
                            newMax1 = curMax1;
                            newMax2 = curMax2;
                        } else if (weight > curMax2) {
                            newMax1 = curMax1;
                            newMax2 = weight;
                        } else {
                            newMax1 = curMax1;
                            newMax2 = curMax2;
                        }
                        max1[s][next] = newMax1;
                        max2[s][next] = newMax2;
                        queue.add(next);
                    }
                }
            }
        }

        long best = Long.MAX_VALUE;

        for (int i = 0; i < m; i++) {
            if (used[i]) continue;
            int u = eu[i], v = ev[i], w = ew[i];
            int pathMax1 = max1[u][v];
            int pathMax2 = max2[u][v];
            long candidate;
            if (w == pathMax1) {
                if (pathMax2 == -1) continue;
                candidate = mstCost - pathMax2 + w;
            } else {
                candidate = mstCost - pathMax1 + w;
            }
            if (candidate < best) best = candidate;
        }

        PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));
        out.println(best == Long.MAX_VALUE ? -1 : best);
        out.flush();
    }
}