package sec04.overloading;

public class CalcExam {

	public static void main(String[] args) {

		calc calc = new calc();
		
		calc.plus(1, 1);
		calc.plus(1.5, 1.8);
	
		System.out.println("문자");
		System.out.println(1);
		System.out.println();
		
		calc.plus(1, 1.5);
		calc.plus(5);
		
		calc.fitness("덤벨", 20, 5);
	}

}
