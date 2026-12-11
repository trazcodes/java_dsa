public class Pattern3 {
    public static void main(String args[]) {
        int k = 3;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j <4; j++) {
                if (j < k)
                    System.out.print(" ");
                else {
                    
                    System.out.print("*");
                }
                
            }
            --k;
            System.out.println();
        }
    }
}
