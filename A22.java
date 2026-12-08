import java.io.*;
import java.util.*;

public class A22{
    public static void main(String[]args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out);

        StringTokenizer st =  new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        long m = Long.parseLong(st.nextToken());
        long k = Long.parseLong(st.nextToken());

        long [] a = new long [n];
        long [] b = new long [(int) m];

        st = new StringTokenizer(br.readLine());
        for(int i=0; i<n; i++){
            a[i] = Long.parseLong(st.nextToken());
        }
        st = new StringTokenizer(br.readLine());
        for(int i=0; i<m; i++){
            b[i] = Long.parseLong(st.nextToken());
        }

        int i = 0;
        int j = (int)m-1;
        int bestI = 1, bestJ = 1;
        long bestDiff = Long.MAX_VALUE;

        while(i<n && j>=0){
            long sum = (a[i] + b[j]);
            long diff = Math.abs(sum - k);

            if (diff < bestDiff) {
                bestDiff = diff;
                bestI = i+1; 
                bestJ = j+1;   
            }

         
            if(sum < k){
                i++;
            }else if(sum > k){
                j--;
            }else{
                break;
            }
        }

        out.print(bestI+" "+bestJ);
        out.flush();
       
    }
}
