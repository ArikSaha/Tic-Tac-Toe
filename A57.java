import java.io.*;

public class A57 {
    public static void main(String[] args) throws IOException {
        DataInputStream in = new DataInputStream(new BufferedInputStream(System.in, 1 << 16));

        int n = nextInt(in);
        int m = nextInt(in);

        int[] us = new int[m];
        int[] vs = new int[m];
        int[] outDeg = new int[n + 1];
        int[] inDeg = new int[n + 1];

        for (int i = 0; i < m; i++) {
            int u = nextInt(in);
            int v = nextInt(in);
            us[i] = u;
            vs[i] = v;
            outDeg[u]++;
            inDeg[v]++;
        }

        int[] adjStart = new int[n + 2];
        for (int i = 1; i <= n; i++) {
            adjStart[i + 1] = adjStart[i] + outDeg[i];
        }

        int[] adjList = new int[m];
        int[] pos = new int[n + 1];
        System.arraycopy(adjStart, 0, pos, 0, n + 1);

        for (int i = 0; i < m; i++) {
            int u = us[i];
            int v = vs[i];
            adjList[pos[u]++] = v;
        }

        int[] queue = new int[n];
        int head = 0, tail = 0;
        int[] indegCopy = new int[n + 1];
        System.arraycopy(inDeg, 0, indegCopy, 0, n + 1);

        for (int i = 1; i <= n; i++) {
            if (indegCopy[i] == 0) {
                queue[tail++] = i;
            }
        }

        int visitedCount = 0;

        while (head < tail) {
            int u = queue[head++];
            visitedCount++;
            int start = adjStart[u];
            int end = adjStart[u + 1];
            for (int idx = start; idx < end; idx++) {
                int v = adjList[idx];
                indegCopy[v]--;
                if (indegCopy[v] == 0) {
                    queue[tail++] = v;
                }
            }
        }

        PrintWriter pw = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));
        pw.println(visitedCount == n ? "NO" : "YES");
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