package chap03;

import java.util.Scanner;

public class Bb {

	public static void main(String[] args) {
//		int score = 93;//score 선언 -> 93 덮어쓰기
//		if(score>=90){ //score가 90보다 크거나 같은 경우 if문 실행
//			System.out.println("점수가 90보다 큽니다.");
//			System.out.println("등급은 A입니다.");
//			
//		}//반대로 작은 경우는 아래의 if문 실행
//		if(score<90)
//		System.out.println("점수가 90보다 작습니다.");
//		System.out.println("등급은 B입니다.");
//		
//		
//		System.out.println("-----------------------");
//		
//		int score1 = 85;
//		
//		if(score>90) {
//			System.out.println("점수가 90보다 큽니다.");
//			System.out.println("등급은 A입니다.");
//			
//		}else {//score가 <90인 경우
//		System.out.println("점수가 90보다 작습니다");
//		System.out.println("등급은 B입니다");
//		}
//		System.out.println("-----------------------");
//		int score3 = 75;
//
//		if(score3 >= 90) {
//			
//		    System.out.println("점수가 90 이상입니다.");
//		    System.out.println("등급은 A입니다.");
//		}else if(score3 >= 80) {
//		    System.out.println("점수가 80~89입니다.");
//		    System.out.println("등급은 B입니다.");
//		}else if(score3 >= 70) {
//		    System.out.println("점수가 70~79입니다.");
//		    System.out.println("등급은 C입니다.");
//		}else if(score3 >= 60) {
//		    System.out.println("점수가 60~69입니다.");
//		    System.out.println("등급은 D입니다.");
//		}else {
//		    System.out.println("점수가 60 미만입니다.");
//		    System.out.println("등급은 F입니다.");
//		}
//
//		System.out.println("-----------------------");
//			
//		int num = (int)(Math.random()*6);//주사위 번호 하나 뽑기
//		
//		if(num==1) {
//			System.out.println("1번이 나왔습니다.");
//			
//		}else if(num==2){ //else if 뒤에는 ; 안 붙임
//			System.out.println("2번이 나왔습니다.");
//		}else if(num==3){
//			System.out.println("3번이 나왔습니다.");
//		}else if(num==4){
//			System.out.println("4번이 나왔습니다.");
//		}else if(num==5)
//		{
//			System.out.println(num==6);
//		}else {
//			System.out.println("6번이 나왔습니다.");
//		}
//		
//		int sum = 0;
//		for(int i=1; i<=100; i++) {
//			sum=sum+i;
//		//int i 선언 후 1 덮어쓰기 -> i가 100보다 작거나 같으면
//		//i++ 해줌 i에 +1씩 해주기
//		}
//		System.out.println("1~100까지의 합: "+sum);
		
        // 문제1
        // 은행 ATM 만들기
        // 1-1 : 책 184p. 처럼 만들기
        // 1-2
        //        예금 : 음수 불가
        //        출금 : 음수 불가 + 잔고초과 불가
        //        메뉴 외 선택 불가
		
//		boolean run = true;
//		int balance = 0;
//		int m1 = 10000;
//		
//		Scanner scanner = new Scanner(System.in);
//        
//		
//		while(run) {
//			
//			System.out.println("--------------------------------------");
//			System.out.println("1. 예금 | 2. 출금 | 3. 잔고 | 4. 종료");
//			System.out.println("--------------------------------------");
//	        System.out.print("선택> ");
//	        int input = scanner.nextInt();//int 선언은 출력문 아래에
//	        
//	        if(input == 1) {//선택 한 것 출력 이후 input1에서 음수X
//        		System.out.print("예금액> ");
//	        	int input1 = scanner.nextInt();
//	        	if(input1 <= 0) {
//	        		System.out.print("잘못 입력하셨습니다.");
//	        	}
//			}else if(input == 2) {//input이 m1보다 같거나 적게 출금
//	        	System.out.print("출금액> ");
//	        	int input1 = scanner.nextInt();
//	        	if(input1 > m1) {
//	        		System.out.println("잔액이 부족합니다.");
//	        	}
//			}else if(input == 3) {
//	        	System.out.println("잔고> "+m1+"원");
//			}else if(input == 4) {
//	        	System.out.println("프로그램을 종료 합니다. ");
//	        	break;
//			}
  
		// 문제4
		// {3, 4, 7, 5, 1, 4, 6}
		// 4-1. 배열에서 홀수의 개수 구하기
		// 4-2. 4보다 큰 수의 개수 구하기
		int[] num1 = new int[] {3, 4, 7, 5, 1, 4, 6};//선언 및 할당
		int count = 0;//개수 카운드 변수 선언
		//0, 1, 2, 3, 4, 5, 6(q4 자체, 여기서도 홀수 4개)
		for(int q4 = 0; q4 < num1.length; q4++) {//0~num1.length까지 +1씩
			if(num1[q4]%2 != 0) {//할당 값 자체가 홀수일 때
				count = count+1;//if문 실행 횟수 = 홀수 개수
				System.out.println("num1 홀수 개수: "+count);
			}else if(num1[q4] > 4) {//인덱스 1과 인덱스 5보다 큰 것, 예상 3
				count = count+1;
				System.out.println("num1 4보다 큰 수의 개수: "+count);
			}
		}
		
	}

}
