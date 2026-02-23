package quiz.quiz7;

import java.util.Scanner;

public class PowerExam {

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		System.out.print("선풍기 입력란: ");
		int input = scan.nextInt();
		
		Power power = new Power();//Power 클래스 불러오기
		
		if(input == 0) {//전원킴
			power.powerOn();
		}else if(input == 1) {//전원끔
			power.powerOff();
		}else if(input == 2) {//약풍
			power.wind();
		}
		
		
	}

}
