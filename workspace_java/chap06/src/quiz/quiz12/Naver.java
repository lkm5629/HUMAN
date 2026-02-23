package quiz.quiz12;

import java.util.ArrayList;

public class Naver {

    //필드 - 회원목록
    ArrayList<User> members = new ArrayList<User>();

    //기능: 회원가입 받기
    //필드에 저장함

    //메소드 명: join
    //전달인자: User
    //리턴타입: 없음
    void join(User member) {
        this.members.add(member);
    }

    //기능: 로그인
    //회원목록 전체에서 
    //아이디, 비번 &&로 비교
    //찾으면 결과에 따라 출력 다르게 메인페이지나 로그인 페이지로
    //메소드 명: login
    //전달인자: 아이디, 비밀번호
    //리턴 타입: 없음
    void login(String id, String pw) {
        boolean flag = false;

        for (int i = 0; i < members.size(); i++) {
            User m = this.members.get(i);

            if (m.id.equals(id) && m.password.equals(pw)) {
                flag = true;
                System.out.println("메인페이지");
                break;
            }
            // else if(!flag) {                 // for문 안 실패 처리 안됨
            //     System.out.println("아이디 또는 패스워드가 다릅니다.");
            // }
        }

        if (!flag) { //끝나고 내려와서   
        	//if밖에 쓰는 이유 반복문이 끝나고 써야 해서
        	//flag = true; 아니기 때문에 끝나고 false시 써야 함
        	
        	//for문 밖에서 실패 처리 됨
            System.out.println("아이디 또는 패스워드가 다릅니다.");
        }
    }
}
