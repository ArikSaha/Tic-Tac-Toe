    import java.io.*;
    import java.util.*;

    public class A28 {
        public static void main(String[] args) throws Exception {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            PrintWriter out = new PrintWriter(System.out);

            StringTokenizer st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            long k = Long.parseLong(st.nextToken());

            long[] l = new long[n];
            st = new StringTokenizer(br.readLine());
            long maxVal = 0;
            for (int i = 0; i < n; i++) {
                l[i] = Long.parseLong(st.nextToken());
                maxVal = Math.max(maxVal, l[i]);
            }

            if (countPieces(l, 1) < k) {
                out.println(-1);
                out.flush();
                return;
            }

            long lo = 1, hi = maxVal;

            while (lo < hi) {
                long mid = lo + (hi - lo + 1) / 2;
                if (countPieces(l, mid) >= k) {
                    lo = mid;
                } else {
                    hi = mid - 1;
                }
            }

            out.println(lo);
            out.flush();
        }

        static long countPieces(long[] l, long length) {
            long total = 0;
            for (long val : l) {
                total += val / length;
            }
            return total;
        }
    }