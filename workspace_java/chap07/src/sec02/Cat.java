package sec02;

public class Cat extends Animal {
	String color ="무지개";
	@Override
	// 소리내는 것
	void sound() {
		System.out.println("야옹!");
	}
	void grooming() {//Animal 안에 grooming이 없어서 부모형변환시
		//부모는 grooming을 갖지 않음
		System.out.println("고롱고롱");
	}
}
