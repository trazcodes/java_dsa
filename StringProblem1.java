import java.util.Scanner;

// Reverse the String

public class StringProblem1 {
    public static void main(String arg[]) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        StringBuilder revStr = new StringBuilder();
        for (int i = str.length() - 1; i >= 0; i--) {
            revStr.append(str.charAt(i));
        }
        System.out.println(revStr);
        sc.close();

    }
}
