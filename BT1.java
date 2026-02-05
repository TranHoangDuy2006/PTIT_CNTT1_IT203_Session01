import java.util.*;

public class BT1 {
    @SuppressWarnings("ConvertToTryWithResources")
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Nhap ma sach: ");
        String bookID = sc.nextLine();

        System.out.println("Nhap ten sach: ");
        String bookName = sc.nextLine();

        System.out.println("Nhap nam xuat ban: ");
        int publishYear = sc.nextInt();

        System.out.println("Nhap gia ban: ");
        double price = sc.nextDouble();

        System.out.println("Sach con trong kho (true/false): ");
        boolean inStock = sc.nextBoolean();

        int age = 2026 - publishYear;

        System.out.println("\n--- PHIEU THONG TIN SACH ---");
        System.out.println("Ten sach: " + bookName.toUpperCase());
        System.out.println("Ma so: " + bookID + " | Tuoi thọ: " + age + " nam");
        System.out.printf("Gia ban: %.2f VNĐ\n", price);
        System.out.println("TTinh trang: " + (inStock ? "CCon sach" : "Da muon"));

        sc.close();
    }
}