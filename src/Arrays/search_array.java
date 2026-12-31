package Arrays;

import java.util.Scanner;

public class search_array {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of arrays : ");
        int size=sc.nextInt();
        System.out.println("enter the arrays element : ");
        int arr[]=new int[size];

        for(int i=0;i< arr.length;i++){
            arr[i]= sc.nextInt();
        }
        System.out.println("enter the target element : ");
        int target=sc.nextInt();

        for(int i=0;i< arr.length;i++){
            if(arr[i]==target){
                System.out.println("elemnet present position : "+i);
            }
            else{
                System.out.println("element not present");
            }
        }
    }
}
