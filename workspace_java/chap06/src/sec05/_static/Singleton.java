package sec05._static;

public class Singleton {
	//싱글톤 : 하나를 돌려 쓰는 것
//	(힙 영역의 주소가 같은 것)
	//프로그램 전체에서 “객체를 단 하나만” 
	//만들도록 보장하는 패턴
	//
//	프로그램 전체에서 단 하나의 객체만 존재하도록 보장
//
//	📌 대표 사용처
//
//	게임 설정
//
//	맵 정보
//
//	로그 관리자
//
//	DB 커넥션 관리
//
//	옵션 / 상태 관리자

//	static Singleton singleton = null;
//	
//	static Singleton get() {
//		if(singleton == null) {
//			singleton = new Singleton();
//		}
//		return singleton;
//	}
//	
	static Singleton singleton = null;
	
	private Singleton() {}
	
	static Singleton get() {
		return singleton;
	}
}
