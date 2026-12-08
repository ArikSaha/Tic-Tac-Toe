import java.io.*;
import java.util.*;

public class A55 {
    public static void main(String[] args) throws IOException {
        DataInputStream in = new DataInputStream(new BufferedInputStream(System.in, 1 << 16));

        int n = nextInt(in);
        int r = nextInt(in);

        int[] us = new int[n - 1];
        int[] vs = new int[n - 1];

        for (int i = 0; i < n - 1; i++) {
            us[i] = nextInt(in);
            vs[i] = nextInt(in);
        }

        int[] degree = new int[n + 1];
        for (int i = 0; i < n - 1; i++) {
            degree[us[i]]++;
            degree[vs[i]]++;
        }

        int[] adjStart = new int[n + 2];
        for (int i = 1; i <= n; i++) {
            adjStart[i + 1] = adjStart[i] + degree[i];
        }

        int[] adjList = new int[2 * (n - 1)];
        int[] pos = new int[n + 1];
        System.arraycopy(adjStart, 0, pos, 0, n + 1);

        for (int i = 0; i < n - 1; i++) {
            int u = us[i];
            int v = vs[i];
            adjList[pos[u]++] = v;
            adjList[pos[v]++] = u;
        }

        int[] parent = new int[n + 1];
        int[] order = new int[n];
        boolean[] visited = new boolean[n + 1];
        int head = 0, tail = 0;

        parent[r] = 0;
        visited[r] = true;
        order[tail++] = r;

        while (head < tail) {
            int u = order[head++];
            int start = adjStart[u];
            int end = adjStart[u + 1];
            for (int idx = start; idx < end; idx++) {
                int v = adjList[idx];
                if (!visited[v]) {
                    visited[v] = true;
                    parent[v] = u;
                    order[tail++] = v;
                }
            }
        }

        int[] subtreeSize = new int[n + 1];
        for (int i = 1; i <= n; i++) subtreeSize[i] = 1;

        for (int i = n - 1; i >= 1; i--) {
            int u = order[i];
            int p = parent[u];
            if (p != 0) {
                subtreeSize[p] += subtreeSize[u];
            }
        }

        int q = nextInt(in);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < q; i++) {
            int x = nextInt(in);
            sb.append(subtreeSize[x]).append('\n');
        }

        PrintWriter pw = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));
        pw.print(sb);
        pw.flush();
    }

    private static int nextInt(DataInputStream in) throws IOException {
        int ret = 0;
        int b = in.read();
        while (b < '0' || b > '9') {
            b = in.read();
        }
        while (b >= '0' && b <= '9') {
            ret = ret * 10 + (b - '0');
            b = in.read();
        }
        return ret;
    }
}