import java.util.Scanner;

public class Kha1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ban kinh: ");
        double r = Double.parseDouble(sc.nextLine());
        double area = Math.PI * Math.pow(r, 2);
        System.out.println("Dien tich la: " + area);
    }
}
