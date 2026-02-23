package quiz.quiz6;

import java.util.ArrayList;

public class EmpExam {

	public static void main(String[] args) {

		ArrayList list = new ArrayList();
		//이것만 쓰면 리스트 안은 비여있는 것임
		Emp emp = new Emp();
		
		//100, 101, 102 중에서 상사는 102번
		emp.num =100;
		emp.name = "김사원";
		emp.rank = "사원";
		emp.moneny = 3400;
		emp.kingNum = 102;
		
//		list.add(emp);//list 추가
		
		
		Emp emp2 = new Emp();
		
		//100, 101, 102 중에서 상사는 102번
		emp2.num =101;
		emp2.name = "김사원";
		emp2.rank = "사원";
		emp2.moneny = 4000;
		emp2.kingNum = 102;
		
//		list.add(emp2);
		
		Emp emp3 = new Emp();
		
		//100, 101, 102 중에서 상사는 102번
		emp3.num =102;
		emp3.name = "김상사";
		emp3.rank = "대리";
		emp3.moneny = 5500;
		emp3.kingNum = 0;
		
//		list.add(emp3);
		
		for(int i = 0; i < list.size(); i++) {
			
			((Emp)list.get(i)).info();
			//list.get(i)의 타입은 Emp 타입이라
			//강제 형변환 후 실행 해야 함
		}
	}

}
