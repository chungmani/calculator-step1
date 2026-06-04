package com.example.calculator;

import java.util.Scanner;

public class Calculator {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String exit = "no";
        // 종료할때까지 반복
        while (!(exit.equals("exit"))) {
            // num1, num2 초기화
            int num1 = 0;
            int num2 = 0;

            // num1, num2, 사칙연산 입력받기
            System.out.print("첫번째 숫자를 입력하세요: ");
            num1 = sc.nextInt();
            sc.nextLine(); // 엔터입력 방지

            System.out.print("사칙연산 기호를 입력하세요(+, -, *, /): ");
            String cal = sc.nextLine();

            System.out.print("두번째 숫자를 입력하세요: ");
            num2 = sc.nextInt();
            sc.nextLine(); // 엔터 입력 방지

            // 연산 후 결과 출력하기
            switch (cal) {
                case "+" :
                    int plus = num1 + num2;
                    System.out.println("결과: " + plus);
                    break;

                case "-":
                    int minus = num1 - num2;
                    System.out.println("결과: " + minus);
                    break;

                case "*":
                    int multiply = num1 * num2;
                    System.out.println("결과: " + multiply);
                    break;

                case "/":
                    if (num2 == 0){
                        System.out.println("나눗셈에서는 분모에 0이 올 수 없습니다.");
                        break;
                    } else {
                        int divide = num1 / num2;
                        System.out.println("결과: " + divide);
                        break;
                    }
                default:
                    System.out.println("정확한 사칙연산을 입력해주세요 (+, -, *, /)");
            }

            System.out.print("더 계산하실건가요? (exit 입력시 종료): ");
            exit = sc.nextLine();
        }
    }
}
