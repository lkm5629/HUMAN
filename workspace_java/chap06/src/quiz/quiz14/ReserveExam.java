package quiz.quiz14;

public class ReserveExam {

	public static void main(String[] args) {

		//방번호 리턴
		Reserve reserve = new Reserve(1,2,2);
		Reserve reserve2 = new Reserve(1,2,2);
		
		//방 컨디션 확인(반려동물, 바베큐 등)
		reserve.roomCondition(2);
		
		//예약 확인
		reserve.printReserve();
	}

}
