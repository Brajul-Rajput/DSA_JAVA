package Arrays;

import java.util.Scanner;

public class product_array {

        static void main() {
            Scanner sc=new Scanner (System.in);
            System.out.println("enter the size of arrays : ");
            int size=sc.nextInt();
            int pro=1;
            System.out.println("enter the element of arrays : ");
            int arr[]=new int[size];
            for(int i=0;i< arr.length;i++){
                arr[i]=sc.nextInt();
            }
            for(int i=0;i< arr.length;i++){
                pro=pro*arr[i];
            }
            System.out.println("sum is : "+pro);
        }
    }


