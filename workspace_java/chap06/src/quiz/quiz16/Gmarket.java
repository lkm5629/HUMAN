package quiz.quiz16;

public class Gmarket {

	 // 문제16
    // G마켓 만들기
    // * 상품
    //     상품명, 가격, 상세정보
    // * 사용자
    //     ID, 장바구니[5]
    // * 쇼핑몰(main)
    //     1. 상품 3개 이상 진열
    //     2. 회원 2명 이상
    //     3. 회원의 장바구니에 물건 2개 이상씩 담기
    //     4. 회원별로 장바구니 내역 출력
	
	//필드 선언
	String item;
	int price;
	String detail;
	
	String user;
	
	//장바구니
	String id;
	Gmarket[] cart = new Gmarket[5];
	int count = 0;
	
	//생성자 생성
	public Gmarket(String item) {
		//받아온 것 저장
		this.item = item;
//		this.user = user;[
	}
	//쇼핑 메서드 생성
	void shop(String item, String user) {
		System.out.println("<상품정보>");
			if(item.equals("생수 500ml")) {
				this.item = item;
				this.user = user;
				detail = "맑은 용암수~";
				price = 9900;
				
				System.out.println(user+"님");
				System.out.print("고른 상품 정보: "+item+", "+price+"원, "+detail);
			}else if(item.equals("치약")) {
				this.item = item;
				this.user = user;
				detail = "개운한 1등 치약!";
				price = 7500;
				
				System.out.println(user+"님");
				System.out.print("고른 상품 정보: "+item+", "+price+"원, "+detail);
			}else if(item.equals("키친 타월")) {
				this.item = item;
				this.user = user;
				detail = "기름을 깔끔하게 흡수";
				price = 4000;
				
				System.out.println(user+"님");
				System.out.println("고른 상품 정보: "+item+", "+price+"원, "+detail);
			}
	}
	//장바구니, gpt 도움
	void printCart() {
		System.out.println("[" + id + " 장바구니]");
		for (int i = 0; i < count; i++) {
			System.out.println(
				cart[i].item + ", " +
				cart[i].price + "원, " +
				cart[i].detail
			);
		}
		System.out.println();
	}
}
