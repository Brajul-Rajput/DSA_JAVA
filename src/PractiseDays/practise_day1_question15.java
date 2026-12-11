package PractiseDays;
//Ek program banao jo total marks aur percentage calculate kare.
public class practise_day1_question15 {
    static void main() {
        double hindi=40,eng=45,maths=44,sci=36,comp=32,total;
        total=hindi+eng+maths+sci+comp;

        System.out.println("optimize marks "+total);
        double per=(total/250)*100;
        System.out.println("percentage is "+per);
    }
}
