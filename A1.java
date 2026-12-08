import java.io.*;
import java.util.*;

public class A1{
    public static void main(String [] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out);

        int n = Integer.parseInt(br.readLine());

        for(int i=0; i<n; i++){
            int m = Integer.parseInt(br.readLine());

            if(m%2==0){
                out.println(m+ " is an Even number.");
            }else{
                out.println(m+ " is an Odd number.");
            }
        }
        out.flush();
    }

}