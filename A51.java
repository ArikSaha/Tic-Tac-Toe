import java.io.*;
import java.util.*;

public class A51 {
    public static void main(String[] args) throws IOException {
        DataInputStream in = new DataInputStream(new BufferedInputStream(System.in, 1 << 16));

        int n = nextInt(in);
        int m = nextInt(in);

        int[] us = new int[m];
        int[] vs = new int[m];
        int[] degree = new int[n + 1];

        for (int i = 0; i < m; i++) {
            int u = nextInt(in);
            int v = nextInt(in);
            us[i] = u;
            vs[i] = v;
            degree[u]++;
            degree[v]++;
        }

        // Build CSR (Compressed Sparse Row) adjacency list
        int[] adjStart = new int[n + 2];
        for (int i = 1; i <= n; i++) {
            adjStart[i + 1] = adjStart[i] + degree[i];
        }

        int[] adjList = new int[2 * m];
        int[] pos = new int[n + 1];
        System.arraycopy(adjStart, 0, pos, 0, n + 1);

        for (int i = 0; i < m; i++) {
            int u = us[i];
            int v = vs[i];
            adjList[pos[u]++] = v;
            adjList[pos[v]++] = u;
        }

        // BFS
        boolean[] visited = new boolean[n + 1];
        int[] queue = new int[n];
        int head = 0, tail = 0;

        visited[1] = true;
        queue[tail++] = 1;

        StringBuilder sb = new StringBuilder();

        while (head < tail) {
            int u = queue[head++];
            sb.append(u).append(' ');

            int start = adjStart[u];
            int end = adjStart[u + 1];
            for (int idx = start; idx < end; idx++) {
                int v = adjList[idx];
                if (!visited[v]) {
                    visited[v] = true;
                    queue[tail++] = v;
                }
            }
        }

        // Trim trailing space
        if (sb.length() > 0) sb.setLength(sb.length() - 1);

        System.out.println(sb);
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