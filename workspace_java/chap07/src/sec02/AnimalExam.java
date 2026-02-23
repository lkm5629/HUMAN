package sec02;

public class AnimalExam {

	public static void main(String[] args) {

		Cat cat = new Cat();
		// 츄르 먹이기
		String result = cat.eat("츄르");
		// 리턴 값
		System.out.println(result);
		cat.sound();

		Cat cat2 = new Cat();
		Animal a1 = (Animal) cat2;// 부모로 형변환(부모라 가능 한 것)
		Animal a2 = cat2;// 갖고 있는 값 -> eat(), sound()

		System.out.println(a2 == cat2);// 주소 값이 같냐는 출력 -> true 나옴
		// 같은 이름의 필드가 있는 경우
		//가려짐에 따라 출력 됨
		System.out.println("cat2.color: " + cat2.color);
		System.out.println("cat2.color: " + a2.color);

		Animal a3 = new Dog();
		a3.sound();
		
		Dog d1 = (Dog)a3;
		Cat c1 = (Cat)a2;
		
//		Dog d2 = (Dog)a2; //오류남(부모를 두명 분 상속 안 됨)
		//상속이란 접근 제한이 풀려있는 것만 가져오는 것
	}

}
