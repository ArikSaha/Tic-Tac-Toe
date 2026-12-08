import java.io.*;
import java.util.*;


public class A5{
    public static void main (String [] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out);

        int n = Integer.parseInt(br.readLine().trim());

        int[] a = new int[n];
        StringTokenizer st = new StringTokenizer(br.readLine().trim());
        for (int i = 0; i < n; i++) {
            a[i] = Integer.parseInt(st.nextToken());
        }

        int[] sorted = a.clone();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (sorted[j] > sorted[j + 1]) {
                    int tmp = sorted[j];
                    sorted[j] = sorted[j + 1];
                    sorted[j + 1] = tmp;
                }
            }
        }

        List<Integer> evenOrig = new ArrayList<>();
        List<Integer> oddOrig  = new ArrayList<>();
        List<Integer> evenSort = new ArrayList<>();
        List<Integer> oddSort  = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (i % 2 == 0) evenOrig.add(a[i]);
            else oddOrig.add(a[i]);
        }
        for (int i = 0; i < n; i++) {
            if (i % 2 == 0) evenSort.add(sorted[i]);
            else  oddSort.add(sorted[i]);
        }

        for (int i = 0; i < evenOrig.size() - 1; i++)
            for (int j = 0; j < evenOrig.size() - 1 - i; j++)
                if (evenOrig.get(j) > evenOrig.get(j+1)) {
                    int tmp = evenOrig.get(j);
                    evenOrig.set(j, evenOrig.get(j+1));
                    evenOrig.set(j+1, tmp);
                }

        for (int i = 0; i < oddOrig.size() - 1; i++)
            for (int j = 0; j < oddOrig.size() - 1 - i; j++)
                if (oddOrig.get(j) > oddOrig.get(j+1)) {
                    int tmp = oddOrig.get(j);
                    oddOrig.set(j, oddOrig.get(j+1));
                    oddOrig.set(j+1, tmp);
                }

        for (int i = 0; i < evenSort.size() - 1; i++)
            for (int j = 0; j < evenSort.size() - 1 - i; j++)
                if (evenSort.get(j) > evenSort.get(j+1)) {
                    int tmp = evenSort.get(j);
                    evenSort.set(j, evenSort.get(j+1));
                    evenSort.set(j+1, tmp);
                }

        for (int i = 0; i < oddSort.size() - 1; i++)
            for (int j = 0; j < oddSort.size() - 1 - i; j++)
                if (oddSort.get(j) > oddSort.get(j+1)) {
                    int tmp = oddSort.get(j);
                    oddSort.set(j, oddSort.get(j+1));
                    oddSort.set(j+1, tmp);
                }

        if (!evenOrig.equals(evenSort) || !oddOrig.equals(oddSort)) {
            out.println("NO");
            out.flush();
            return;
        }

        List<int[]> ops = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int pos = -1;
            for (int j = i; j < n; j += 2) {
                if (a[j] == sorted[i]) {
                    pos = j;
                    break;
                }
            }
            while (pos > i) {
                ops.add(new int[]{pos - 2 + 1, pos + 1});
                int tmp = a[pos];
                a[pos] = a[pos - 2];
                a[pos - 2] = tmp;
                pos -= 2;
            }
        }

        out.println("YES");
        out.println(ops.size());
        for (int[] op : ops) {
            out.println(op[0] + " " + op[1]);
        }

        out.close();
    }
}