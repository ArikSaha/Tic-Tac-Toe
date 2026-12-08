import java.io.*;
import java.util.*;


public class A4{
    public static void main (String [] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out);

        int n = Integer.parseInt(br.readLine());

        for(int i=0; i<n; i++){
            int m = Integer.parseInt(br.readLine());

            StringTokenizer st = new StringTokenizer(br.readLine());

            int prev = Integer.parseInt(st.nextToken());

            boolean isSorted = true;

            for(int j=0; j<m-1; j++){
                int curr = Integer.parseInt(st.nextToken());
                if(prev>curr){
                    isSorted = false;
                    break;
                }
                prev = curr;
            }
             if (isSorted){
                    out.println("YES");
                }else{
                    out.println("NO");
                }
        }
        out.flush();
    }   
}   