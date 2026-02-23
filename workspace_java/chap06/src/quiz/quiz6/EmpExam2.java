package quiz.quiz6;

import java.util.ArrayList;

public class EmpExam2 {

	public static void main(String[] args) {

//		ArrayList list = new ArrayList();
		//이것만 쓰면 리스트 안은 비여있는 것임
		Emp emp = new Emp();
		Emp emp2 = new Emp();
		Emp emp3 = new Emp();
		//emptable에 넣으려면 emp가 필요
		
		//100, 101, 102 중에서 상사는 102번
		emp.num =100;
		emp.name = "김사원";
		emp.rank = "사원";
		emp.moneny = 3400;
		emp.kingNum = 102;
		
//		list.add(emp);//list 추가
//		EmpTable emp2 = new EmpTable();
		//100, 101, 102 중에서 상사는 102번
		emp2.num =101;
		emp2.name = "김사원";
		emp2.rank = "사원";
		emp2.moneny = 4000;
		emp2.kingNum = 102;
		
//		list.add(emp2);
		
//		EmpTable emp3 = new EmpTable();
		
		//100, 101, 102 중에서 상사는 102번
		emp3.num =102;
		emp3.name = "김상사";
		emp3.rank = "대리";
		emp3.moneny = 5500;
		emp3.kingNum = 0;
		
		EmpTable et = new EmpTable();
		
		et.emptableList(emp); //table에서 만든 추가하는 기능의 메소드 호출
		et.emptableList(emp2); 
		et.emptableList(emp3); 
////		list.add(emp3);
//		et.print();//앞에 만든 프린트 메소드가 있기 때문에
		//이렇게 적어주면 바로 출력 됨(6번 문제 끝)
		et.moneny5000();
//		for (int i = 0; i < et.list.size(); i++) {
//		    if(emp.moneny > 5000) {//문제 6-1번, 연봉이 5000원 이상인 사람 출력 
//		    	((Emp) et.list.get(i)).info();
//		    }else if(emp2.moneny > 5000) {//문제 6-1번, 연봉이 5000원 이상인 사람 출력 
//		    	((Emp) et.list.get(i)).info();
//		    }else if(emp3.moneny > 5000) {//문제 6-1번, 연봉이 5000원 이상인 사람 출력 
//		    	((Emp) et.list.get(i)).info();
//		    }
//		}
		//강제 형변환
		
	}

}
