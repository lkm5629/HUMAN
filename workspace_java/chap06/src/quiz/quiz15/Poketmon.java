package quiz.quiz15;

public class Poketmon {

	// 문제15
    // 포켓몬Gold
    // 리그(리그명 필수)
    // 참가 포켓몬 수-4마리
    // 참가(전달인자 포켓몬)
    // 포켓몬 - 공력수치, 방어수치, 체력
    //    내가 10의 공격력이고 저쪽의 방어력이 
//	4면 6의 체력이 깍인다
    //    체력 수치, 공격력, 방어력, 이름 필드
    // 배틀 메소드에 전달인자로 포켓몬 2마리 전달
    // 한쪽의 체력이 0이 될 때 까지 서로를 죽여라
    // 첫번째 포켓몬이 먼저 공격
	
	//필드 선언
	String name;//이름
	int hp; //체력
	int attack;//공격력
	int defense;//방어력
	
	int damage = hp-attack+defense;
	//생성자 생성
	//포켓몬 이름 받아오기(전달인자로)
	//체력 공격력 방어력 정보 넣기
	public Poketmon(String name) {
		this.name = name;
			this.hp = 10;
			this.attack = 8;
			this.defense = 2;
	}
	//배틀 메서드 선언
	void battle(Poketmon poketmon1, Poketmon poketmon2) {
		System.out.println("배틀 시작");
		//0이 될때까지 반복
		//gpt 도움, while문
		// 한쪽 체력이 0이 될 때까지
		while (poketmon1.hp > 0 && poketmon2.hp > 0) {
			//gpt도움, 한쪽이 false면 반복문이 끝나므로!
			// poketmon1 공격
			int damage = poketmon1.attack - poketmon2.defense;
				poketmon2.hp -= damage;
				System.out.println(poketmon1.name + " 공격! "
					+ poketmon2.name + " 체력: " + poketmon2.hp);
				//쓰러지는 경우 포켓몬2가
			if (poketmon2.hp <= 0) {
				System.out.println(poketmon2.name + " 쓰러짐!");
				break;
			}
			//포켓몬2 맞공격
			damage = poketmon2.attack - poketmon1.defense;
			poketmon1.hp -= damage;
			System.out.println(poketmon2.name + " 공격! "
					+ poketmon1.name + " 체력: " + poketmon1.hp);
			//쓰러지는 경우 포켓몬1가
			if (poketmon2.hp <= 0) {
				System.out.println(poketmon1.name + " 쓰러짐!");
				break;
			}
		}
	}
}
