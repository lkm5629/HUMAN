package quiz1;

public class LoginExam {

	public static void main(String[] args) {

		//네이버 로그인
		NaverLogin n = new NaverLogin("bb", "pp");//저장된 객체
		n.login("bb", "pp");//로그인 매서드에 값 입력(직접 입력)
		//다음 로그인
		DaumLogin d = new DaumLogin("qq","ww");
		d.login("uu", "ee");
				
		
	}

}
