package sec04.method02;

public class Calc {
	
	//메소드 선언
	void powerOn() {
		int a;
		a = 10;
		
		System.out.println("전원을 켭니다.");
	}
	//plus 매소드 만든 것임
		int plus(int x, int y) {//int x, int y 매개 변수들
		System.out.println("x"+x);
		System.out.println("y"+y);
		
		int result = x+y;
		return result;
	}
		/*
		 * javadoc 주석
		 * 두 정수를 입력 받아서
		 * 나누기한 결과를x/y
		 * double로 돌려주는 메소드
		 * 단, y가 0일때는 "0으로 나눌 수 없다"고 출력하고
		 * 					0을 돌려줌
		 * 
		 * 메소드명: divide
		 * 전달인자: int x, int y
		 * 리턴타입: double
		 * 
		 * @pqram int x, int y
		 * @rerturn duble
		 * @author 이메일 주소
		 */
}
