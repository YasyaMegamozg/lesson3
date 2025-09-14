package basic.course.lesson3;


public class MainApp {
    public static void main(String[] args) {
        greetings();
        checkSign(6,5,8);
        selectColor(25);
        compareNumbers(7,8);
        addOrSubstractAndPrint(5,6,true);
    }

    public static void greetings() {
        System.out.println("Hello\nWorld\nfrom\nJava");
    }
    public static void checkSign(int a, int b, int c) {
        int sum=a+b+c;
        if (sum >=0){
            System.out.println("Сумма положительная");
        } else {
            System.out.println("сумма отрицательная");
        }
    }

    public static void selectColor(int data) {
        if (data <=10){
            System.out.println("красный");
        }
        if (data>10 && data<=20){
            System.out.println("желтый");
        }
        if (data >20){
            System.out.println("зеленый");
        }
    }

    public static void compareNumbers(int a, int b) {
        if (a>=b){
            System.out.println("a>=b");
        }else {
            System.out.println("a<b");
        }
    }

    public static void addOrSubstractAndPrint(int initValue, int delta, boolean increment) {
        if (increment ==true){
            System.out.println(initValue+delta);
        }else{
            System.out.println(initValue-delta);
        }
    }

}