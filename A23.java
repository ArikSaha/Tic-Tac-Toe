import java.io.*;
import java.util.*;

public class A23{
    public static void main(String[]args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out);

        int n = Integer.parseInt(br.readLine());
        StringTokenizer st1 =  new StringTokenizer(br.readLine());
        long [] a = new long [n];
        for(int i=0; i<n; i++){
            a[i] = Long.parseLong(st1.nextToken());
        }

        int m = Integer.parseInt(br.readLine());
        StringTokenizer st2 =  new StringTokenizer(br.readLine());
        long [] b = new long [m];
        for(int i=0; i<m; i++){
            b[i] = Long.parseLong(st2.nextToken());
        }  
        
        StringBuilder sb = new StringBuilder();
        int i=0, j=0;

        while(i<n && j<m){
            if(a[i]<=b[j]){
                sb.append(a[i]).append(" ");
                i++;
            }else{
                sb.append(b[j]).append(" ");
                j++;
            }
        }

        while(i < n){
            sb.append(a[i]).append(' ');
            i++;
        }

        while(j < m){
            sb.append(b[j]).append(' ');
            j++;
        }       

        out.println(sb.toString().trim());
        out.flush();
      
    }

}