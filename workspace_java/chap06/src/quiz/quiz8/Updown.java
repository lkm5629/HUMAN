package quiz.quiz8;

public class Updown {

	// 문제8
    // Up/Down 게임
    // 1~10까지 어떤 정답이 있을 때(random)
    // 사용자의 입력에 따라(Scanner)
    // 정답보다 큰 숫자면 Down
    // 정답보다 작은 숫자면 Up
    // 정답과 같으면 "정답"
    
    // 문제8-1
    // 총 몇번만에 정답을 맞췄는가
	
	int rand = (int)((Math.random())*9)+1;//1~10까지
	
//	boolean aw = false;
	
	//메소드 선언
	//1~10까지
//	void answer1() {
//		if(rand == 1) {
//			
//			System.out.println(1);
//		}
//	}
//	void answer2() {
//		if(rand == 2) {
//			System.out.println(2);
//		}
//	}
//	void answer3() {
//		if(rand == 3) {
//			System.out.println(3);
//		}
//	}
//	void answer4() {
//		if(rand == 4) {
//			System.out.println(4);
//		}
//	}
//	void answer5() {
//		if(rand == 5) {
//			System.out.println(5);
//		}
//	}
//	void answer6() {
//		if(rand == 6) {
//			System.out.println(6);
//		}
//	}
//	void answer7() {
//		if(rand == 7) {
//			System.out.println(7);
//		}
//	}
//	void answer8() {
//		if(rand == 8) {
//			System.out.println(8);
//		}
//	}
//	void answer9() {
//		if(rand == 9) {
//			System.out.println(9);
//		}
//	}
//	void answer10() {
//		if(rand == 10) {
//			System.out.println(10);
//		}
//	}
	
	//up, down, 정답 메소드
	void up() {
		System.out.println("틀렸습니다. UP!");
	}
	void down() {
		System.out.println("틀렸습니다. DOWN!");
	}
	void goal() {
		System.out.println("정답입니다. GOAL!");
		return;
	}
}
