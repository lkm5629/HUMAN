package test.cafe;

import java.util.ArrayList;

import quiz.quiz12.User;

public class Cafe {

	//카페 키오스크 만들기
	
	//구상
	//1. 매장/포장 선택
	//2. 커피 주문
	//	2-1. 커피 선택
	//	2-2. 옵션 추가
	//	2-3. 핫/아이스 선택
	//	2-4. 개수 선택
	//
	//3. 결제
	//	3-1. 카페 적립
	//	3-2. 멤버십 할인
	//	3-3. 카드 결제 또는 모바일 결제
	//
	//4. 번호표나 진동벨 받고 대기
	
	int saveInout;
	int saveDrink;
	int saveOption;
	int saveCups;

	//메뉴, 옵션 배열에 담기
	
	String[] inOrout = {"매장", "포장"};
	
	String[] menus = {
		    "아메리카노", "에스프레소", "카페라떼", "카페모카",
		    "바닐라라떼", "카라멜마끼아또", "카푸치노"
		};
	String[] options = {
		    "샷 추가",
		    "시럽 추가",
		    "휘핑 추가",
		    "저당 시럽",
		    "펄 추가",
		    "초코칩 토핑 추가",
		    "화이트 펄 추가"
		};
	int[] cup = new int[50];

	//카페 유저 주문 받아온 것 저장하기
	ArrayList<CafeUser> members = new ArrayList<CafeUser>();
	//저장 메서드
	void join(CafeUser member) {
        this.members.add(member);
    }
	
	//본격 음료 주문 메서드
	
	//결제

	//매장/포장 출력
	void inoutPrint(int inout) {
		saveInout = inout;
		
		System.out.println("| 1. 매장 | 2. 포장");
		System.out.println("주문 방식을 선택하세요. >>");
		System.out.println("----------------------------- ");
		System.out.println(inOrout[inout - 1]);
		System.out.println("----------------------------- ");
	}
	//음료 출력
	void menuPrint(int drink) {
		 saveDrink = drink;
		
		System.out.println(
			"1. 아메리카노 | 2. 에스프레소 | 3. 카페라떼 "
			+ "| 4. 카페모카 | 5. 바닐라라떼" + "\n"
			+ "| 6. 카라멜마끼아또 | 7. 카푸치노"
		);
		System.out.println("음료를 선택하세요. >>");
		System.out.println("----------------------------- ");
		System.out.println(menus[drink - 1]);
		System.out.println("----------------------------- ");
	}
	//옵션 출력
	void optionPrint(int op) {
		saveOption = op;
		
		System.out.println(
		    "1. 샷 추가 | 2. 시럽 추가 | 3. 휘핑 추가 "
		    + "| 4. 저당 시럽 | 5. 펄 추가" + "\n"
		    + "| 6. 초코칩 토핑 추가 | 7. 화이트 펄 추가"
		);
		System.out.println("옵션을 선택하세요. >>");
		System.out.println("----------------------------- ");
		System.out.println(options[op - 1]);
		System.out.println("----------------------------- ");
	}
	


	//음료 개수 출력
	void cupprint(int cups) {
		saveCups = cups; 
		
		System.out.println("개수를 선택하세요. >>");
		System.out.println("-----------------------------");
	    for (int cp = 0; cp < cup.length; cp++) {
	        if(cups == cp) {
	        	cup[cp] = cp;
	        	System.out.println(cup[cp]+"잔");
	        }
	    }
		System.out.println("-----------------------------");
	}
	
	
}