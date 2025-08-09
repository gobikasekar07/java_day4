import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class CharIO {
    public static void main(String args[]) throws IOException {
        char ch;

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Enter a character:");
        ch= br.readLine().charAt(0);
        System.out.println(ch);
        

        
    }
}
