package sec01;

public class Child extends Parent { // name 사용 가능 하게 하는 코드
	// 필드
	void printName() {
		System.out.println("child의 printName 실행");

		System.out.println("name: " + name);

		// 컨 누르고 따라가면 어디 위치의 변수를 가져온 건지 알 수 있음
		// 원리 자체는 this를 붙이면 필드에 있는 변수를 가져옴
		// 여긴 없으므로 부모까지 올라감
		System.out.println("this.name: " + this.name);

		String name = "지역 변수 선언 가능";

		// 밑에 새로 선언 했지만
		// super를 사용함으로써 다시 접근 가능(부모 접근 가능)
		System.out.println("super.name: " + super.name);
	}

	// 지역변수(전달인자)가 필드를 가리는 현상
	void setName(String name) {
		this.name = name;
	}

	// 자식 필드가 부모 필드를 가리는 현상
	// 한번 더 선언 했기 때문에
	String name = "Child의 name";

//	Child(int a) {
//
//	}
//
//	// 상속이 있을 때, 기본 생성자
	Child(){ //전달인자를 보내주었기 때문에 int b(매개변수)인 경우 
		// 부모의 생성자 호출 하기(기본 생성자이므로 생략가능)
//		첫 줄에 호출 결과 나옴
//		super();
		// 부모 생성자에 전달인자가 있는 경우 전달인자 값 생략 불가능
		super(3);//여기도 b(매개변수)로 값을 전달 받음
//		this(2); //super(),this() 모두 첫 줄에 적어야 해서 같이 사용 못 함
		System.out.println("Child 생성자 실행");
	}

}
