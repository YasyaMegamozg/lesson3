package basic.course.lesson3;

public class MainApp {
    public static void main(String[] args) {
        int a=-1;
        int b=-7;
        int c=7;
        checkSign(a,b,c);
    }

    public static void checkSign(int a, int b, int c) {
        int sum=a+b+c;
        if (sum >=0){
            System.out.println("Сумма положительная");
        } else {
            System.out.println("сумма отрицательная");
        }
    }
}