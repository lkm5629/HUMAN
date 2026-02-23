package sec01.exam01;

public class StudentExam {

	public static void main(String[] args) {

		Student s1 = new Student();//주소가 생기고(힙 영역에) 그 주소가 s1에 담기는 것
		
		Student s2;
		s2 = new Student();

		System.out.println(s1 == s2);//주소가 달라서 false 출력 됨
		
		Student s3 = null;
		s3 = s1;
		System.out.println(s3 == s1);//TRUE 나옴
		
		s1 = null;
		//s3는 null이 아님
//		s1에 들어갔던 객체(인스턴스)를 가르킴(보고 있음)
		s1 = s2;
		//s3는 여전히 s1에 들어갔던 객체(인스턴스)를 가르킴(보고 있음)
		
		
				
		
	}

}
