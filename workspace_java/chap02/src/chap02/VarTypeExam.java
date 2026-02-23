package chap02;

public class VarTypeExam {

	public static void main(String[] args) {
		
		byte b1;
		b1 = 127;
		System.out.println("b1: " + b1 );
//		b1 = 128; -> 127이 있으므로 에러
		
//		char은 문자이므로 65 = A 나온 것임
		char c1 = 65;
		System.out.println("c1: " + c1);
		
		char c2 = 65 + 2;
		System.out.println("c2: " + c2);
		
		char c3 = 'B';
		System.out.println("c3 - c1: " + (c3 - c1));
		
//		최대 21억까지만 쓸 수 있지만(int 경우) L을 붙여주면 출력 됨
//		, 명시적인 long
		long l1 = 220000000L;
		long l2 = 30;
		System.out.println(l1);
		
		String s1 = "김민주";
		System.out.println("s1: " + s1);
		
//		" 출력하고 싶을 때
		String s2 = "김\"민주";
		System.out.println("s2:" + s2);
		
//		\n = br 태그와 같음, \t = 띄어쓰기, \\ -> \출력
		String s3 = "\\김\t민\n주";
		System.out.println("s3:" + s3);
		
		System.out.println("글씨: " + 3);
//		글씨로 인식하므로 -> 숫자로 인식하려면 () 쳐야함
		System.out.println("글씨: " + 3+2);
		System.out.println("글씨: " + (3+2));
		System.out.println(3+2 + "글씨"); //앞에서 먼저 계산해서
		
		float f1 = 3.14f;
		System.out.println("f1: " + f1);
		double d1 = 3.14;
		System.out.println("d1: " + d1);
		
//		float의 정밀도는 소수점 8자리까지만 출력
		float f2 = 0.1234567890123f;
		System.out.println("f2: " + f2);
		
//		double의 정밀도 소수점 16자리 출신
		double d2 = 0.123456789876543;
		System.out.println("d2: " + d2);
		
//		.0의 경우 double이므로 붙음
		double d3 = 5e3;
		System.out.println("d3: " + d3);
		
		boolean stop = true;
		boolean start = false;
		System.out.println("stop: "+stop);
		
		//문제1
		//내 나이를 저장(변수명 자유)
		int age = 26;
		System.out.println("내 나이: " + age);
		
		//문제2
		//운전면허가 있다/없다
		boolean d = true;
		boolean d0 = false;
		System.out.println("운전면허: "+ d);
		//문제3
		//집에 있는 스마트폰의 개수
		long s11 = 2L;
		System.out.println(s11);
		//문제4
		//내 이름 저장, String 쓸땐 "" 사용, char 쓸땐 ''(인수 하나만 저장)
		String k1 = "김민주";
		System.out.println(k1);
		//문제5
		//1평은 3.3제곱
		//5명은 몇 제곱?(숫자 계산 시엔 보통 bouble 많이 씀)
		float p1 = 3.3f;
		System.out.println(p1*5);
		
		//문제6
		//6-1: 두 변수 x, y에 각 3, 4를 각각 숫자를 넣고
		//출력 결과: "3 > 4 결과는 false 입니다"
		int x = 3;
		int y = 4;
		System.out.println("3 > 4 결과는 " + (x>y) + "입니다.");
		//6-2: 위에서 x, y값 바꿔서 정답이 나오는지 출력
		int x1 = 4;
		int y1 = 3;
		System.out.println(x1 + ">" + y1 + "결과는" + (x1>y1) + "입니다.");
		//문제7
		//--------
		//출력결과
		//--------
		//"백의 자리: 1"
		//"십의 자리: 4"
		//"일의 자리: 9"
		//149-(1*100)=49
		int nu1m = 149;
		int b01 = nu1m/100;//백의 자리, 1.49
		int b11 = nu1m-(b01*100);//십의 자리,49 
		int bb = nu1m-(nu1m/10*10); //149-(14*10)=9 | 140 만드는 걸 생각, 여기 3줄은 강사님 코드
		System.out.println();
		int num = 149;
		int b00 = num/100;
		int b0 = (num/10)-(num/100*10);
		int b = (num/1)-(num/10*10); // 149/10=14.9에서 1이므로  
		System.out.println("---------\n" + "출력결과\n" + "---------\n" 
		+ "백의 자리: " + b00 +"\n" + "십의 자리: " + b0+"\n"
		+ "일의 자리: " + b);
		//int는 14.9라고 하면 14를 버리므로 14에서 10곱하기
		
		//문제8
		//회식비 43000원
		//참석인원 4명
		//인당 얼마 내야하는지?
		//8-1: 디테일하게 원단위까지
		//8-2: 천원 단위까지만 받기
		//8-2-1: 주최자는 얼마 내야 하는가
		int m1 = 43000;
		int m2 = m1/4;
		System.out.println(m2 + "원");
		int m3 = m2/10000*10000; //1.xx이므로 10000을 곱해줘야 10000이 나옴(int 개념을 생각)		
		//10750-750=10000
		System.out.println(m3+ "원");
		//43000-(10000*3) 3명분
		int m4 = m1-m3*3;
		System.out.println(m4 + "원");
		
		//문제9
		//예) 왼손, 오른손 볼펜을 바꿔서 들려면 
		//왼손 볼펜 내려놓고 오른손에 들고 있던 볼펜 왼손으로 옮기고
		//비어있는 오른손에 잠시 내려놨던 볼펜 다시 들어주기!
		String left = "오예스";
		String right = "사탕";
		String temp; //선언,빈 공간
		
		temp = left; //덮어쓰기(빈손에)
		left = right;//덮어쓰기(오른손 있는 것 왼손에)
		right = temp;//덮어쓰기(빈손에 있던 거 비어 있는 왼손에 덮어쓰기)
		
		//이 부분 출력 시 오예스와 사탕이 바뀌는 것이 문제
		System.out.println("left: " + left);//사탕
		System.out.println("right: " + right);//오예스
		
		
	
	}
}
