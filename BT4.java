import java.util.Scanner;
public class BT4 {
    @SuppressWarnings("ConvertToTryWithResources")
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap gia sach (USD - kieu double): ");
        double usdPrice = sc.nextDouble();

        System.out.print("Nhap ty gia USD/VND (kieu float): ");
        float rate = sc.nextFloat();

        double vndExact = usdPrice * rate;
        long vndRounded = (long) vndExact;

        System.out.println("Gia chinh xac (double): " + vndExact);
        System.out.println("Gia lam tron de thanh toan (long): " + vndRounded);

        sc.close();
    }
}
