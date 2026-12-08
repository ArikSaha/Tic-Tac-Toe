import java.io.*;
import java.util.*;


public class A7{
    public static void main (String [] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out);

        int T = Integer.parseInt(br.readLine());

        for(int i=0; i<T; i++){
            int n = Integer.parseInt(br.readLine());
    
            int [] id = new int [n];
            int [] mrk = new int [n];

            StringTokenizer st1 = new StringTokenizer(br.readLine());

            for(int j = 0; j < n; j++){
                id[j] = Integer.parseInt(st1.nextToken());
             }

            StringTokenizer st2 = new StringTokenizer(br.readLine());

            for(int k = 0; k < n; k++){
                 mrk[k] = Integer.parseInt(st2.nextToken());
            }

            int swaps = 0;

            for(int l=0; l<n; l++){
                int best = l;
                for(int j=l+1; j<n; j++){
                    if(mrk[j] > mrk[best]){
                        best = j;
                    }else if(mrk[j] == mrk[best] && id[j] < id[best]){
                        best = j;
                    }
                }

             if(best != l){
                int tmp = mrk[l];
                mrk[l] = mrk[best];
                mrk[best] = tmp;

                tmp = id[l];
                id[l] = id[best];
                id[best] = tmp;
                
                swaps++;
            }

        }

            out.println("Minimum swaps: "+swaps);
            for(int m=0; m<n; m++){
                out.println("ID: "+id[m]+" Mark: "+mrk[m]);
            }
            out.flush();
    }

  }
}

