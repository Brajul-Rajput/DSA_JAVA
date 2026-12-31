package Arrays;

import java.util.Scanner;

public class inputoutput {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of array : ");
        int size=sc.nextInt();
        int arr[]=new int[size];

        System.out.println("enter the array element : ");
        for(int i=0;i< arr.length;i++){
            arr[i]=sc.nextInt();
        }
        for (int j : arr) {
            System.out.print(j + " ");
        }
        sc.close();
    }
}
