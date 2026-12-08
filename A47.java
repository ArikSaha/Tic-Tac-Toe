import java.io.*;
import java.util.*;

public class A47 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        Set<Long> positions = new HashSet<>();
        int[] xs = new int[k];
        int[] ys = new int[k];

        for (int i = 0; i < k; i++) {
            st = new StringTokenizer(br.readLine());
            int x = Integer.parseInt(st.nextToken());
            int y = Integer.parseInt(st.nextToken());
            xs[i] = x;
            ys[i] = y;
            positions.add((long) x * 2000 + y);
        }

        int[] dx = {1, 1, -1, -1, 2, 2, -2, -2};
        int[] dy = {2, -2, 2, -2, 1, -1, 1, -1};

        boolean found = false;

        for (int i = 0; i < k && !found; i++) {
            for (int d = 0; d < 8; d++) {
                int nx = xs[i] + dx[d];
                int ny = ys[i] + dy[d];
                if (nx >= 1 && nx <= n && ny >= 1 && ny <= m) {
                    if (positions.contains((long) nx * 2000 + ny)) {
                        found = true;
                        break;
                    }
                }
            }
        }


        pw.println(found ? "YES" : "NO");
        pw.flush();
    }
}