package quiz.quiz15;

public class PoketmonExam {

	public static void main(String[] args) {

		//포켓몬 객체 4개
		Poketmon poketmon1 = new Poketmon("피카츄");
		Poketmon poketmon2 = new Poketmon("꼬부기");
		Poketmon poketmon3 = new Poketmon("파이리");
		Poketmon poketmon4 = new Poketmon("망나뇽");
		
		poketmon1.battle(poketmon1, poketmon2);
	}

}
