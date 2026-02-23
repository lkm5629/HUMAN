package quiz.quiz13;

public class Execution {

	public static void main(String[] args) {

		//제품1, 제품2 종류
		Item item1 = new Item("펌프");
		Item item2 = new Item("배터리");
		
		//Process 클래스 불러오기
		Process process = new Process();
		
		process.run(item1);
		process.run(item2);
	}

}
