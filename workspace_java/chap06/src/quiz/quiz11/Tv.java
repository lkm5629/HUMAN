package quiz.quiz11;

public class Tv {

	// 문제11
    // TV 만들기
    // 전원, 볼륨up, 볼륨down(0~10), 채널(직접입력)
    // (볼륨이 0일 때 down누르면 0 유지)
    // 현재상태보기: 현재 전원, 볼륨, 채널 값 표시
	
	//메서드 만들기
	//전원 on/off 메서드 
	//볼륨 up/down
	
	boolean bool = false;
	
	void tvOn() {//전원킴
			bool = true;
			System.out.println("Tv 전원이 켜졌습니다.");
	}
	void tvOff() {//전원끔
			bool = false;
			System.out.println("Tv 전원이 꺼졌습니다.");
	}
	//볼륨 up/down
	//0~10까지 올리거나 내리는 단계 있음
	void volumeUp() {//볼륨 업
		if(bool) {//전원켜져 있는 상태에서만 동작
			System.out.println("볼륨 UP!");
				
		}else {
			System.out.println("Tv 전원을 켜주세요.");
		}
	}
	void volumeDown() {//볼륨 다운
		if(bool) {//전원켜져 있는 상태에서만 동작
			System.out.println("볼륨 DOWN");
		}else {
			System.out.println("Tv 전원을 켜주세요.");
		}
	}
	//채널 매서드 생성(켜져 있을때만 동작)
	void channel1() {
		if(bool) {
			System.out.println("KBS 채널");
		}else {
			System.out.println("Tv 전원을 켜주세요.");
		}
	}
	void channel2() {
		if(bool) {
			System.out.println("SBS 채널");
		}else {
			System.out.println("Tv 전원을 켜주세요.");
		}
	}
	
		
	
	
}
