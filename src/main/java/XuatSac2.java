import java.util.Scanner;

public class XuatSac2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float v,t;
        System.out.print("Nhập vận tốc (km/h): ");
        v = Float.parseFloat(sc.nextLine());
        System.out.print("Nhập thời gian đi (giờ): ");
        t = Float.parseFloat(sc.nextLine());
        float s =v*t;
        System.out.println("Vận tốc = "+v);
        System.out.println("Thời gian = "+t);
        System.out.println("Quãng đường = "+s);

    }
}
