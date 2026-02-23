package quiz.quiz7;

import quiz.quiz6.Emp;

public class Power {

	 // 문제7
    // 선풍기Fan
    // + 전원 켜는 기능
    // + 전원 끄는 기능
    // + 약풍
    // + 강풍
    // 단, 전원이 켜진 상태에서만 바람이 나옵니다
    // FanExam 약풍 실행
	
	//필드선언
	String on;//전원킴//true
	String off;//전원끔//false
	
	String lightWind;//약풍//약풍
	String strongWind;//강풍//강풍
	
	boolean power = false;
	
	//메소드 선언
	//선풍기 전원킴 메소드
	void powerOn() {
		power = true;
		System.out.print("전원을 켭니다.");
		return;
	}
	//선풍기 전원끔 메소드
	void powerOff() {
		power = false;
		System.out.print("전원을 끕니다.");
		return;//멈추기
	}
	//선풍기 약/강풍 메소드
	void wind() {
		if(power) {
			System.out.print("약풍");
		}else {
			System.out.print("전원을 켜주세요.");
		}
		
	}
	void fast() {
		if(power) {
			System.out.print("강풍");
		}else {
			System.out.print("전원을 켜주세요.");
		}
		
	}
	
}
