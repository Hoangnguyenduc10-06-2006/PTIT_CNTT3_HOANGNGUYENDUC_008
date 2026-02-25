import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Nhập chuỗi:");
        String input = sc.nextLine();

        if (input == null || input.isEmpty()) {
            System.out.println("Lỗi: Không nhập nội dung");
            return;
        }

        int letterCount = 0;
        int digitCount = 0;
        int specialCount = 0;

        for (int i = 0; i < input.length(); i++) {
            char charectrValue = input.charAt(i);

            if (Character.isLetter(charectrValue)) {
                letterCount++;
            } else if (Character.isDigit(charectrValue)) {
                digitCount++;
            } else {
                specialCount++;
            }
        }

        System.out.println("Số chữ cái: " + letterCount);
        System.out.println("Số chữ số: " + digitCount);
        System.out.println("Ký tự đặc biệt: " + specialCount);
    }
}


