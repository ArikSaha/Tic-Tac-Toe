import java.io.*;

public class A34 {
    static final long MOD = 1_000_000_007L;

    public static void main(String[] args) throws IOException {
        StreamTokenizer in = new StreamTokenizer(
            new BufferedReader(new InputStreamReader(System.in))
        );
        StringBuilder sb = new StringBuilder();

        in.nextToken();
        int t = (int) in.nval;

        while (t-- > 0) {
            in.nextToken(); long a11 = (long) in.nval;
            in.nextToken(); long a12 = (long) in.nval;
            in.nextToken(); long a21 = (long) in.nval;
            in.nextToken(); long a22 = (long) in.nval;

            in.nextToken();
            long x = (long) in.nval;

            long[] res = matrixExpo(a11, a12, a21, a22, x);

            sb.append(res[0]).append(' ').append(res[1]).append('\n');
            sb.append(res[2]).append(' ').append(res[3]).append('\n');
        }

        System.out.print(sb);
    }

    static long[] matrixExpo(long a11, long a12, long a21, long a22, long exp) {
        long r11 = 1, r12 = 0, r21 = 0, r22 = 1;
        long b11 = a11, b12 = a12, b21 = a21, b22 = a22;

        while (exp > 0) {
            if ((exp & 1) == 1) {
                long n11 = (r11 * b11 + r12 * b21) % MOD;
                long n12 = (r11 * b12 + r12 * b22) % MOD;
                long n21 = (r21 * b11 + r22 * b21) % MOD;
                long n22 = (r21 * b12 + r22 * b22) % MOD;
                r11 = n11; r12 = n12; r21 = n21; r22 = n22;
            }

            long s11 = (b11 * b11 + b12 * b21) % MOD;
            long s12 = (b11 * b12 + b12 * b22) % MOD;
            long s21 = (b21 * b11 + b22 * b21) % MOD;
            long s22 = (b21 * b12 + b22 * b22) % MOD;
            b11 = s11; b12 = s12; b21 = s21; b22 = s22;

            exp >>= 1;
        }

        return new long[]{r11, r12, r21, r22};
    }
}