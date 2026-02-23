package sec02;

public class ChinaExam {

	public static void main(String[] args) {

		China mychina = new China();//중국집1
		
		System.out.println(mychina.china);
		mychina.china = "록희원 천안역점";//원래 값에 덮어쓰기(그냥 덮어쓴 것, 문제 의도는 아녔음)
		System.out.println(mychina.china);
		
		System.out.println(mychina.address);
		mychina.address = "천안시 대흥동";
		System.out.println(mychina.address);
		
		System.out.println(mychina.menu[1]);//배열 안에 있는 값을 출력하려면 배열 인덱스 숫자 쓰기
		mychina.menu = new String[] {"짬뽕"};
		System.out.println(mychina.menu[0]);
		
		System.out.println("중국집2------------------------(새로 선언)");//
		China mychina1 = new China();//중국집2
		mychina1.china = "홍빈";
		System.out.println(mychina1.china);
//		
		mychina1.address = "천안시 쌍용동";
		System.out.println(mychina1.address);
		
		mychina1.menu = new String[] {"양장피"};
		System.out.println(mychina1.menu[0]);
		
	}

}
