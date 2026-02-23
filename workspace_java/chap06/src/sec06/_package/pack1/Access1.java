package sec06._package.pack1;

public class Access1 {

	Access1(){
		System.out.println("Access1 생성자 실행");
	}
}

//다른 패키지에서 안 보이는 class
class Access3 {
	//다른 패키지에서 사용 할 기회가 없음
	public Access3() {}
}