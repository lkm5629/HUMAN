package quiz.quiz13;

public class Item {//클래스 선언

	 // 문제13
    // MES
    // [Item]-제품
    //    필드: 이름
    //    생성자: 이름 필수
    //    메소드: 이름 리턴
	// [Process]-공정(일하는 방법 또는 순서)
    //    메소드명: run
    //    전달인자: Item
    //      리턴타입: 없음
    //    하는일: Item이름+" 생산 완료" 출력
    // [Execution]-실행
    //    메소드: main 보유
    //    제품1, 제품2 만들어서
    //    공정의 run에 넣기
	String name;//제품
	
	// 생성자 생성
    public Item(String name) {
        this.name = name;
    }
    
    //메서드 생성
    //이름 리턴
    String namereturn() {
    	return name;//값을 리턴하기 위해
    }
    
}

