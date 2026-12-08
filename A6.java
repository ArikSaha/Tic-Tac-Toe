import java.io.*;
import java.util.*;


public class A6{
    public static void main (String [] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out);

        int n = Integer.parseInt(br.readLine());
        int [] a = new int [n];
        StringTokenizer st = new StringTokenizer(br.readLine());

        for(int i=0; i<n; i++){
            a[i] = Integer.parseInt(st.nextToken());
        }
        for(int j=0; j<n; j++){
          for(int i=0; i<n-1; i++){
              if(a[i]%2==0 && a[i+1]%2==0 || a[i]%2!=0 && a[i+1]%2!=0){
                if(a[i]>a[i+1]){
                    int temp = a[i];
                    a[i] = a[i+1];
                    a[i+1] = temp;
                }
              }
         }
        }
        for(int i=0; i<n; i++){
            out.print(a[i] + " ");
        }
        out.flush();
    }

}



