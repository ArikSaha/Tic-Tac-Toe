import java.io.*;
import java.util.*;

public class A64 {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(reader);
        PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

        st.nextToken();
        int n = (int) st.nval;

        List<List<Integer>> adjacencyList = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adjacencyList.add(new ArrayList<>());
        }

        for (int i = 0; i < n - 1; i++) {
            st.nextToken();
            int u = (int) st.nval;
            st.nextToken();
            int v = (int) st.nval;

            adjacencyList.get(u).add(v);
            adjacencyList.get(v).add(u);
        }

        int[] firstBfsResult = bfsFarthest(1, n, adjacencyList);
        int nodeA = firstBfsResult[0];

        int[] secondBfsResult = bfsFarthest(nodeA, n, adjacencyList);
        int nodeB = secondBfsResult[0];
        int longestDistance = secondBfsResult[1];

        out.println(longestDistance);
        out.println(nodeA + " " + nodeB);

        out.flush();
        out.close();
    }

    private static int[] bfsFarthest(int source, int n, List<List<Integer>> adjacencyList) {
        int[] distance = new int[n + 1];
        Arrays.fill(distance, -1);

        Queue<Integer> queue = new LinkedList<>();
        distance[source] = 0;
        queue.add(source);

        int farthestNode = source;
        int maxDistance = 0;

        while (!queue.isEmpty()) {
            int current = queue.poll();

            if (distance[current] > maxDistance) {
                maxDistance = distance[current];
                farthestNode = current;
            }

            for (int next : adjacencyList.get(current)) {
                if (distance[next] == -1) {
                    distance[next] = distance[current] + 1;
                    queue.add(next);
                }
            }
        }

        return new int[]{farthestNode, maxDistance};
    }
}