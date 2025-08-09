import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class FloatIO {
    public static void main(String args[]) throws IOException {
        float a;
        Float b;

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        a = Float.parseFloat(br.readLine());  // Read as primitive float
        b = Float.parseFloat(br.readLine());  // Read as Float object (autoboxing)

        System.out.printf("%.4f",a);        // prints the float
        System.out.printf("%.4f",b);        // prints the Float (auto unboxing also works)
        System.out.printf("%.4f %.4f\n", a, b); // prints both with space
    }
}
