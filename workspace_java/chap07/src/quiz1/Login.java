package quiz1;

public class Login {

	// 일반적인 로그인 정보를 가지는 부모 클래스 만들기

	// 필드 생성
	//필드 생성 하는 이유: 생성자 속 전달인자는 지역 변수이므로 위에서 저장해줌
	String id;
	String pw;

	// 생성자 생성
	// 클래스 이름과 같아야 함
	Login(String id, String pw) {
		this.id = id;
		this.pw = pw;
	}

	// 로그인 매서드 생성
	void login(String id, String pw) {
		loginCheck(id, pw);// 밑에 만든 함수 호출

	}
	// 매서드 생성
//	String id(String id) {
//		this.id = id;// 필드에 id 저장하기
//	}
//
//	public String pw(String pw) {
//		this.pw = pw;// 필드에 pw 저장하기
//	}

	// 생성 후 저장하기
	boolean loginCheck(String id, String pw) {
		// 아이디와 비밀번호가 같으면
		if (this.id.equals(id) && this.pw.equals(pw)) {
			System.out.println("로그인 성공");
			return true; // boolean이니까 리턴 값 필요함
			// 아이디 또는 비밀번호가 다른 경우
		} else {
			System.out.println("로그인 실패");
			return false;
		}

	}
}
