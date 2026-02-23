package sec04.method02;

import java.util.Scanner;

public class DivideExam {

	public static void main(String[] args) {

		Divide divide = new Divide();
		
		Scanner scan = new Scanner(System.in);
		System.out.print("x 숫자를 입력하세요: ");
		int input = scan.nextInt();//앞에 전달 인자 타입에 맞춰서
		System.out.print("y 숫자를 입력하세요: ");
		int input1 = scan.nextInt();
		
		double k = divide.divide(input, input1);//내가 지정한 변수명
		System.out.println("나누기 한 결과: "+k);
		
		
		
	}

}
