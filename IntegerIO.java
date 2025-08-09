import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class IntegerIO {
    public static void main(String args[]) throws IOException {
        int a;
        Integer b;

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        a = Integer.parseInt(br.readLine());  // Read as primitive int
        b = Integer.parseInt(br.readLine());  // Read as Integer object (autoboxing)

        System.out.println(a);        // prints the int
        System.out.println(b);        // prints the Integer (auto unboxing also works)
        System.out.println(a + " " + b); // prints both with space
    }
}
