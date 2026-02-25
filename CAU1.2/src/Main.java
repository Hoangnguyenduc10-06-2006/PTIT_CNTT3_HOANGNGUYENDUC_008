import java.util.Scanner;


public class Main {

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Nhập chuỗi: ");
            String input = sc.nextLine();

            if (input == null || input.isEmpty()) {
                System.err.println("Lỗi: Không nhập nội dung");
                return;
            }

            boolean checkPalindrome = true;
            int lengthString = input.length();

            for (int i = 0; i < lengthString / 2; i++) {
                if (input.charAt(i) != input.charAt(lengthString - 1 - i)) {
                    checkPalindrome = false;
                    break;
                }
            }

            if (checkPalindrome) {
                System.out.println("Chuoi doi xung");
            } else {
                System.out.println("Chuoi khong doi xung");
            }
        }
    }
