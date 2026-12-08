import java.io.*;
import java.util.*;

public class A66 {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

        StringTokenizer firstLine = new StringTokenizer(reader.readLine());
        String start = firstLine.nextToken();
        String target = firstLine.nextToken();

        int n = Integer.parseInt(reader.readLine().trim());

        boolean[] forbidden = new boolean[10000];
        for (int i = 0; i < n; i++) {
            String combo = reader.readLine().trim();
            forbidden[Integer.parseInt(combo)] = true;
        }

        int startState = Integer.parseInt(start);
        int targetState = Integer.parseInt(target);

        int[] distance = new int[10000];
        Arrays.fill(distance, -1);

        Queue<Integer> queue = new LinkedList<>();
        distance[startState] = 0;
        queue.add(startState);

        while (!queue.isEmpty()) {
            int current = queue.poll();

            if (current == targetState) {
                break;
            }

            int[] digits = new int[4];
            int temp = current;
            for (int i = 3; i >= 0; i--) {
                digits[i] = temp % 10;
                temp /= 10;
            }

            for (int position = 0; position < 4; position++) {
                int originalDigit = digits[position];

                digits[position] = (originalDigit + 1) % 10;
                tryMove(digits, forbidden, distance, current, queue);

                digits[position] = (originalDigit + 9) % 10;
                tryMove(digits, forbidden, distance, current, queue);

                digits[position] = originalDigit;
            }
        }

        out.println(distance[targetState]);

        out.flush();
        out.close();
    }

    private static void tryMove(int[] digits, boolean[] forbidden, int[] distance, int current, Queue<Integer> queue) {
        int nextState = digits[0] * 1000 + digits[1] * 100 + digits[2] * 10 + digits[3];

        if (!forbidden[nextState] && distance[nextState] == -1) {
            distance[nextState] = distance[current] + 1;
            queue.add(nextState);
        }
    }
}