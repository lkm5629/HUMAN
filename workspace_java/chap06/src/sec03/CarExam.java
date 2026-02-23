package sec03;

public class CarExam {

	public static void main(String[] args) {

//		new Car("캐스퍼");//현재 상태 메소드, 가로 안에 값 있어야 함
//		
		Car c3 = null;
		try {
			//생성자가 실행 되어야 실제 생성이 됨
			c3 = new Car();
		}catch(Exception e) {
			System.out.println("new Car()에서 예외 발생");
		}
		System.out.println("c3: "+c3);
	}
	

}
