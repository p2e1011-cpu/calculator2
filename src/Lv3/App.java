package Lv3;

import Lv2.Calculator;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArithmeticCalculator calculator = new ArithmeticCalculator();
        String exit = "";

        while (!exit.equals("exit")) {
            // 양의 정수 (0을 포함)
            System.out.println("첫 번째 숫자를 입력하세요: ");
            String input1 = sc.next();
            Number num1 = input1.contains(".") ? Double.parseDouble(input1) : Integer.parseInt(input1);

            System.out.println("두 번째 숫자를 입력하세요: ");
            String input2 = sc.next();
            Number num2 = input2.contains(".") ? Double.parseDouble(input2) : Integer.parseInt(input2);

            System.out.println("사칙연산 기호를 입력하세요: ");
            char operator = sc.next().charAt(0);
            OperatorType operatorType = OperatorType.fromChar(operator);

            double result = calculator.calculate(num1, num2, operatorType);
            System.out.println("결과: " + result);

            System.out.println("현재 저장된 결과들: " + calculator.getResults());

            System.out.println("가장 먼저 저장된 결과를 삭제하시겠습니까? (yes), 다음 단계는 아무 값 입력");
            String answer = sc.next();
            if ("yes".equals(answer)) {
                calculator.removeResult();
                System.out.println("가장 먼저 저장된 결과 삭제 후: " + calculator.getResults());
            }

            System.out.println("특정 값보다 큰 결과를 조회하시겠습니까? (yes), 아니면 아무 값 입력: ");
            String query = sc.next();
            if ("yes".equals(query)) {
                System.out.println("기준 값을 입력하세요: ");
                double threshold = sc.nextDouble();
                System.out.println("기준보다 큰 결과들: " + calculator.getResultsGreaterThan(threshold));
            }

            System.out.println("종료를 원하면 exit / 계속하려면 아무 글자 입력");
            exit = sc.next();
        }

        System.out.println("계산기를 종료합니다.");
        sc.close();
    }

}