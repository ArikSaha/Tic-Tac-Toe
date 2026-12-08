import java.io.*;
import java.util.*;

public class A38 {
    static int[] in, post;
    static int[] leftChild, rightChild;   
    static int postIdx;
    static HashMap<Integer, Integer> inIndexMap;
    static int[] valueOf;   
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

        int n = Integer.parseInt(br.readLine().trim());

        in = new int[n];
        StringTokenizer st1 = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) in[i] = Integer.parseInt(st1.nextToken());

        post = new int[n];
        StringTokenizer st2 = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) post[i] = Integer.parseInt(st2.nextToken());

        inIndexMap = new HashMap<>();
        for (int i = 0; i < n; i++) inIndexMap.put(in[i], i);

        leftChild = new int[n];
        rightChild = new int[n];
        Arrays.fill(leftChild, -1);
        Arrays.fill(rightChild, -1);

        postIdx = n - 1;
        int rootIdx = buildTree(0, n - 1);

        StringBuilder sb = new StringBuilder();
        preOrder(rootIdx, sb);
        out.println(sb.toString().trim());
        out.flush();
    }

    static int buildTree(int inLeft, int inRight) {
        if (inLeft > inRight) return -1;

        int rootVal = post[postIdx--];          
        int rootPos = inIndexMap.get(rootVal);   

        
        rightChild[rootPos] = buildTree(rootPos + 1, inRight);
        leftChild[rootPos] = buildTree(inLeft, rootPos - 1);

        return rootPos;
    }

    static void preOrder(int nodeIdx, StringBuilder sb) {
        if (nodeIdx == -1) return;
        sb.append(in[nodeIdx]).append(' ');
        preOrder(leftChild[nodeIdx], sb);
        preOrder(rightChild[nodeIdx], sb);
    }
}