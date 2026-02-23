package quiz.quiz12;

import java.util.Scanner;

public class User {

	// 문제12
    // 로그인
    // 1. 회원가입 받기
    // 2. 로그인 하기
    // 3-1. 로그인 성공 시 "메인페이지" 출력
    // 3-2. 로그인 실패 시 "다시 로그인 하세요" 출력
    // 디테일
    // main에서 [회원]을 생성(단 아뒤,비번 없이 생성 불가능)
    // [회원]목록이 필요하겠죠?
    // + 성공여부 로그인메소드(아뒤, 비번)
    // 로그인 성공 여부에 따라 3.의 조건에 맞게 출력
	
	//1. 잘 입력 했으면 > "메인페이지"
	//2. 잘못 입력 했으면 > "다시 로그인 해주세요."
	
	String id;
	String password;
	//유저는 아이디, 패스워드만 입력 
	//생성자(입력은 메인에서)
	//스캐너 안 쓰므로 전달인자만 있음
	User(String id, String password){
		this.id = id;//필드에 값을 넣는다
		//필드에 전달인자 id를 넣는다
		this.password = password;
	}
	
	
	
}
