import java.io.*;
import java.util.*;

public class A36 {
    static int[] arr;
    static int[] result;
    static int idx = 0;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

        int n = Integer.parseInt(br.readLine().trim());
        arr = new int[n];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        result = new int[n];
        build(0, n - 1);

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            sb.append(result[i]);
            if (i != n - 1) sb.append(' ');
        }
        out.println(sb.toString());
        out.flush();
    }

    static void build(int left, int right) {
        if (left > right) return;

        int mid = (left + right) / 2;
        result[idx++] = arr[mid];   

        build(left, mid - 1);      
        build(mid + 1, right);     
    }
}