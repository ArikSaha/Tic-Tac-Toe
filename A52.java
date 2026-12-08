import java.io.*;

public class A52 {
    public static void main(String[] args) throws IOException {
        DataInputStream in = new DataInputStream(new BufferedInputStream(System.in, 1 << 16));

        int n = nextInt(in);
        int m = nextInt(in);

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

        boolean[] visited = new boolean[n + 1];
        int[] stack = new int[2 * m + 5];
        int top = 0;

        stack[top++] = 1;

        StringBuilder sb = new StringBuilder();

        while (top > 0) {
            int u = stack[--top];
            if (visited[u]) continue;

            visited[u] = true;
            sb.append(u).append(' ');

            int start = adjStart[u];
            int end = adjStart[u + 1];

            for (int idx = end - 1; idx >= start; idx--) {
                int v = adjList[idx];
                if (!visited[v]) {
                    stack[top++] = v;
                }
            }
        }

        if (sb.length() > 0) sb.setLength(sb.length() - 1);

        PrintWriter pw = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));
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