import java.util.Scanner;

public class Gioi2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float width,height;
        System.out.print("width = ");
        width = Float.parseFloat(sc.nextLine());
        System.out.print("height = ");
        height = Float.parseFloat(sc.nextLine());
        float area = width*height;
        float perimeter = 2*(width+height);
        System.out.println("Dien tich: "+area);
        System.out.println("Chu vi: "+perimeter);
    }
}
