import java.io.*;
import java.util.*;

public class A54 {
    public static void main(String[] args) throws IOException {
        DataInputStream in = new DataInputStream(new BufferedInputStream(System.in, 1 << 16));

        int n = nextInt(in);
        int m = nextInt(in);
        int s = nextInt(in);
        int d = nextInt(in);
        int k = nextInt(in);

        int[] us = new int[m];
        int[] vs = new int[m];

        for (int i = 0; i < m; i++) {
            us[i] = nextInt(in);
            vs[i] = nextInt(in);
        }

        int[] outDeg = new int[n + 1];
        int[] inDeg = new int[n + 1];
        for (int i = 0; i < m; i++) {
            outDeg[us[i]]++;
            inDeg[vs[i]]++;
        }

        int[] fwdStart = new int[n + 2];
        int[] revStart = new int[n + 2];
        for (int i = 1; i <= n; i++) {
            fwdStart[i + 1] = fwdStart[i] + outDeg[i];
            revStart[i + 1] = revStart[i] + inDeg[i];
        }

        int[] fwdList = new int[m];
        int[] revList = new int[m];
        int[] fwdPos = new int[n + 1];
        int[] revPos = new int[n + 1];
        System.arraycopy(fwdStart, 0, fwdPos, 0, n + 1);
        System.arraycopy(revStart, 0, revPos, 0, n + 1);

        for (int i = 0; i < m; i++) {
            int u = us[i];
            int v = vs[i];
            fwdList[fwdPos[u]++] = v;
            revList[revPos[v]++] = u;
        }

        int[] dist1 = new int[n + 1];
        int[] par1 = new int[n + 1];
        Arrays.fill(dist1, -1);
        Arrays.fill(par1, -1);

        int[] queue = new int[n];
        int head = 0, tail = 0;
        dist1[s] = 0;
        queue[tail++] = s;
        while (head < tail) {
            int u = queue[head++];
            int start = fwdStart[u];
            int end = fwdStart[u + 1];
            for (int idx = start; idx < end; idx++) {
                int v = fwdList[idx];
                if (dist1[v] == -1) {
                    dist1[v] = dist1[u] + 1;
                    par1[v] = u;
                    queue[tail++] = v;
                }
            }
        }

        int[] dist2 = new int[n + 1];
        int[] par2 = new int[n + 1];
        Arrays.fill(dist2, -1);
        Arrays.fill(par2, -1);

        head = 0;
        tail = 0;
        dist2[d] = 0;
        queue[tail++] = d;
        while (head < tail) {
            int u = queue[head++];
            int start = revStart[u];
            int end = revStart[u + 1];
            for (int idx = start; idx < end; idx++) {
                int v = revList[idx];
                if (dist2[v] == -1) {
                    dist2[v] = dist2[u] + 1;
                    par2[v] = u;
                    queue[tail++] = v;
                }
            }
        }

        PrintWriter pw = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

        if (dist1[k] == -1 || dist2[k] == -1) {
            pw.println(-1);
            pw.flush();
            return;
        }

        int totalLen = dist1[k] + dist2[k];
        pw.println(totalLen);

        int[] firstPart = new int[dist1[k] + 1];
        int cur = k;
        int idx = firstPart.length - 1;
        while (cur != -1) {
            firstPart[idx--] = cur;
            cur = par1[cur];
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < firstPart.length; i++) {
            if (i > 0) sb.append(' ');
            sb.append(firstPart[i]);
        }

        cur = par2[k];
        while (cur != -1) {
            sb.append(' ').append(cur);
            cur = par2[cur];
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