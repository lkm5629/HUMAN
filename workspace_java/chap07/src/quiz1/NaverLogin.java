package quiz1;

public class NaverLogin extends Login {
	

	// 생성자 생성
	// 클래스 이름과 같아야 함
	NaverLogin(String id, String pw) {
		super(id, pw);//부모 전달인자 받아오기
	}
	@Override
	void login(String id, String pw) {
		System.out.println("네이버 로그인");
		loginCheck(id, pw);// 밑에 만든 함수 호출

	}
}
