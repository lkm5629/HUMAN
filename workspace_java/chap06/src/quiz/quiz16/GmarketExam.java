package quiz.quiz16;

public class GmarketExam {

	public static void main(String[] args) {

		//물건
		Gmarket shopping1 = new Gmarket("생수 500ml");
		Gmarket shopping2 = new Gmarket("치약");
		Gmarket shopping3 = new Gmarket("키친 타월");
		
		shopping1.shop(shopping1.item, "푸딩이");
		
		shopping1.printCart();
	}

}
