package sec04_retrun03;

public class Car01 {
	int gas;
	
	void setGas(int g) {
		gas = g;//전달인자를 gas에 저장
	}
	boolean isLeftGas() {
		//else가 있다는 건 무조건 하나는 실행 한다는 의미
		if(gas == 0) {
			System.out.println("gas 없음");
			return false;
		}else {
			System.out.println("gas 있음");
			return true;
		}
	}
	boolean isLeftGas2() {
		//return 하는 순간에 메소드 종료
		if(gas == 0) {
			System.out.println("gas 없음");
			return false;
		}
		System.out.println("gas 있음");
		return true; //그냥 이런 식으로 써져 있는 공간에서는 return 아래까지 도달 불가
		//에러 도달 할 수 없는 코드
//		System.out.println();
	}
	//retrun을 한번만 하는 방식
	boolean isLeftGas3() {
		boolean result = false;
		//else가 있다는 건 무조건 하나는 실행 한다는 의미
		if(gas == 0) {
			System.out.println("gas 없음");
			result = false;
		}else {
			System.out.println("gas 있음");
			result = true;
		}
		return result;
	}
	boolean isLeftGas4() {//이 방식만 잘 기억하면 됨
		return (gas != 0);
	}
	void run() {
		while(true) {
			if(gas > 0) {
				System.out.println("가즈아! 잔량: "+gas);
				gas--;//썼으니까
			}else {
				System.out.println("멈춰! 잔량: "+ gas);
				return;
				//void의 경우 return 생략 가능
				//위 코드와 같이 사용 하는 것임
			}
		}
	}
	}


	