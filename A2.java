import java.io.*;
import java.util.*;


public class A2{
    public static void main (String [] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out);

        int n = Integer.parseInt(br.readLine().trim());

        for(int i=0; i<n; i++){
            String line = br.readLine().trim();
            String exp = line.substring("calculate ".length()).trim();
            StringTokenizer st = new StringTokenizer(exp);

            long a = Long.parseLong(st.nextToken());
            String op = st.nextToken();
            long b = Long.parseLong(st.nextToken());

            switch (op) {
                case "+":
                    out.println(a + b);
                    break;
                case "-":
                    out.println(a - b);
                    break;
                case "*":
                    out.println(a * b);
                    break;
                case "/":
                    out.printf("%.10f%n", (double) a / b);
                    break;
                case "%":
                    out.println(a % b);
                    break;
                case "&":
                    out.println(a & b);
                    break;
                case "|":
                    out.println(a | b);
                    break;
                case "^":
                    out.println(a ^ b);
                    break;
                case "<<":
                case "\u226A":
                    out.println(a << b);
                    break;
                case ">>":
                case "\u226B":
                    out.println(a >> b);
                    break;
            }
        }

        out.flush();
            
    }

}