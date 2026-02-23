package quiz.quiz8;

import java.util.Scanner;

public class UpdownExam {

	public static void main(String[] args) {

		Updown updown = new Updown();
		
		Scanner scan = new Scanner(System.in);
		
		int count = 0;
//		System.out.print("숫자를 입력하시오. : ");
//		int input = scan.nextInt();
	//사용자에게 매번 다시 입력받아야 하기 때문에
		//같이 겸사겸사 반복하기 위해 반복문 안에 써줌
		 while (true) {//반복문
	            System.out.print("숫자를 입력하시오 : ");
	            int input = scan.nextInt();
	            count++;
	            
	            if (input == updown.rand) {
	                updown.goal();
	                count++;
	                System.out.println(count+"번 만에 맞췄습니다!");
	                break; // 정답이면 종료
	                
	            } else if (input > updown.rand) {
	                updown.down(); // Down
	            } else {
	                updown.up();   // Up
	            }
	        }
	}

}
