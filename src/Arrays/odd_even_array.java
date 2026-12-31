package Arrays;

import java.util.Scanner;

public class odd_even_array {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of arrays : ");
        int size=sc.nextInt();
        System.out.println("enter the element of the arrays : ");
        int arr[]=new int [size];
        for(int i=0;i< arr.length;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i< arr.length;i++){
            if(arr[i]%2==0){
                System.out.print(arr[i]+10+" ");
            }
            else{
                System.out.print(arr[i]*2+" ");
            }
        }
    }
}
