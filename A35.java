import java.io.*;
import java.util.*;

public class A35 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

        int T = Integer.parseInt(br.readLine().trim());
        StringBuilder sb = new StringBuilder();

        for (int j = 0; j < T; j++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            long a = Long.parseLong(st.nextToken());
            long n = Long.parseLong(st.nextToken());
            long m = Long.parseLong(st.nextToken());

            sb.append(solve(a, n, m)).append('\n');   
        }

        out.print(sb);
        out.flush();
    }

    static long solve(long a, long n, long m) {
        a = a % m;
        long[] mat = matrixExpo(a, m, n - 1);
        long s = (mat[2] * a % m + mat[3] * a % m) % m;
        return s;
    }

    static long[] matrixExpo(long a, long m, long exp) {
        long r11 = 1, r12 = 0, r21 = 0, r22 = 1;
        long b11 = a % m, b12 = 0, b21 = a % m, b22 = 1;

        while (exp > 0) {
            if ((exp & 1) == 1) {
                long n11 = (r11 * b11 + r12 * b21) % m;
                long n12 = (r11 * b12 + r12 * b22) % m;
                long n21 = (r21 * b11 + r22 * b21) % m;
                long n22 = (r21 * b12 + r22 * b22) % m;
                r11 = n11; r12 = n12; r21 = n21; r22 = n22;
            }

            long s11 = (b11 * b11 + b12 * b21) % m;
            long s12 = (b11 * b12 + b12 * b22) % m;
            long s21 = (b21 * b11 + b22 * b21) % m;
            long s22 = (b21 * b12 + b22 * b22) % m;
            b11 = s11; b12 = s12; b21 = s21; b22 = s22;

            exp >>= 1;
        }

        return new long[]{r11, r12, r21, r22};
    }
}