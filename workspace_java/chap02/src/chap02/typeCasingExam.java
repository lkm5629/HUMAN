package chap02;

public class typeCasingExam {

	public static void main(String[] args) {
		
		int intValue = 10;
		byte byteValue = (byte)intValue;
		System.out.println(byteValue);
		
		//여기서()는 우선 순위 연산자
		int a = 2 * (3+4);
		
		//여기서 ()는 형 변환 연산자
		byte bpteValue2 = (byte)intValue;
		
		intValue = 200;
		byteValue = (byte)intValue;
		//정확히는 비트를 2의 보수로 계산한 결과가 나옴
		//즉, 예상하기 어려움
		System.out.println(byteValue);
		
		double d1 = 3.14;
		float f1 = (float)d1; //바이트가 서로 다르므로 강제 형변환 필요
		
//		long l1 = (long)2200000000;의 경우 int로 인식하여 오류
		
		double d2 = -3.14;
		int i1 = (int)d2;
		System.out.println(i1);
		
		//작은(int)에서 큰 것(long)으로 변환 시에는 생략 가능
		int i2 = 100;
		long l2 = (long)i2;
		long l3 = i2;
		long l4 = 100;
		
		int i3 = 2100000000;
		int i4 = 2100000000;
		int i5 = i3+i4; //21억이 넘었으므로 오버플로워 일어남
		System.out.println("i5: " + i5);
		
		int i6 = 10;
		long l6 = 4L;
//		int i7 = i6+l6; 
		//int는 long으로 자동 형변환이 됨(반대로 long은 안됨)
		//int+long 연산시 int가 long이 되고 그러므로 결과도 long+long이 됨
		long l7 = i6+l6;
		
		int i7 = 10;
		double d7 = 5.5;
		double d8 = i7+d7;
		System.out.println(d8);
		//작은 것이 큰것으로 형변환이므로 int가 double로
		//그러므로 10 -> 10.0 이므로 15.5
		
		double d9 = 10/4; //10이랑 4가 int고 그 결과를 double로 처리되어 2.0
		System.out.println(d9);
		
		double d10 = 10.0/4; //10.0(double)이랑 4(int->double) 그 결과를 double로 처리되어 2.0
		System.out.println(d9);
		
		//문자를 숫자로 바꾸기
		String s1 = "123";
		int i12 = Integer.parseInt(s1);
		System.out.println(i12+1);
		
//		String s2 ="123";
//		int i13 = (int)s2; 지원하지 않음
		
//		String s3 = "123a"; 숫자 양식이 잘못됨 -> 에러
//		int i14 = Integer.parseInt(s3); //NumberFormatException
		//에러나 예외가 발생하면 즉시 java 코드가 종료 됨
//		System.out.println(i14);
		
		int i15 = 123;
		String str = String.valueOf(i15); //방법1,숫자를 문자로 바꿈
		System.out.println(str+1);
		String str1 = "" + i15;
		//방법2, 가장 쉽게 숫자를 문자로 바꾸는 방법 ""를 써줌
		System.out.println(str1+1);
		
		
	}

}
