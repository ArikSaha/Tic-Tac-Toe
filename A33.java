import java.io.*;
import java.util.*;

public class A33 {
    static final long MOD = 107;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        long a = Long.parseLong(st.nextToken());
        long b = Long.parseLong(st.nextToken());

        System.out.println(fastExpo(a % MOD, b, MOD));
    }

    static long fastExpo(long base, long exp, long mod) {
        long result = 1;
        base = base % mod;

        while (exp > 0) {
            if ((exp & 1) == 1) {        
                result = (result * base) % mod;
            }
            exp >>= 1;                    
            base = (base * base) % mod;   
        }
        return result;
    }
}