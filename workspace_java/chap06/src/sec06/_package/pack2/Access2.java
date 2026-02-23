package sec06._package.pack2;

public class Access2 {

	//내 class 한정
	private int hp = 100;

	public Access2(){
		System.out.println("Access2 생성자 실행");
	}
	//기본생성자는 piblic이 있음
	//public Access2(){}인 것임 안 보이지만 퍼블릭이
	
	int d1 = 10;
	public int p1 = 20; 
	
	void d(){
		System.out.println("d() 실행");
	}
	
	public void p() {
		System.out.println("p() 실행");
	}
}
