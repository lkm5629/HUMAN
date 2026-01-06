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
	}
	
}
