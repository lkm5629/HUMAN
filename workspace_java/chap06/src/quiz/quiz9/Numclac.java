package quiz.quiz9;

public class Numclac {

	 // 문제9
    // 조금 더 진짜같은 계산기
    // 유일한 메소드 calc
    //   전달인자 3개
    //   값1, 연산자, 값2
    // 예: (3, "-", 5)
    // 결과를 return
    
    // 문제9-1
    // 계산했던 로그Log(히스토리, 기록) 확인하는 메소드 추가
    
	int result = 0;
	
	//메소드 선언
	//전달인자: 값1, 연산자, 값2
	void calc(int a,String op ,int b) {
//		System.out.println(a+op+b);
		if(op.equals("+")) {
			result = a+b;
			System.out.println(result);
		}else if(op.equals("-")) {
			result = a-b;
			System.out.println(result);
		}else if(op.equals("/")) {
			result = a/b;
			System.out.println(result);
		}else if(op.equals("%")) {
			result = a%b;
			System.out.println(result);
		}
		
		
		
	}
	
}
