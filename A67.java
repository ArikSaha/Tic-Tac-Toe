import java.io.*;
import java.util.*;

public class A67 {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

        StringTokenizer firstLine = new StringTokenizer(reader.readLine());
        int n = Integer.parseInt(firstLine.nextToken());
        String startWord = firstLine.nextToken();
        String targetWord = firstLine.nextToken();

        String[] words = new String[n];
        for (int i = 0; i < n; i++) {
            words[i] = reader.readLine().trim();
        }

        int letterNodesStart = n;
        int totalNodes = n + 26;

        List<List<Integer>> adjacencyList = new ArrayList<>();
        for (int i = 0; i < totalNodes; i++) {
            adjacencyList.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            String word = words[i];

            int firstLetter = word.charAt(0) - 'A';
            int lastLetter = word.charAt(word.length() - 1) - 'A';

            int firstLetterNode = letterNodesStart + firstLetter;
            int lastLetterNode = letterNodesStart + lastLetter;

            adjacencyList.get(i).add(lastLetterNode);
            adjacencyList.get(firstLetterNode).add(i);
        }

        int startIndex = -1;
        for (int i = 0; i < n; i++) {
            if (words[i].equals(startWord)) {
                startIndex = i;
                break;
            }
        }

        boolean[] visited = new boolean[totalNodes];
        Queue<Integer> queue = new LinkedList<>();
        visited[startIndex] = true;
        queue.add(startIndex);

        while (!queue.isEmpty()) {
            int current = queue.poll();

            for (int next : adjacencyList.get(current)) {
                if (!visited[next]) {
                    visited[next] = true;
                    queue.add(next);
                }
            }
        }

        boolean reachable = false;
        for (int i = 0; i < n; i++) {
            if (words[i].equals(targetWord) && visited[i]) {
                reachable = true;
                break;
            }
        }

        out.println(reachable ? "YES" : "NO");

        out.flush();
        out.close();
    }
}