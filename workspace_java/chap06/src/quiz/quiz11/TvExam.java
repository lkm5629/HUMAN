package quiz.quiz11;

import java.util.Scanner;

public class TvExam {

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		
		Tv tv = new Tv();
		
		int result = 0;
		
		while(true) {//반복문
			System.out.print("리모콘: ");
			int input = scan.nextInt();
			
				if(input == 0) {
					tv.tvOn();//티비킴
					
					System.out.print("채널 선택: ");
					int input4 = scan.nextInt();
					if(input4 == 7) {
						tv.channel1();
					}else if(input4 == 5) {
						tv.channel2();
					}
				}else if(input == 1) {
					tv.tvOff();//티비끔
					break;
				}else if(input == 2) {//볼륨 업
					System.out.print("볼륨 업: ");
					int input1 = scan.nextInt();
					result++;
					
					System.out.println("+"+result+"UP");
					
					tv.volumeUp();
				}else if(input == 3) {//볼륨 다운
					System.out.print("볼륨 다운: ");
					int input2 = scan.nextInt();
					
					result++;
					System.out.println("-"+result+"DOWN");
					
					tv.volumeDown();
				}
		}
	}

	}
