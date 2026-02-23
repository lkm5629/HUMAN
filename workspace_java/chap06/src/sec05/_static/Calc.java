package sec05._static;

import java.util.Scanner;

public class Calc {

	String color;
	//어차피 변수이긴 함
	//정적멤버, 공용변수, 클래스 변수
	
	//static new<< 쓰지 않아도 사용 가능 한 것
	static double pi = 3.14;

	int  max_int = Integer.MAX_VALUE;
	
	static int price;
	{
		System.out.println("필드에 있는 실행 블럭");
	}
	static{
		System.out.println("필드에 있는 static 실행 블럭");
//		Scanner s = new Scanner(System.in);
//		price = s.nextInt()+10;
	}
	//이게 안됨
	Calc(){
		
		System.out.println("Calc 생성자 실행");
	}
	
	static void test() {//new 안 해도 사용 가능 한 메서드
		System.out.println("잘 된다");
	}
}
