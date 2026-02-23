package quiz.quiz2;

public class Song2Exam {

	public static void main(String[] args) {

		Song2 song2 = new Song2();
		
		song2.set_title("아바타");
		song2.set_since(2025);
		
		System.out.println(song2.title);
		System.out.println(song2.since);//출력 방식1
		System.out.println(song2.a());//메소드 호출 시엔 메소드()
	
		song2.info();//출력 방식2
	}

}
