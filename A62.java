import java.io.*;
import java.util.*;

public class A62 {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(reader);
        PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

        st.nextToken();
        int n = (int) st.nval;
        st.nextToken();
        int m = (int) st.nval;

        List<List<Integer>> adjacencyList = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adjacencyList.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            st.nextToken();
            int u = (int) st.nval;
            st.nextToken();
            int v = (int) st.nval;

            adjacencyList.get(u).add(v);
            adjacencyList.get(v).add(u);
        }

        int[] color = new int[n + 1];
        Arrays.fill(color, -1);

        long totalMax = 0;

        for (int start = 1; start <= n; start++) {
            if (color[start] != -1) {
                continue;
            }

            int countZero = 0;
            int countOne = 0;

            Queue<Integer> queue = new LinkedList<>();
            color[start] = 0;
            queue.add(start);

            while (!queue.isEmpty()) {
                int current = queue.poll();

                if (color[current] == 0) {
                    countZero++;
                } else {
                    countOne++;
                }

                for (int next : adjacencyList.get(current)) {
                    if (color[next] == -1) {
                        color[next] = 1 - color[current];
                        queue.add(next);
                    }
                }
            }

            totalMax += Math.max(countZero, countOne);
        }

        out.println(totalMax);
        out.flush();
        out.close();
    }
}