package quiz2;

import java.util.ArrayList;

public class Login2 {

	ArrayList<String> ids = new ArrayList<>();
	ArrayList<String> pws = new ArrayList<>();

	void loginIn(String id, String pw) {
		ids.add(id);
		pws.add(pw);
	}

	void login(String id, String pw) {

		if (loginCheck(id, pw)) {
			System.out.println("로그인 성공");
		} else {
			System.out.println("로그인 실패");
		}
	}

	boolean loginCheck(String id, String pw) {

		for (int i = 0; i < ids.size(); i++) {
			// add 넣은 걸 가져와서 비교
			if (ids.get(i).equals(id) && pws.get(i).equals(pw)) {

				return true;
			}
		}

		return false; // 반복 다 돌고도 못 찾으면 실패
	}
}