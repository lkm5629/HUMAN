package sec01.override;

public class ComputetExem {

	public static void main(String[] args) {
		//Calc 파일 부분
		Calc calc = new Calc();
		System.out.println(calc.areaCircle(10));
		//Computer 파일 부분
		Computer c = new Computer();
		double result = c.areaCircle(10);
		System.out.println(result);
		//plus() 함수 부분
		System.out.println(c.plus(1, 2));
	}

}
