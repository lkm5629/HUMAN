package quiz.quiz14;

public class Reserve {

    // 문제14
    // 펜션 예약 관리
    // 펜션에는 여러개의 방이 있습니다
    // 방에는 
    //    최대인원, 반려동물 여부, 바베큐장 여부
    // rule: 
    // 방은 하루에 한번만 예약 가능
    // 1일~10일까지만 예약 받는다
    // 지정 날짜로 예약
    // 문제14-1
    // 시작일, 종료일로 예약가능하도록
	
	int startDay;
	int endDay;// 예약 날짜
	int roomNumber;    // 예약한 방 번호
	
	//여러 개의 방, 배열로 선언
	int[] room = new int[11];
	//gpt 도움, 두번째 예약자가 이미 예약 된 방을 
	//골랐을 때 알 수 있으려면 전체 참조 가능한 
	//배열이 필요함
	static int[]reserveDay = new int[11];
	
	String[] pet = {"반려동물 동반 가능", "반려동물 동반 불가능"};
	int[] max = {1,2,3,4};
	String[] beef = {"바베큐장 있음", "바베큐장 없음"};
	
	//10개의 방 반복문
	void roomCondition(int roomNumber) {
		for(int i = 1; i < room.length; i++) {
			if(i == roomNumber) {
				room[i] = i;
				System.out.println();
				System.out.println("<"+room[i]+"번 방>");
				System.out.println("반려동물: "+pet[0]);
				System.out.println("최대 수용 인원: "+max[3]+"명");
				System.out.println("바베큐장 여부: "+beef[0]);
			}else if(roomNumber >= 11) {
				System.out.println("00펜션의 방은 10번방까지만 있습니다.");
			}
		}
	}
//	 전달인자 받아서
	//예약하는 생성자
	// 예약하는 생성자
	public Reserve(int startDay, int endDay, int roomNumber) {

	    //날짜 범위 체크
	    if (startDay < 1 || endDay > 10) {
	        System.out.println("예약은 1~10일 사이에만 가능합니다.");
	        return;
	    }

	    //방 번호 범위 체크
	    if (roomNumber < 1 || roomNumber > 10) {
	        System.out.println("00펜션의 방은 10번방까지만 있습니다.");
	        return;
	    }
	    //gpt 도움, 하루 1회 예약 제한
	    //배열을 선언 했을 때 값을 안 넣어줬기 때문에
	    //앞에서 값이 이미 들어갔으면 
	    //예약이 완료 된 일이라는 것임
	    if (reserveDay[startDay] != 0 && reserveDay[endDay] != 0) {
	        System.out.println(startDay+"일 ~ "+endDay+ "일은 이미 예약되어 있습니다.");
	        return;
	    }

	    //예약 저장
	    reserveDay[startDay] = roomNumber;
	    reserveDay[endDay] = roomNumber;
	    this.startDay = startDay;
	    this.endDay = endDay;
	    this.roomNumber = roomNumber;

	    System.out.println(startDay+"일 부터 "+endDay + "일까지, " + roomNumber + "번 방 예약 완료");
	}

	// 예약 정보 출력 메서드
	void printReserve() {
		System.out.println();
		System.out.println("<예약 정보 확인>");
	    System.out.println(startDay+"일 부터"+endDay + "일까지" + roomNumber + "번 방 예약 확인");
	}


}
