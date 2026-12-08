import java.io.*;
import java.util.*;

public class A65 {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(reader);
        PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

        st.nextToken();
        int n = (int) st.nval;
        st.nextToken();
        int m = (int) st.nval;
        st.nextToken();
        int s = (int) st.nval;
        st.nextToken();
        int q = (int) st.nval;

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

        int[] distance = new int[n + 1];
        Arrays.fill(distance, -1);

        Queue<Integer> queue = new LinkedList<>();

        for (int i = 0; i < s; i++) {
            st.nextToken();
            int source = (int) st.nval;

            if (distance[source] == -1) {
                distance[source] = 0;
                queue.add(source);
            }
        }

        while (!queue.isEmpty()) {
            int current = queue.poll();

            for (int next : adjacencyList.get(current)) {
                if (distance[next] == -1) {
                    distance[next] = distance[current] + 1;
                    queue.add(next);
                }
            }
        }

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < q; i++) {
            st.nextToken();
            int destination = (int) st.nval;

            result.append(distance[destination]);
            if (i < q - 1) {
                result.append(" ");
            }
        }

        out.println(result);

        out.flush();
        out.close();
    }
}