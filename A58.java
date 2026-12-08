import java.io.*;
import java.util.*;

public class A58 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int r = Integer.parseInt(st.nextToken());
        int h = Integer.parseInt(st.nextToken());

        char[][] grid = new char[r][];
        for (int i = 0; i < r; i++) {
            grid[i] = br.readLine().toCharArray();
        }

        boolean[][] visited = new boolean[r][h];
        int[] queue = new int[r * h];
        int maxDiamonds = 0;

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < h; j++) {
                if (grid[i][j] != '#' && !visited[i][j]) {
                    int head = 0, tail = 0;
                    int start = i * h + j;
                    visited[i][j] = true;
                    queue[tail++] = start;

                    int diamondCount = 0;
                    if (grid[i][j] == 'D') diamondCount++;

                    while (head < tail) {
                        int cur = queue[head++];
                        int cr = cur / h;
                        int cc = cur % h;

                        for (int d = 0; d < 4; d++) {
                            int nr = cr + dr[d];
                            int nc = cc + dc[d];
                            if (nr >= 0 && nr < r && nc >= 0 && nc < h && !visited[nr][nc] && grid[nr][nc] != '#') {
                                visited[nr][nc] = true;
                                if (grid[nr][nc] == 'D') diamondCount++;
                                queue[tail++] = nr * h + nc;
                            }
                        }
                    }

                    if (diamondCount > maxDiamonds) maxDiamonds = diamondCount;
                }
            }
        }

        PrintWriter pw = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));
        pw.println(maxDiamonds);
        pw.flush();
    }
}