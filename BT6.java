import java.util.Scanner;

public class BT6 {
    @SuppressWarnings("ConvertToTryWithResources")
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap so thu tu cua sach trong he thong: ");
        int stt = sc.nextInt();

        int ke = (stt - 1) / 25 + 1;

        int viTri = (stt - 1) % 25 + 1;

        String khuVuc = (ke >= 1 && ke <= 10) ? "Khu Can (Gan Cua)" : "Khu Vien";

        System.out.println("\n--- THONG TIN DINH VI SACH ---");
        System.out.println("Sach So: " + stt);
        System.out.println("Dia Chi: Ke " + ke + " - Vi Tri " + viTri);
        System.out.println("Phan Khu: " + khuVuc);

        sc.close();
    }
}
