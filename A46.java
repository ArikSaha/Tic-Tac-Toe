import java.io.*;
import java.util.*;

public class A46 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));
        int n = Integer.parseInt(br.readLine().trim());
        StringTokenizer st = new StringTokenizer(br.readLine());
        int x = Integer.parseInt(st.nextToken());
        int y = Integer.parseInt(st.nextToken());

        List<int[]> moves = new ArrayList<>();

        for (int a = x - 1; a <= x + 1; a++) {
            for (int b = y - 1; b <= y + 1; b++) {
                if (a == x && b == y) continue;
                if (a >= 1 && a <= n && b >= 1 && b <= n) {
                    moves.add(new int[]{a, b});
                }
            }
        }

        moves.sort((p1, p2) -> {
            if (p1[0] != p2[0]) return Integer.compare(p1[0], p2[0]);
            return Integer.compare(p1[1], p2[1]);
        });

        StringBuilder sb = new StringBuilder();
        sb.append(moves.size()).append('\n');
        for (int[] mv : moves) {
            sb.append(mv[0]).append(' ').append(mv[1]).append('\n');
        }

        pw.print(sb);
        pw.flush();
    }
}