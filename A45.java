import java.io.*;
import java.util.*;

public class A45 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        int[] diff = new int[n + 1];

        if (m > 0) {
            int[] u = new int[m];
            int[] v = new int[m];

            st = new StringTokenizer(br.readLine());
            for (int i = 0; i < m; i++) u[i] = Integer.parseInt(st.nextToken());

            st = new StringTokenizer(br.readLine());
            for (int i = 0; i < m; i++) v[i] = Integer.parseInt(st.nextToken());

            for (int i = 0; i < m; i++) {
                diff[u[i]]--;
                diff[v[i]]++;
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= n; i++) {
            sb.append(diff[i]);
            if (i < n) sb.append(' ');
        }
        sb.append('\n');


        pw.print(sb);
        pw.flush();
    }
}