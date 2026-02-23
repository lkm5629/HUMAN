package quiz.quiz12;

public class LoginExam {

	public static void main(String[] args) {

		User user1 = new User("a1","a2");
		User user2 = new User("b1","b2");
		
		Naver naver = new Naver();
		naver.join(user1);
		naver.join(user2);
		
		//아이디 로그인 입력
		naver.login("c1","c2");
	}

}
