package sec04_retrun03;

public class StudentExam {

	public static void main(String[] args) {

		Student s1 = new Student();
		
		s1.name = "김민주";
		s1.age = 26;
	
		s1.name = null;
		s1.age = -26;
		
		s1.setName("김민주");
		String name = s1.getName();
		System.out.println("이름: "+name);
	}

}
