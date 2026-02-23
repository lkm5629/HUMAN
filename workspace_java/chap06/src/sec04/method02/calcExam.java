package sec04.method02;

public class calcExam {

	public static void main(String[] args) {

		Calc calc = new Calc();
		calc.powerOn();//다른 파일에 있는 메소드를 지금 이 파일에서 실행 시켰음
		
		int a = calc.plus(5, 7);
		System.out.println("a: "+a);
		
		//호출할 때 이름과 전달인자를 꼭 맞춰야 실행됨
//		calc.plus();
		
		int i = 4;
		a = calc.plus(i, 8);
		
	}

}
