import java.util.Scanner;

public class Gioi1 {
    public static void main(String[] args) {
        int a,b,c,d;
        Scanner sc = new Scanner(System.in);
        System.out.print("a = ");
        a = Integer.parseInt(sc.nextLine());
        System.out.print("b = ");
        b = Integer.parseInt(sc.nextLine());
        System.out.print("c = ");
        c = Integer.parseInt(sc.nextLine());
        System.out.print("d = ");
        d = Integer.parseInt(sc.nextLine());
        int tuSo = a*d+b*c;
        int mauSo = b*d;
        System.out.println("Tong cua 2 phan so " + a +"/" + b + "+" + c + "/" + d + " = " + tuSo + "/" + mauSo);
    }
}
