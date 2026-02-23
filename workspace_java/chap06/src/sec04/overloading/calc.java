package sec04.overloading;

public class calc {
	
	int plus(int a, int b) {
		System.out.println("int int 실행");
		return a+b;
	}
	double plus(double a, double b) {//타입이 달라서 변수 명이 같아도 가능함
		System.out.println("double double 실행");
		return a+b;
	}
	//	double plus(double x, double y) {//타입이 달라서 변수 명이 같아도 가능함
	//	System.out.println("double double 실행");
	//	return x+y;
	//}//같은 타입이라서 오버로딩 안됨
	int plus(int x) {
//		return x+x;
		return plus(x, x);//바로 위 코드와 같은 것
	}
	//오늘 운동
	String type;
	int min;
	int set;
	void fitness(String t, int m, int s) {
		type = t;
		min = m;
		set = s;
	}
	void fitness(String t, int m) {
		fitness(t, m, 5);
	}
	void fitness(String t) {
		fitness(t, 3, 5);
	}

	
}
