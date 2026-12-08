import java.io.*;
import java.util.*;

public class A85 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());

        int[] s = new int[n];
        int[] e = new int[n];
        Integer[] idx = new Integer[n];

        for (int i = 0; i < n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            s[i] = Integer.parseInt(st.nextToken());
            e[i] = Integer.parseInt(st.nextToken());
            idx[i] = i;
        }

        Arrays.sort(idx, (a, b) -> e[a] != e[b] ? e[a] - e[b] : s[a] - s[b]);

        List<int[]> chosen = new ArrayList<>();
        long lastEnd = -1;

        for (int i = 0; i < n; i++) {
            int j = idx[i];
            if (s[j] > lastEnd) {
                chosen.add(new int[]{s[j], e[j]});
                lastEnd = e[j];
            }
        }

        StringBuilder sb = new StringBuilder();
        sb.append(chosen.size()).append('\n');
        for (int[] task : chosen) {
            sb.append(task[0]).append(' ').append(task[1]).append('\n');
        }

        PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));
        out.print(sb);
        out.flush();
    }
}