import java.io.*;
import java.util.*;

public class A24{
    public static void main(String[]args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out);

        StringTokenizer st =  new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        long k = Long.parseLong(st.nextToken());

        long [] arr = new long[n];

        StringTokenizer st2 =  new StringTokenizer(br.readLine());
        for(int i=0; i<n; i++){
            arr[i] = Long.parseLong(st2.nextToken());
        } 


        int left = 0;
        long sum = 0;
        int maxLen = 0;

        for (int right = 0; right < n; right++) {
            sum += arr[right];             

            while (sum > k) {              
                sum -= arr[left];
                left++;
            }

            int currentLen = right - left + 1;
            if (currentLen > maxLen) {
                maxLen = currentLen;
            }
        }

        out.println(maxLen);
        out.flush();

    }
}