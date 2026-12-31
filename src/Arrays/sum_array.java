package Arrays;

import java.util.Scanner;

public class sum_array {
    static void main() {
        Scanner sc=new Scanner (System.in);
        System.out.println("enter the size of arrays : ");
        int size=sc.nextInt();
        int sum=0;
        System.out.println("enter the element of arrays : ");
        int arr[]=new int[size];
        for(int i=0;i< arr.length;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i< arr.length;i++){
            sum=sum+arr[i];
        }
        System.out.println("sum is : "+sum);
    }
}
