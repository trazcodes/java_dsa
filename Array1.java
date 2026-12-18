import java.util.Scanner;

public class Array1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Size of the array: ");
        int size = sc.nextInt();
        System.out.print("Number to be searched: ");
        int findNum = sc.nextInt();

        int arr[] = new int[size];
        for(int i=0;i<size;i++){
            arr[i]= sc.nextInt(); 
        }
         for(int i=0;i<size;i++){
            if(arr[i]==findNum){
                System.out.print("Found the number in index: " + i);

            } else{
                System.out.print("Not Found");
            }
        }
        sc.close();

    }
    
}
