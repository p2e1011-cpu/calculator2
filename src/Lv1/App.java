package Lv1;

import java.sql.SQLOutput;
import java.util.Scanner;

public class App {
    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String exit = "";

        while (!exit.equals("exit")) {

            System.out.println("첫 번째 숫자를 입력하세요.");
            int num1 = sc.nextInt();

            if (num1 < 0) {
                System.out.println("0을 포함한 양의 정수만 입력 가능합니다.");
                return;
            }

            System.out.println("두 번째 숫자를 입력하세요.");
            int num2 = sc.nextInt();

            if (num2 < 0) {
                System.out.println("0을 포함한 양의 정수만 입력 가능합니다.");
                return;
            }

            System.out.println("사칙연산 기호를 입력하세요.");
            char operator = sc.next().charAt(0);

            int result;

            switch(operator) {
                case '+' -> result = num1 + num2;
                case '-' -> result = num1 - num2;
                case '*' -> result = num1 * num2;
                case '/' -> {
                    if (num2 == 0){
                        System.out.println("0으로 나눌 수 없습니다.");
                        return;
                    }
                    result = num1 / num2;
                }
                default -> {
                    System.out.println("사칙연산 기호를 잘못 입력하셨습니다");
                    return;
                }

            }
            System.out.println("결과: " + result);
            System.out.println("종료를 원하시면 exit / 계속 하시려면 아무거나 입력하세요");
            exit = sc.next();
        }


    }


}
