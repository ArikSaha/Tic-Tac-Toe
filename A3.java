import java.io.*;


public class A3{
    public static void main (String [] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out);

        long M = Long.parseLong(br.readLine());

        for(long i=0; i<M; i++){
            long N = Long.parseLong(br.readLine());
            long sum = N%2==0 ? (N/2)*(N+1) : N*((N+1)/2);
            out.println(sum);
        }
        out.flush();
    }
}