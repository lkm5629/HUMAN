package quiz.quiz13;

public class Process {

	//메서드 생성
	void run(Item name) {
		//main 파일에서 만든 제품1,2를
		//불러와야 하기 때문에 
		//String으로 넣으면 X
		
		System.out.println(name.namereturn()+"생산 완료!");
		//제품 속의 이름 값을 "리턴" 해줘야 하기 때문에
		//앞에 만들어뒀던 이름 리턴 메서드 
	}
}
