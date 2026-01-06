package chap02;

public class VarExam {

	public static void main(String[] args) {
		
		//변수 선언
		int value;
		
		//변수에 값 넣기 또는 변수에 할당
		value = 5;
//		value에 값을 출력
		System.out.println(value);
		
//		덮어쓰기
		value = 6;
		System.out.println(value);
		
		
		int result;
//		System.out.println(result);
//		result는 value(마지막 값 6) 값의 10 더해주기
		result = value + 10;
//		출력하기
		System.out.println(result);
		
//		선언 동시에 초기화
		int hour = 3;
		int minute = 5;
		
		System.out.println(hour + "시" + minute + "분");
		System.out.println("value: " + value);
		
		int x = 10;
		{
			System.out.println("x: " + x);
			int y= 5;
			{
//			이렇게 중괄호를 쓸땐 오류 안 남
				System.out.println("y: " + y);
			}
		} //x 전부 사용 가능
//		오류남
//		System.out.println("y: " + y);
		
	}

}
