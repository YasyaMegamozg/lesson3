package basic.course.lesson3;

public class MainApp {
    public static void main(String[] args) {
        addOrSubstractAndPrint(5,6,true);

    }

    public static void addOrSubstractAndPrint(int initValue, int delta, boolean increment) {
        if (increment ==true){
            System.out.println(initValue+delta);
        }else{
            System.out.println(initValue-delta);
        }
    }
}