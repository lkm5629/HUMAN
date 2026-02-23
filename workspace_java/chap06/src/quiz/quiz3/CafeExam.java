package quiz.quiz3;

public class CafeExam {

	public static void main(String[] args) {

//		Cafe coffee = new Cafe();
		
		Cafe coffee = new Cafe("컴포즈", 1000);		
		System.out.println(coffee.name+"\n"+
				coffee.moneny+"\n"+
				coffee.menu1+coffee.menu2);
		
	}

}
