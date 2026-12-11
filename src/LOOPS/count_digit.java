package LOOPS;

public class count_digit {
    static void main() {
        int num=3423;
        int count=0;
        while(num!=0){
             num=num/10;
             count++;
        }
        System.out.println(count);
    }
}
