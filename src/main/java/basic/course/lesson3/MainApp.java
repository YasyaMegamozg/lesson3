package basic.course.lesson3;

public class MainApp {
    public static void main(String[] args) {
        compareNumbers(7,8);
    }

    public static void compareNumbers(int a, int b) {
       if (a>=b){
           System.out.println("a>=b");
       }else {
           System.out.println("a<b");
       }
    }
}