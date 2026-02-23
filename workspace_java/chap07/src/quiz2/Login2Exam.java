package quiz2;

public class Login2Exam {

	public static void main(String[] args) {

		//Login2 파일 불러 오기
		Login2 l = new Login2();
		
		l.loginIn("aa", "bb");//저장된 값 이것과 비교 하는 것임
		l.login("bb", "aa");//입력 된 아이디와 비밀번호
	}

}
