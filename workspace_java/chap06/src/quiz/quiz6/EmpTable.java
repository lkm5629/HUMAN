package quiz.quiz6;

import java.util.ArrayList;

public class EmpTable {

        // 문제6
        // * Emp
        //    - 사번, 이름, 직급, 연봉, 상사의 사번
        // * EmpTable
        //    - 사원추가(Emp)
        //    - 출력() : 모든 사원 정보를 출력
        // * EmpExam
        //    - EmpTable도 만들고
        //    - Emp를 3명 이상 만들고
        //    - EmpTable에 Emp 만든거 넣기
        //    - EmpTable에 있는 Emp 정보 출력
		
		ArrayList list = new ArrayList();
		//list.add(emp); 이 부분을 table 파일에서 넣어줘서
		//Emp를 여기에 넣는 것
		
		//메소드 선언
		void emptableList (Emp a) {//추가 하는 기능인 
				this.list.add(a); // 하나의 메소드
		}						//그래서 한번만 선언
		
		//메소드 선언
		void print() {
			for (int i = 0; i < list.size(); i++) {
	            ((Emp) list.get(i)).info();
	        }
		}

		//메소드 선언
		//문제 6-1번
		void moneny5000() {//연봉 5000이상인 것 뽑는 메서드
		    for (int i = 0; i < list.size(); i++) {
		        Emp e = (Emp) list.get(i);
		        //gpt 도움,
		        //list 안에 들어있는 “사원 한 명”을 
		        //꺼내서 쓰기 위해서
		        if (e.moneny >= 5000) {// 해당 사원의 연봉이 5000 이상인지 검사
		            e.info();
		        }
		    }
		}

		//문제 6-2
		// 특정 사원의 상사 이름 출력
		void printBoss(Emp emp) {

		    // emp : 상사를 알고 싶은 사원
		    int bossNum = emp.kingNum; // 상사 사번

		    // 전체 사원 목록에서 상사 찾기
		    for (int i = 0; i < list.size(); i++) {

		        Emp e = (Emp) list.get(i);//사원 한명

		        // 사번이 상사 사번과 같으면 → 그 사람이 상사
		        if (e.num == bossNum) {
		            System.out.println(emp.name + "의 상사는 " + e.name);
		            return;
		        }
		    }

		    System.out.println(emp.name + "의 상사는 없습니다.");
		}
}
