package basic.course.lesson3;

public class MainApp {
    public static void main(String[] args) {
        int data = 25;
        selectColor(data);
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
}