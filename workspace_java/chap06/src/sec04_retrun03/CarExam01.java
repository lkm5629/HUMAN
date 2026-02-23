package sec04_retrun03;

public class CarExam01 {

	public static void main(String[] args) {
		Car01 car = new Car01();
		boolean status = car.isLeftGas();
		System.out.println("가스 남았나? :"+status);
		
		car.gas = 3;
		car.setGas(3);//같은 일을 함
		System.out.println("가스남았나? :"+car.isLeftGas());
		
		car.run();
		System.out.println("4885 운행을 종료 합니다.");
	}

}
