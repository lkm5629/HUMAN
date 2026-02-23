package chap02;

import java.util.Scanner;

public class KeyCodeExam {

	public static void main(String[] args) {
		
		System.out.println(1);
		System.out.println(2);
		
		System.out.print(3);
		System.out.print(4);
		System.out.println(5); //3~5까지 같은 행에서 나옴
		//그 다음 행부터 엔터
		System.out.println(); //<br>과 같음 엔터
		System.out.println(6);
		
		String name = "김민주";
		int age = 20;
		//,가 " 앞으로 들어감
		System.out.println("이름: " + name +", 나이: "+ age);
		
		System.out.println("------------------------");
		
		int keyCode; //선언
		
		//Scanner 연습하기 위한 주석 처리
//		try {
//			System.out.println("입력하시오 >>");
//			keyCode = System.in.read();
//			System.out.println("keyCode: "+ keyCode);
//		} catch (IOException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
		
		/*
		 * 이클립스 단축키
		 * 오류 해결(import)(Scanner 사용시): 컨+시+o 
		 * 한줄 지우기: 컨+d
		 * 한줄 복사: 컨+alt+방향키
		 * 주석: 컨+/
		 * 한줄 이동: alt+위아래 방향키
		 * 자동 정렬: 컨+시+f
		 * 
		 */
		Scanner scanner = new Scanner(System.in); //스캐너는 이 줄을 쓰고 써야함
//		//엔터까지의 모든 글씨
//		String inputDate = scanner.nextLine();
//		System.out.println("inputDate: " + inputDate);
//		
//		inputDate = scanner.next();
//		System.out.println("inputDate: "+inputDate);
		
		//문제1
		//나이를 입력하고 +1해서 출력(문자를 숫자로 바꾸는 방식 사용)
		System.out.print("나이를 입력하세요. >>");
		String age26 = scanner.nextLine();
		int age27 = Integer.parseInt(age26);
		System.out.println(age27+1+"입니다.");
		
//		int age26 = scanner.nextInt();
		
		
		
	}

}
