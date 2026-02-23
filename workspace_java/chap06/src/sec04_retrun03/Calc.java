package sec04_retrun03;

public class Calc {

	//두 int를 받아서
	//더한 결과를 int로 돌려주는 메소드
	int plus(int a, int b) {//내가 나를 부를 수는 있지만 조건문 없이는 오류가 남
		return a+b;
	}
	
	//두 int를 받아서
	//평균을 double로 돌려주는 메소드
	double avg (int x, int y) {
//		int sum = x+y;
		int sum = plus(x, y);//위에 만든 더하기 메소드 활용 해본 것!
		double result = (double)sum/2;
		return result;
	}
	
	void execute(int j1, int j2) {
		double result = avg(j1, j2);//위에 만든 평균 메소드 활용 해본 것!
		System.out.println(j1+","+j2+"의 평균은 "+result);
	}
}
