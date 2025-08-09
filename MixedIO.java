import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class MixedIO {
    public static void main(String args[]) throws IOException {
        int a;
        float b;
        char ch;

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        a = Integer.parseInt(br.readLine());  
        b = Float.parseFloat(br.readLine());  
        ch= br.readLine().charAt(0);   
        System.out.println(a);        
        System.out.println(b); 
        System.out.println(ch);     
        
         // prints both with space
    }
}
