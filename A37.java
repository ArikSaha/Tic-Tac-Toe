import java.io.*;
import java.util.*;

public class A37 {
    static int[] pre;
    static int[] postResult;
    static int preIdx = 0;
    static int postIdx = 0;
    static HashMap<Integer, Integer> inIndexMap;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

        int n = Integer.parseInt(br.readLine().trim());

        int[] in = new int[n];
        StringTokenizer st1 = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            in[i] = Integer.parseInt(st1.nextToken());
        }

        pre = new int[n];
        StringTokenizer st2 = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            pre[i] = Integer.parseInt(st2.nextToken());
        }

        inIndexMap = new HashMap<>();
        for (int i = 0; i < n; i++) {
            inIndexMap.put(in[i], i);
        }

        postResult = new int[n];
        build(0, n - 1);

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            sb.append(postResult[i]);
            if (i != n - 1) sb.append(' ');
        }
        out.println(sb.toString());
        out.flush();
    }

    static void build(int inLeft, int inRight) {
        if (inLeft > inRight) return;

        int rootVal = pre[preIdx++];
        int mid = inIndexMap.get(rootVal);    

        build(inLeft, mid - 1);
        build(mid + 1, inRight);
        postResult[postIdx++] = rootVal;
    }
}