package sec05._static;

public class CalcExam_01 {
	int a = 10;

	public static void main(String[] args) {

		//언급 되는 순간
		//static을 모두 로딩함(처리함)
		double p = Calc.pi;//static은 이텔릭체로 구분됨(알 수 있음)
		
		Calc c1 = new Calc();
		Calc c2 = new Calc();
		
		c1.color ="하늘색";
		c2.color ="핑크색";
		
		System.out.println(c1.color);
		System.out.println(c2.color);
		
		//pi는 객체(c1, c2) 소유가 아니라
//		Calc 클래스 하나만의 값이기 때문
		//Calc.pi = 3.141592653;
		System.out.println(c1.pi);
		c1.pi = 3.141592653;
		System.out.println(c2.pi);
		
		System.out.println(Math.PI);
		
		Calc.test();
		
		eat();
		//static에서는 static만 사용 가능
		//this는 new가 된 나 즉, 인스턴스를 뜻하므로
		//new 이전에는 사용 할 수 있는 static에서는 못씀
		c2.test();//위에서 new 선언함
	}
	static void eat() {//static 붙이면 이제 사용 가능
		System.out.println("먹는다");
	}

}
