import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Nhập số lượng phần tử n: ");
            int n = Integer.parseInt(sc.nextLine());

            if (n <= 0 || n >= 100) {
                System.out.println("Số lượng phần tử không hợp lệ");
                return;
            }

            int[] arr = new int[n];

            System.out.println("Nhập các phần tử:");
            for (int i = 0; i < n; i++) {
                arr[i] = Integer.parseInt(sc.nextLine());
            }

            int maxCount = 0;
            int numberMaxCount = arr[0];

            for (int i = 0; i < n; i++) {
                int count = 0;

                for (int j = 0; j < n; j++) {
                    if (arr[i] == arr[j]) {
                        count++;
                    }
                }

                if (count > maxCount) {
                    maxCount = count;
                    numberMaxCount = arr[i];
                }
            }

            System.out.println("Số xuất hiện nhiều nhất: " + numberMaxCount);
            System.out.println("Số lần xuất hiện: " + maxCount);
        }

    }


