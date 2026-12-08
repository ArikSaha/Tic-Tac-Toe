import java.io.*;
import java.util.*;

public class A61 {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(reader);
        PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

        st.nextToken();
        int testCases = (int) st.nval;

        StringBuilder result = new StringBuilder();

        for (int t = 0; t < testCases; t++) {
            st.nextToken();
            int n = (int) st.nval;
            st.nextToken();
            int m = (int) st.nval;

            List<List<Integer>> adjacencyList = new ArrayList<>();
            for (int i = 0; i <= n; i++) {
                adjacencyList.add(new ArrayList<>());
            }

            int[] inDegree = new int[n + 1];

            for (int i = 0; i < m; i++) {
                st.nextToken();
                int a = (int) st.nval;
                st.nextToken();
                int b = (int) st.nval;

                adjacencyList.get(a).add(b);
                inDegree[b]++;
            }

            Queue<Integer> queue = new LinkedList<>();
            for (int course = 1; course <= n; course++) {
                if (inDegree[course] == 0) {
                    queue.add(course);
                }
            }

            List<Integer> order = new ArrayList<>();

            while (!queue.isEmpty()) {
                int current = queue.poll();
                order.add(current);

                for (int next : adjacencyList.get(current)) {
                    inDegree[next]--;
                    if (inDegree[next] == 0) {
                        queue.add(next);
                    }
                }
            }

            if (order.size() < n) {
                result.append(-1).append("\n");
            } else {
                for (int i = 0; i < order.size(); i++) {
                    result.append(order.get(i));
                    if (i < order.size() - 1) {
                        result.append(" ");
                    }
                }
                result.append("\n");
            }
        }

        out.print(result);
        out.flush();
        out.close();
    }
}