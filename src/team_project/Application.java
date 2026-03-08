package team_project;

import java.util.Scanner;

public class Application {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); //입력을 받기 위해 Scanner 사용

        System.out.println("계산기 실행");

        System.out.println("첫 번째 숫자를 입력하시오 : ");
        int num1 = sc.nextInt(); //정수 숫자 입력 받아 num1에 저장

        System.out.println("+, -, *, /");
        String op = sc.next(); //연산자를 문자열로 입력

        System.out.println("두 번째 숫자를 입력하시오 : ");
        int num2 = sc.nextInt(); //정수 숫자 입력 받아 num2로 저장

        int result = 0; // 결과 변수
        boolean cal = true;

        switch (op) { // 문자열로 swich 가능
            case "+":
                result = num1 + num2;
                break;

            case "-":
                result = num1 - num2;
                break;

            case "*":
                result = num1 * num2;
                break;

            case "/":
                result = num1 / num2;
                break;

            default: //연산자를 다른걸 입력하게 될 경우
                System.out.println("연산자를 다시 입력하시오.");
                cal = false;
        }

        if (cal) { //계산이 맞는 경우
            System.out.println("입력 결과는 : " + result);

        }
    }
}
