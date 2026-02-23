package sec04.method02;

public class Divide {

//	//메소드 선언
//	void num() {
//		
//	}
	
	//메소드 만들기, 리턴 타입 double
	double divide(int x, int y) {
		System.out.println("x: "+x);
		System.out.println("y: "+y);
		
		if(y == 0) {
			System.out.println("0으로 나눌 수 없다.");
			return 0;//0 반환하기 return은 double처럼 태그라 = 안 붙임
			//y가 0이면 이니까 나눌 필요가 없음
		}else {
			double result =(double)x/y;//int로 잘린 부분에 .0만 붙었음, 강제형변환?
			return result;
		}
		
	}
}
