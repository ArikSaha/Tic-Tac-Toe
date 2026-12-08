import java.io.*;
import java.util.*;

public class A53 {
    public static void main(String[] args) throws IOException {
        DataInputStream in = new DataInputStream(new BufferedInputStream(System.in, 1 << 16));

        int n = nextInt(in);
        int m = nextInt(in);
        int s = nextInt(in);
        int d = nextInt(in);

        int[] us = new int[m];
        int[] vs = new int[m];

        for (int i = 0; i < m; i++) us[i] = nextInt(in);
        for (int i = 0; i < m; i++) vs[i] = nextInt(in);

        int[] degree = new int[n + 1];
        for (int i = 0; i < m; i++) {
            degree[us[i]]++;
            degree[vs[i]]++;
        }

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

        for (int u = 1; u <= n; u++) {
            Arrays.sort(adjList, adjStart[u], adjStart[u + 1]);
        }

        int[] dist = new int[n + 1];
        Arrays.fill(dist, -1);
        int[] queue = new int[n];
        int head = 0, tail = 0;

        dist[d] = 0;
        queue[tail++] = d;

        while (head < tail) {
            int u = queue[head++];
            int start = adjStart[u];
            int end = adjStart[u + 1];
            for (int idx = start; idx < end; idx++) {
                int v = adjList[idx];
                if (dist[v] == -1) {
                    dist[v] = dist[u] + 1;
                    queue[tail++] = v;
                }
            }
        }

        PrintWriter pw = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

        if (dist[s] == -1) {
            pw.println(-1);
            pw.flush();
            return;
        }

        pw.println(dist[s]);

        StringBuilder sb = new StringBuilder();
        int cur = s;
        sb.append(cur);

        while (cur != d) {
            int start = adjStart[cur];
            int end = adjStart[cur + 1];
            int need = dist[cur] - 1;
            int next = -1;
            for (int idx = start; idx < end; idx++) {
                int v = adjList[idx];
                if (dist[v] == need) {
                    next = v;
                    break;
                }
            }
            cur = next;
            sb.append(' ').append(cur);
        }

        pw.println(sb);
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