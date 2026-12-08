import java.io.*;
import java.util.*;

public class A68 {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

        int n = Integer.parseInt(reader.readLine().trim());

        String[] words = new String[n];
        for (int i = 0; i < n; i++) {
            words[i] = reader.readLine().trim();
        }

        boolean[] usedChar = new boolean[26];
        for (String word : words) {
            for (int i = 0; i < word.length(); i++) {
                usedChar[word.charAt(i) - 'a'] = true;
            }
        }

        boolean[][] edgeExists = new boolean[26][26];
        int[] inDegree = new int[26];

        boolean isValid = true;

        for (int i = 0; i < n - 1; i++) {
            String first = words[i];
            String second = words[i + 1];

            int minLength = Math.min(first.length(), second.length());
            int diffIndex = -1;

            for (int j = 0; j < minLength; j++) {
                if (first.charAt(j) != second.charAt(j)) {
                    diffIndex = j;
                    break;
                }
            }

            if (diffIndex == -1) {
                if (first.length() > second.length()) {
                    isValid = false;
                    break;
                }
            } else {
                int fromChar = first.charAt(diffIndex) - 'a';
                int toChar = second.charAt(diffIndex) - 'a';

                if (!edgeExists[fromChar][toChar]) {
                    edgeExists[fromChar][toChar] = true;
                    inDegree[toChar]++;
                }
            }
        }

        if (!isValid) {
            out.println(-1);
            out.flush();
            out.close();
            return;
        }

        PriorityQueue<Integer> heap = new PriorityQueue<>();
        for (int c = 0; c < 26; c++) {
            if (usedChar[c] && inDegree[c] == 0) {
                heap.add(c);
            }
        }

        StringBuilder order = new StringBuilder();
        int totalChars = 0;
        for (int c = 0; c < 26; c++) {
            if (usedChar[c]) {
                totalChars++;
            }
        }

        while (!heap.isEmpty()) {
            int current = heap.poll();
            order.append((char) ('a' + current));

            for (int next = 0; next < 26; next++) {
                if (edgeExists[current][next]) {
                    inDegree[next]--;
                    if (inDegree[next] == 0) {
                        heap.add(next);
                    }
                }
            }
        }

        if (order.length() < totalChars) {
            out.println(-1);
        } else {
            out.println(order.toString());
        }

        out.flush();
        out.close();
    }
}