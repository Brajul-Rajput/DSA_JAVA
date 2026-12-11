package PractiseDays;
//Do numbers ko third variable use karke swap karo.
public class practise_day1_question6 {
    static void main() {
        int a=10,b=20,c;
        System.out.println(a+" "+b);
        c=a+b;
        b=c-b;
        a=c-a;
        System.out.println(a+" "+b);
    }
}
