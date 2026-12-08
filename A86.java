import java.util.*;

public class A86 {
    static class Task {
        long start, end;

        Task(long start, long end) {
            this.start = start;
            this.end = end;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        while (T-- > 0) {
            int N = sc.nextInt();
            int M = sc.nextInt();

            Task[] tasks = new Task[N];

            for (int i = 0; i < N; i++) {
                tasks[i] = new Task(sc.nextLong(), sc.nextLong());
            }

            Arrays.sort(tasks, Comparator.comparingLong(a -> a.end));

            TreeMap<Long, Integer> available = new TreeMap<>();

            for (int i = 0; i < M; i++) {
                available.put(Long.MIN_VALUE, available.getOrDefault(Long.MIN_VALUE, 0) + 1);
            }

            int count = 0;

            for (Task task : tasks) {
                Long person = available.lowerKey(task.start);

                if (person != null) {
                    int freq = available.get(person);

                    if (freq == 1)
                        available.remove(person);
                    else
                        available.put(person, freq - 1);

                    available.put(task.end, available.getOrDefault(task.end, 0) + 1);
                    count++;
                }
            }

            System.out.println(count);
        }

        sc.close();
    }
}