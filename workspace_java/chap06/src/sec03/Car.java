package sec03;

public class Car {

//	Car(){//new가 될때 실행
//		System.out.println("car 생성자 실행");
//	}
	//생성자를 생략한 경우
	//즉, 생성자가 하나도 없는 경우
	//기본 생성자가 자동 완성 됨
	//반대로 생성자가 있으면 기본 생성자는 안 만들어짐
//	Car(){//기본 생성자
//		
//	}
	//String brand = "KIA";
	String brand;
//	Car(){
//		//보통 생성자는
//		//필드 값을 초기화 하는데 많이 사용됨
//		brand = "KIA";
//	}
//	Car(String b){//이건 메소드, 이 경우는 기본 생성자 생성 안됨
//		brand = b;
//	}
//	Car(){
//		int b = 5/0;//에러
//	}
	String model;
	int maxSpeed;
	Car(String b, String m, int ms){
		brand = b;
		model = m;
		maxSpeed = ms;
	}
	//생성자 오버로딩 가능
	// 같은 이름의 함수(메서드)를 여러 개 정의하되,
//	매개변수(개수, 타입, 순서)를 다르게 만들어 사용하는 것
	Car(){
//		brand = "현대";
//		model = "그랜저";
//		maxSpeed = 240;
		
		this("현대","그랜저",240);//다른 오버로딩 된 생성자 호출
		//무조건 첫 번째 줄에서 호출 해야 함(가장 먼저 실행 되어야 함)
		//위 코드랑 같은 것
	}
}
