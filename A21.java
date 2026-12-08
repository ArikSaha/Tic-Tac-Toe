import java.io.*;
import java.util.*;

public class A21{
    public static void main(String [] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out);

        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        long S = Integer.parseInt(st.nextToken());

        long [] arr = new long[N];
        st = new StringTokenizer(br.readLine());

        for(int i=0; i<N; i++){
            arr[i] = Long.parseLong(st.nextToken());
        }

        int l = 0;
        int r = N-1;

        long ansI = -1;
        long ansJ = -1;

        while(l<r){
            long sum = arr[l] + arr[r];
            if(sum == S){
                ansI = l + 1;
                ansJ = r + 1;
                break;  
            }else if(sum<S){
                l++;
            }else{
                r--;
            }
        }
        if (ansI == -1) {
            out.println(-1);
        } else {
            out.println(ansI + " " + ansJ);
        }
        out.flush();
    }
}
