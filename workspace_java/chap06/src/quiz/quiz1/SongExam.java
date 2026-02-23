package quiz.quiz1;

public class SongExam {

	public static void main(String[] args) {

//		Song song = new Song();
		
		Song song = new Song("Good Goodbye",
							"화사",
							"Good Goodbye",
							"Good Goodbye~ Good Goodbye~",
							300);
		Song song1 = new Song("사랑하게 될거야",
							"한로로",
							"이상비행",
							"영원을 꿈꾸던 널 떠나보내고",
							301);
		//title인 경우는 필드니까 = 써서 값 넣기
		System.out.println();
		System.out.println("곡1: 화사-Good Goodbye"+"\n");
		System.out.println(song.title+"\n"+song.singer+"\n"+
				song.album+"\n"+song.text+"\n"+"시간: "+song.time+"초");
		
		//song만 출력하면 덩어리째
//		출력됨 안의 내용까지 출력하려면 필드.~ 해줘야 함
		System.out.println();
		System.out.println("곡2: 한로로-사랑하게 될거야"+"\n");
		System.out.println(song1.title+"\n"+song1.singer+"\n"+
				song1.album+"\n"+song1.text+"\n"+"시간: "+song1.time+"초");
		
	}

}
