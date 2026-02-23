package quiz.quiz1;

public class Song {//필드

	//문제2
	//멜론 음악 차트를 관리하는 시스템
	//목록을 관리하기 위해 클래스를 만들기로 했음
	//제목, 가수명, 앨범명, 가사, 시간(초단위)
	//- 곡 2곡 이상의 정보를 저장하고
	//- 각 곡의 정보를 출력 할 것
	//필드 관련 문제
	
	String title;//제목
	String singer;//가수명
	String album;//앨범명
	String text;//가사
	int time;//시간
	
	Song(String title, //생성자
		String singer,
		String album,
		String text,
		int time) {//필드에 저장할 때 전달인자 동일하게
			
			this.title = title;//this. 붙이면 위와 같아짐
			this.singer = singer;//this. 붙이면 위와 같아짐
			this.album = album;//this. 붙이면 위와 같아짐
			this.text = text;//this. 붙이면 위와 같아짐
			this.time = time;//this. 붙이면 위와 같아짐
		}
	}

