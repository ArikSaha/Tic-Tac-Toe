import java.io.*;
import java.util.*;

public class A32 {
    static int[] bit;
    static int OFFSET = 1_000_000;     
    static int SIZE = 2_000_002;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

        int n = Integer.parseInt(br.readLine().trim());
        int[] arr = new int[n];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        bit = new int[SIZE + 1];
        long ans = 0;

        for (int j = 0; j < n; j++) {
            long threshold = (long) arr[j] * (long) arr[j];  

            if (threshold <= 1_000_000L) {
                int t = (int) threshold;
                int countLE = query(t + OFFSET + 1);   
                ans += (long) j - countLE;              
            }
            

            update(arr[j] + OFFSET + 1, 1);   
        }

        out.println(ans);
        out.flush();
    }

    static void update(int pos, int delta) {
        for (; pos <= SIZE; pos += pos & (-pos)) {
            bit[pos] += delta;
        }
    }

    static int query(int pos) {
        int sum = 0;
        for (; pos > 0; pos -= pos & (-pos)) {
            sum += bit[pos];
        }
        return sum;
    }
}