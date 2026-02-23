package quiz.quiz2;

public class Song2 {
	
	//문제3
	String title;//제목
	int since;//개봉연도
	//메소드 선언
	void set_title(String title) {//String title: 매개변수
		this.title = title;
//		title = "아바타";
		
	}
//	void set_title2(String title) {//String title: 매개변수
//		this.title = title;
		//이미 타이틀을 받았으므로
		//매개변수를 또 받을 필요가 없음
//		title = "아바타";
		
//	}
	String getTitle() {
		return this.title;
	}
	
	void set_since(int since) {
		this.since = since;
//		since = 2025;
		//메인에 적었기 때문에 빼도 됨
		
	}
	int getsince() {
		return this.since;
	}
	
	void info() {//위의 것들을 부르는 것
		System.out.println("info: "+this.title);
		System.out.println("info: "+this.since);
		//메인에서 써둔 값들을 불러오는 것
	}
	//제목 뒤에 2를 붙여주는 메소드 만들 것
	String a () {//메소드 이름
		//이미 타이틀을 받았으므로
		//매개변수를 또 받을 필요가 없음
		return title+"2";
		
	}
		
	
	
	
	
}
