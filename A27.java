import java.io.*;
import java.util.*;

public class A27 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter((System.out));

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        long[] a = new long[n];
        st = new StringTokenizer(br.readLine());
        long maxVal = 0, totalSum = 0;
        for (int i = 0; i < n; i++) {
            a[i] = Long.parseLong(st.nextToken());
            maxVal = Math.max(maxVal, a[i]);
            totalSum += a[i];
        }

        long lo = maxVal;
        long hi = totalSum;

        while (lo < hi) {
            long mid = lo + (hi - lo) / 2;
            if (countPartitions(a, mid) <= k) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }

        out.println(lo);
        out.flush();
    }

    static int countPartitions(long[] a, long limit) {
        int parts = 1;
        long currentSum = 0;
        for (long val : a) {
            if (currentSum + val > limit) {
                parts++;
                currentSum = val;
            } else {
                currentSum += val;
            }
        }
        return parts;
    }
}