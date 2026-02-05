import java.util.*;

public class BT2 {
    @SuppressWarnings("ConvertToTryWithResources")
    
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap so ngay cham tre: ");
        int n = sc.nextInt();
        System.out.println("Nhap so sach muon: ");
        int m = sc.nextInt();

        double fine = n * m * 5000;
        double finalFine = fine;

        if (n > 7 && m >= 3) {
            finalFine = fine * 1.2; 
        }

        boolean lockCard = finalFine > 50000;

        System.out.printf("Tien phat goc: %.2f VND\n", fine);
        System.out.printf("Tien phat sau uu dai: %.2f VND\n", finalFine);
        System.out.println("Khoa the: " + (lockCard ? "Co" : "Khong"));

        sc.close();
    }
}
