package chap05;

public class RefExam01 {

	public static void main(String[] args) {
		
		int a = 10;
		int b = a;
		System.out.println(a+","+b);
		b = 12;
		System.out.println(a+","+b);//b=a이므로 바뀌지 않음
		
		String name ="김민주";
		//오른쪽이 먼저 실행됨
		//김민주를 힙 영역에 할당
		//스택 영역에 변수 이름에 번지 저장
		
		System.out.println(name);
		//neme이 가르키는 번지에 값을 가져옴
		System.out.println(a == b);
		//==, !=는 무조건 스택의 값을 비교함
		
		String name2 = new String("김민주");
		System.out.println(name2);
		System.out.println(name == name2);
		System.out.println(name.equals(name2));
		//string 값 비교는 무조건 equals 사용 할 것
		
		String name3 = "김민주";
		System.out.println(name == name3);
		
		String name4 = "김"+"민주";
		System.out.println(name == name4);
		//김 따로 민주 따로 생김 힙 생기고
		//더한 결과 따로 생김(그런데 string이라서 주소 재활용)
		
		String name5 = name;
		System.out.println("name5: "+name5);
		name = "다른걸로";
		System.out.println("after name5: "+ name5);
		System.out.println(name5 == name);
		
//		int c = null;
		//기본 타입에는 null을 넣을 수 없음
		
		//null: 참조하는 주소가 없는 상태
		
		String dddr = "천안";
		System.out.println("abbr == null: "+(dddr == null));
		System.out.println("abbr == null: "+(dddr != null));
		
		String dddr2 =""; //null 아님
		System.out.println();
		System.out.println("abbr == null: "+(dddr2 == null));
		
		dddr = null;
		//천안과 연결이 끊어지고
		//천안은 참조하고 있는 변수가 없어서
		//garbage collector (가비지 컬렉터)가 지워버림
		
		System.out.println("addr+\"abc\": "+(dddr+"abc"));
		//출력 할 때만 null이라는 글씨로 바뀜
		
//		if(dddr.equals(dddr2)) {
//			System.out.println("같다");
//		}
		//dddr이 null이라서
		//nullPointerException
		
		System.out.println(dddr2.equals(dddr));
		
		if(dddr != null) {
			System.out.println(dddr.equals(dddr2));
		}else {
			System.out.println("dddr이 null");
		}
		
		//비교전략
		//1.
		if(dddr.equals("천안")) {
			//dddr이 null일 수 있음
			//방어 코딩 필요
		}
		if("천안".equals(dddr)) {
			//무조건이라서 방어 코딩 필요 없음
		}
	}

}
