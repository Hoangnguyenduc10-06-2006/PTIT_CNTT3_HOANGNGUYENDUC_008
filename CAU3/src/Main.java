import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(" mời bạn nhật vào kích thước của mảng: ");

        int lengArray = Integer.parseInt(sc.nextLine());
        if (lengArray > 0 && lengArray < 100) {
            int[] arrayNumber = new int[lengArray];
            System.out.println("mời bạn gán giá trị hco phần tử");
        for (int i=0;i<lengArray;i++){
            System.out.printf("arrayNumber[%d]=",i);
            int numberValue =Integer.parseInt(sc.nextLine());
            arrayNumber[i]=numberValue;
        }
            System.out.println("mảng hiện tại:");
            for (int i=0;i<lengArray;i++){
                System.out.print(arrayNumber[i]);
            }

            System.out.println("\n mời bạn nhập vào tổng 2 số cần tìm: ");
            int totalNumber =Integer.parseInt(sc.nextLine());
            boolean check =false ;
            for (int i =0 ;i<lengArray;i++){
                for (int j = i+1;j<lengArray;j++){
                    if (arrayNumber[i]+arrayNumber[j] ==totalNumber ){
                        System.out.println("cặp tìm được: "+arrayNumber[i]+" và "+arrayNumber[j]);
                        check =true;
                        return;
                    }
                }
            }

            if (!check){
                System.out.println("Không tồn tại cặp nào");
            }
        } else {
            System.err.println("nhập số kích thước mảng không hợp lệ!!!");
        }
    }
    }