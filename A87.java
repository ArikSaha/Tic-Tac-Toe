import java.io.PrintWriter;
import java.util.*;

public class A87 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PrintWriter out = new PrintWriter(System.out);

        int n = sc.nextInt();
        long totalDuration = 0;
        long reward = 0;

        int[][] tasks = new int[n][2];

        for (int i = 0; i < n; i++) {
            tasks[i][0] = sc.nextInt();
            tasks[i][1] = sc.nextInt();
        }

        Arrays.sort(tasks, Comparator.comparingInt(a -> a[0]));

        for (int[] task : tasks) {
            totalDuration += task[0];
            reward += (long) task[1] - totalDuration;
        }

        out.println(reward);
        out.close();
    }
}