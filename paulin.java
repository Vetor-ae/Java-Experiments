import java.util.Scanner;
class Main {
    int x = 34;
}
public class paulin {
    int age = 83;

    static void meusCarros(){
        String[] cars = {"Civic", "Astra", "Palio", "Corsa", "Logan"};
        for (String car:cars){
            System.out.print(car + " ");
            }
    }

    static void ramdonsPows(){
        int num = (int)(Math.random() * 101);
        int i = 0;
        do { 
            System.out.println(num + "**2 = " + (int) Math.pow(num, 2));
            num = (int)(Math.random() * 101);
            i++;
        } while (i<=10);
    }

    public static int soma(int i){
        if (i > 0){
            return i + soma(i - 1);
        }
        else{
            return 0;
        }
    }
    public static void main(String[] args) {
        Main MyObj1 = new Main();
        System.out.println(MyObj1.x);
        Scanner scan = new Scanner(System.in);
        meusCarros();
        int result = soma(10);
        System.out.println(result);
        System.out.println("Write your name: ");
        String name = scan.nextLine();
        System.out.println("Hello "+name);
        scan.close();
    }
}