package test.cafe;

public class CafeExam {

	public static void main(String[] args) {

		Cafe cafe = new Cafe();
//		기본값
		int inout = 1;
		int drink = 1;
		int option = 1;
		int cups = 1;
		
		//<고객 주문창>
		// 고객 음료 주문!
		// 키오스크 순서대로
		// 1단계: 매장포장
		cafe.inoutPrint(2);
		// 2단계: 음료 선택
		cafe.menuPrint(2);
		// 3단계: 옵션 선택
		cafe.optionPrint(2);
		// 4단계: 개수 선택
		cafe.cupprint(2);
		
		CafeUser cafeuser = new CafeUser(inout, drink, option, cups);

        // 주문 정보 저장
        cafe.join(cafeuser);

        // 최종 출력
//        cafe.drinkprint(inout, drink, option);
//        System.out.print("주문하신 음료가 ");
//        System.out.println(cafe.saveInout+cafe.saveDrink+cafe.saveOption+"음료 맞으실까요?");
        
        System.out.println(
        	    cafe.inOrout[inout] + " / " +       // 매장/포장
        	    cafe.menus[cafe.saveDrink - 1] + " / " +        // 음료
        	    cafe.options[cafe.saveOption - 1] + " 선택 음료 맞으실까요?"
        	);
        System.out.println(cafe.saveCups+"잔 "+"맞으실까요?");

	}
}
