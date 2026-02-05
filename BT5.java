import java.util.Scanner;

public class BT5 {
    @SuppressWarnings("ConvertToTryWithResources")
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Nhap ma sach 4 chu so: ");
        int bookCode = sc.nextInt();

        int unitsDigit = bookCode % 10;
        int dozensDigit = (bookCode / 10) % 10;
        int hundreds = (bookCode / 100) % 10;
        int thousands = bookCode / 1000;

        int sumOfFirstThreeNumber = thousands + hundreds + dozensDigit;
        int expectedCheckDigit = sumOfFirstThreeNumber % 10;

        if (expectedCheckDigit == unitsDigit) {
            System.out.println("Ma sach hop le!");
        } else {
            System.out.println("Ma sach khong hop le!");
        }

        sc.close();
    }
}
