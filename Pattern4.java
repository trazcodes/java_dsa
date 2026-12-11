//Floyd's Triangle

public class Pattern4 {
    public static void main(String args[]){
        int number = 1;
        int n=4;
        for (int i=0;i<=n;i++){
            for (int j = 0;j<=i;j++){
                System.out.print(number);
                ++number;
            }
            System.out.println();
        }
    }
}
