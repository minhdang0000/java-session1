import java.util.Scanner;

public class Kha2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int firstNumber,secondNumber;
        System.out.print("First number: ");
        firstNumber = Integer.parseInt(sc.nextLine());
        System.out.print("Second number: ");
        secondNumber = Integer.parseInt(sc.nextLine());
        System.out.println("First number = " + firstNumber);
        System.out.println("Second number = " + secondNumber);
        int tong = firstNumber + secondNumber;
        int hieu = firstNumber - secondNumber;
        int tich = firstNumber * secondNumber;
        int thuong = firstNumber / secondNumber;
        int phanDu = firstNumber % secondNumber;
        System.out.println("Tong = " + tong);
        System.out.println("Hieu = " + hieu);
        System.out.println("Tich = " +  tich);
        System.out.println("Thuong = " +  thuong);
        System.out.println("PhanDu = " +  phanDu);
    }
}
