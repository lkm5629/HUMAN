package sec05_this;

public class Car {
	String model;
	
	Car(){
		
	}
	void setModel(String model) {//필드에 저장할 때 전달인자 동일하게
		
		this.model = model;//this. 붙이면 위와 같아짐
		
//		int a = 10;
//		a = a;//이 코드와 같은 것임
		//model = model; 인 경우 this. 대신
		
	}
	Car(String model){
		this.model = model;
	}
}
