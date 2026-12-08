import java.util.Scanner;
public class C4A {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        String result =(n>2 && n%2==0)? "YES": "NO";

        System.out.print(result);

    }
}
