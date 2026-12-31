package Arrays;

import java.util.Scanner;

public class max_array {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of arrays : ");
        int size=sc.nextInt();
        System.out.println("enter the element of arrays : ");
        int arr[]=new int[size];
        int max=arr[0];

        for(int i=0;i< arr.length;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i< arr.length;i++){
            if(max<arr[i])
                max=arr[i];
        }
        System.out.println(max);
    }
}
