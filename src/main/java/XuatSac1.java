import java.util.Scanner;

public class XuatSac1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double weight,height;
        System.out.print("Nhập cân nặng (kg): ");
        weight = Double.parseDouble(sc.nextLine());
        System.out.print("Nhập chiều cao (m): ");
        height = Double.parseDouble(sc.nextLine());
        double bmi = weight/(Math.pow(height,2));
        System.out.println("Cân nặng = " + weight + " (kg)");
        System.out.println("Chiều cao = " + height + " (m)");
        System.out.println("BMI = " + bmi);
    }
}
