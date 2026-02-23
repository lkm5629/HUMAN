package quiz.quiz3;

public class Cafe {

	//문제4
	
	//필드 선언
	String name; //이름
	int moneny;//자본금
	String menu1;//메뉴
	String menu2;//메뉴
	
	//생성자 선언
	Cafe(String name,
		int moneny){//메인에서 내가 받을 값 입력, (매개변수)
		
		this.name = "컴포즈";
		this.moneny = 1000;
		this.menu1 = "아이스 아메리카노";
		this.menu2 = "아메리카노(핫)";
	}
	
}
