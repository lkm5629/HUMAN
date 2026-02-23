package quiz.quiz6;

public class Emp {

	int num;
	String name;
	String rank;
	int moneny;
	int kingNum;
	
	void info() {//info 만들기
		System.out.print("num(사원번호): ");
		System.out.println(this.num = num);
		System.out.print("name(이름): ");
		System.out.println(this.name = name);
		System.out.print("rank(직급): ");
		System.out.println(this.rank = rank);
		System.out.print("moneny(연봉): ");
		System.out.println(this.moneny = moneny);
		System.out.print("kingNum(상사번호): ");
		System.out.println(this.kingNum = kingNum);
	}
	//생성자 선언
//	Emp(String num,
//		String name,
//		String rank,
//		String moneny,
//		String kingNum){
//		
//		this.num = num;
//		this.name = name;
//		this.rank = rank;
//		this.moneny = moneny;
//		this.kingNum = kingNum;
//	}

}

