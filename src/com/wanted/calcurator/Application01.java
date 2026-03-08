package com.wanted.calcurator;

import java.util.Scanner;

public class Application01 {

    public static void main(String[] args) {

        /* comment. 문서화
            - 사용자한테 두 숫자를 입력 받아 계산기 프로그램을 제작한다.
            - 계산기에는 +, -, *, / 기능 즉, 사칙연산을 구현한다.
         */

        /* comment. 계획
            - 사용자한테 정수를 입력받으니 Scanner 객체를 이용
            - 또한 switch문을 사용해 case를 따로따로 구분할 예정
            - 메소드보다는 메인 코드 블럭에서 구성할 예정
         */

        // 스캐너 객체 생성
        Scanner sc = new Scanner(System.in);

        // 첫 번째 정수 값 입력
        System.out.println("첫 번째 정수를 입력해주세요 : ");
        int first = sc.nextInt();
        sc.nextLine();

        // 두 번째 정수 값 입력
        System.out.println("두 번째 정수를 입력해주세요 : ");
        int second = sc.nextInt();
        sc.nextLine();

        // 사칙연산할 기호 선택
        System.out.println("사칙연산 부호를 골라주세요 (+, -, *, /) : ");
        String option = sc.nextLine();


        // 현재 선택한 숫자 공지하기
        System.out.println("현재 대입하신 숫자는 " + first + " 와(과) " + second + " 입니다!");

        // switch 문을 사용해 계산기 작성하기

        switch (option) {
            case "+" -> {
                // 더하기
                int hap = first + second;
                System.out.println("더하기 계산 결과 : " + hap);

                // 빼기
            }
            case "-" -> {
                int min = first - second;
                System.out.println("빼기 계산 결과 : " + min);

                // 곱하기
            }
            case "*" -> {
                int mul = first * second;
                System.out.println("곱하기 계산 결과 : " + mul);

                // 나누기
            }
            case "/" -> {
                int sli = first / second;
                System.out.println("나누기 계산 결과 : " + sli);

                // 그 외의 기타 상황
            }
            default -> System.out.println("올바른 기호를 입력하지 않았습니다. 다시 입력해주십시오!");
        }


    }

}
