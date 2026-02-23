package chap04;

import java.util.Scanner;

public class IfExam_01 {

	public static void main(String[] args) {
		
		int score = 95;
		
		boolean over90 = score >= 90;//over90이라는 변수는 score 90보다 크거나 같음
		{
			System.out.println("항상 실행되는 실행 블럭");
		}
		if(over90) //참인 경우는 아래 출력문이 결과로 출력 됨
		{
			System.out.println("90이상 입니다.");
		}
		
		if(score < 90) {
			System.out.println("90미만 입니다.");
		}
		if(!(score >= 90)) { //조건을 묶고 !(부정연산자) 붙여주면 반대
			System.out.println("90이상 입니다.");
		}
		if(score >= 90) {
			System.out.println("90이상 입니다.");
		}else {//반대의 경우, else가 있으면 무조건 하나는 실행되는 것이 보장 됨
			System.out.println("90미만 입니다.");
		}
		if((score<100) && (score>=80)) {
			System.out.println("80~100");
		}
		
		if(score >= 90) {
			System.out.println("A");
			
		}else if((score<90) && (score>=80)) { //90미만이고 80이상이면, && = and 기호 
			System.out.println("B");
			//if는 단독으로 조건을 검사하고, else if는(앞 조건 영향을 받음)
			//앞선 if나 else if 조건이 모두 거짓일 때만 다음 조건을
			//검사하며
		}else if(score>=70) {
			System.out.println("80미만 70이상");
				
		}else {
			System.out.println("70미만");
		}
		System.out.println("--------------------------");	
		
		//홀짝
//		int x = 3;
//		if(x%2 == 0){//나머지가 0인 것 = 짝수
//			System.out.println("짝수");
//		}
//		else{
//			System.out.println("홀수");
//		}
		//랜덤
		double random1 = Math.random();
		
		System.out.println("random1: "+random1);
		
		//Math.random() 
		//0 <= Math.random() < 1, 0~1 사이의 값만 나옴 
		
		//방법1, 이해하고 만들어 간 것
		//1. 홀짝
		//0과 1
		//두 개의 방법으로 만들어 보자
		//0 <= Math.random()*10 <1*10 -> int로 형변환
		//0~9
		double rand2 = Math.random(); //0~0.9999
		double temp1 = rand2*2; //0~1.9999
		int result = (int)temp1;
		System.out.println("랜덤 홀짝");
		if(result == 0) {
			System.out.println("짝수");
		}else {
			System.out.println("홀수");
		}
		
		
		
		
		//방법2, 정교한 방식
		//1. 홀짝
		//0*2 <= Math.random()*2 < 1*2
		//0~1.9999까지 나옴
		//int로 형 변환해서 정수만 남기기!
		
		//1~6까지 구하기(주사위)
		//0*6 <= Math.random()*6 < 1*6
		//0~5.9999999 이후에 int로 바꾸고 +1
		double rand3 = Math.random();
		double temp2 = rand2*6;
		
		int result1 = (int)temp2;//0~5까지
		int result2 = result1+1;//1~6까지
		
		System.out.println("주사위 만들기!: "+result2);
		
		//5~10까지
		
		double rand4 = Math.random();
		double temp4 = rand4*6;//0~5.99999
		
		int result3 = (int)temp4;//int로
		int result4 = result3+5;//+5해주기
		System.out.println("5~10까지 만들기:  "+result4);
		
		//변수로 범위를 잡아서 보편화(위 식을 한줄로 한 것)
		int min = 5;
		int max = 10;
		rand4 = Math.random();
		temp4 = (int) (rand4*(max-min+1))+min;//rand4까지만 int처리
		
		//5~10, 쉬운 방식
		rand2 = Math.random();
		temp2 = rand2*100000;
		result1 = (int)temp2;
		result = result1%6+1;
		System.out.println(result);
		
		//로또 만들기
		//1~45까지 6개의 숫자를 랜덤으로 뽑기
		//단, 중복 없이(아직 안 배웠으므로 계속 실행)
		double ro0 = Math.random();
		double ro9 = Math.random();
		double ro8 = Math.random();
		double ro7 = Math.random();
		double ro6 = Math.random();
		double ro5 = Math.random();

		double qo1 = ro0*45;//0~44.999까지
		double qo2 = ro9*45;//0~44.999까지
		double qo3 = ro8*45;//0~44.999까지
		double qo4 = ro7*45;//0~44.999까지
		double qo5 = ro6*45;//0~44.999까지
		double qo6 = ro5*45;//0~44.999까지
		
		int m1 = (int)qo1;
		int m11 = (int)qo2;
		int m12 = (int)qo3;
		int m13 = (int)qo4;
		int m14 = (int)qo5;
		int m15 = (int)qo6;
		
		int m21 = m1+1;//+1해서 1~45
		int m22 = m11+1;//+1해서 1~45
		int m23 = m12+1;//+1해서 1~45
		int m24 = m13+1;//+1해서 1~45
		int m25 = m14+1;//+1해서 1~45
		int m26 = m15+1;//+1해서 1~45
		
		System.out.println("로또 번호 랜덤1: "+m21);
		System.out.println("로또 번호 랜덤2: "+m22);
		System.out.println("로또 번호 랜덤3: "+m23);
		System.out.println("로또 번호 랜덤4: "+m24);
		System.out.println("로또 번호 랜덤5: "+m25);
		System.out.println("로또 번호 랜덤6: "+m26);
		
		//97점이면
		//	90이상
		//	95이상
		//92점이면
		//	90이상
		if(score >= 90) {
			System.out.println("90이상 입니다.");
			System.out.println("905상 입니다.");
		}else if(score >= 90) {
			System.out.println("90이상 입니다.");

		}
		
		if(score >= 90) {
			if(score >= 95) {
				System.out.println("95이상 입니다.");

			}
		}
		if(score >= 90 && score >= 95) {
			System.out.println("95이상 입니다.");

		}
		System.out.println("--------------------");

		//문제1
		//임의의 수를 입력 받아 
		//양수인지 음수인지 0인지 판단하여 출력
//		Scanner scanner = new Scanner(System.in); 
//		System.out.println("문제1, 숫자를 입력하세요.: ");
//		String num = scanner.nextLine();
//		int num1 = Integer.parseInt(num);
//		
//		if(num1 > 0) {
//			System.out.println(" 양수 입니다.");
//		}else {
//			System.out.println(" 음수 입니다.");
//		}
		
		//문제2
		//홀수인지 짝수인지 판단하여 출력
//		Scanner scanner = new Scanner(System.in); 
//		System.out.println("문제2, 숫자를 입력하세요.: ");
//		String num2 = scanner.nextLine();
//		int num3 = Integer.parseInt(num2);
//		
//		if(num3%2 == 0) {
//			System.out.println(" 짝수 입니다.");
//		}else {
//			System.out.println(" 홀수 입니다.");
//		}
		
		//문제3
		//임의의 두 수 x, y를 받아서
		//둘 중에 큰 값 출력
//		Scanner scanner = new Scanner(System.in); 
//		System.out.println("문제3, x를 입력하세요.: ");
//		int x = scanner.nextInt();//숫자 받기
//		System.out.println("문제3, y를 입력하세요.: ");
//		int y = scanner.nextInt();
//				
//		if(x > y) {
//			System.out.println("더 큰 값은: "+ x);
//		}else {
//			System.out.println("더 큰 값은: "+y);
//		}
//		
		//문제4
		//임의의 moneny를 입력 받아서
		//7000원 이상이면 택시타자 출력
		//7000~3000 사이면 버스 타자 출력
		//3000미만이면 걸어가자 출력
//		Scanner scanner = new Scanner(System.in);
//		System.out.println("임의의 moneny를 입력하시오: ");
//		int moneny = scanner.nextInt();//숫자 받기
//		
//		if(moneny >= 7000) {
//			System.out.println("택시타자!");
//		}else if(moneny > 3000 && moneny < 7000) {
//			System.out.println("버스타자!");
//		}
		 // 문제5
        // '가위', '바위', '보' 입력 받아서
        // 5-1 컴퓨터는 항상 '바위'만 낼 경우
        // 5-2 컴퓨터도 random으로
        // '이겼다', '비겼다', '졌다' 출력
//        Scanner scanner = new Scanner(System.in);
//        System.out.println("가위, 바위, 보를 입력하시오.: ");
//        
//        String input = scanner.nextLine();//가위,바위,보 입력(문자)
////        int input1 = Integer.parseInt(input);//형변환(문자 -> 숫자)
//        
//        double computer = Math.random();//컴퓨터(랜덤, 숫자)//0.xxxx 
//        //0=가위, 1=바위, 2=보
//        double computer1 = computer*3;//0~2.999
//        int result0 = (int)computer1;//0~2
//        
//        String com="1";//com에 선언, 지역변수 초기화
//        
//        
//        System.out.println("컴퓨터 차례: ");
//        	if(result0 == 0) {
//        		com = "가위";//com이라는 변수안에 가위를 넣을거야
//        		//위에 result0이 숫자이므로 문자로 변환 한 것
//        		System.out.println("가위");//출력문에 com 출력
//        	}
//        	else if(result0 == 1) {
//        		com = "바위";
//        		System.out.println("바위");
//        	}
//        	else if(result0 == 2) {
//        		com = "보";
//        		System.out.println("보");
//        	}
//        	
//        	
//        	//가위
//        	if("가위".equals(com)) {//가위일 경우 if문 안에는 input만 비교 해주면 됨
//        		if("가위".equals(input)) {//내가 낸 경우
//        			System.out.println("비겼다");
//        		}else if("바위".equals(input)) {
//        			System.out.println("이겼다");
//        		}else if("보".equals(input)) {
//        			System.out.println("졌다");
//        		}
//        		else {
//        			System.out.println("====?모지");
//        		}
//        		
//        	}//바위 일때
//        	if("바위".equals(com)) {//바위일 경우 if문 안에는 input만 비교 해주면 됨(com이 낸 것)
//        		if("가위".equals(input)) {
//        			System.out.println("졌다");
//        		}else if("바위".equals(input)) {
//        			System.out.println("비겼다");
//        		}else if("보".equals(input)) {
//        			System.out.println("이졌다");
//        		}
//        		else {
//        			System.out.println("====?모지");
//        		}
//        		
//        	}//보 일때
//        	if("보".equals(com)) {//보일 경우 if문 안에는 input만 비교 해주면 됨
//        		if("가위".equals(input)) {
//        			System.out.println("이겼다");
//        		}else if("바위".equals(input)) {
//        			System.out.println("졌다");
//        		}else if("보".equals(input)) {
//        			System.out.println("비겼다");
//        		}
//        		else {
//        			System.out.println("====?모지");
//        		}
//        		
//        	}
//        		
        	
        	//가위 일 경우 
        	//가위 가위 
        	//가위 바위
        	//가위 보 
        	
        	
        	//5-1문제
//        	if("바위".equals(input)) {//문자 같다는 기호 .equals()
//        		System.out.println("비겼다!");
//        	}
//        	else if("보".equals(input)) {
//        		System.out.println("이겼다!");
//        		
//        	}
//        	else if("가위".equals(input)) {
//        		System.out.println("졌다!");
//        	}
        	// input이 "가위"랑 같다
        	// "가위".equals(input)
        
        
        // 문제6
        // 임의 세 수 x, y, z를 받아서
        // z가 x~y 사이에 있는지(포함) 판단
        //변수 x, y, z 받기
//        Scanner scanner = new Scanner(System.in);
//        
//        System.out.println("x를 입력하시오.: ");
//		int x = scanner.nextInt();
//		System.out.println("y를 입력하시오.: ");
//		int y = scanner.nextInt();
//		System.out.println("z를 입력하시오.: ");
//		int z = scanner.nextInt();
//		//임의의 세 수 받기(x, y, z)
//		
//		if(z > x && z < y) {
//			System.out.println("z는 x와 y 사이에 있다!");
//		}else {
//			System.out.println("아니다!");
//		}
//        
        
        
        	
        // 문제7
        // 月을 입력 받아서
        // 계절 출력
        // 13, -1등 입력하면 "정확히 입력해주세요" 출력
//        Scanner scanner = new Scanner(System.in);
//        System.out.println("月을 입력하시오.: ");
//        int input = scanner.nextInt();//문자 입력
//        
//        if(input == 1 || input == 2) {
//        	System.out.println("겨울");
//        }else if(input == 3 || input == 4) {
//        	System.out.println("봄");
//        }else if(input == 5 || input == 6) {
//        	System.out.println("봄");
//        }else if(input == 7 || input == 8) {
//        	System.out.println("여름");
//        }else if(input == 9 || input == 10) {
//        	System.out.println("가을");
//        }else if(input == 11 || input == 12) {
//        	System.out.println("겨울");
//        }else {
//        	System.out.println("정확히 입력해주세요.");
//        }

       
        // 문제8
        // 임의의 수를 입력받아서 다음과 같이 출력
        // 예 : 125
        // 입력한 수는 100보다 크고, 양수이고, 홀수입니다.
//        Scanner scanner = new Scanner(System.in);
//        System.out.println("숫자를 입력하시오.: ");
//        int input = scanner.nextInt();//숫자 입력
//        
//        if(input > 100 && input%2 != 0)  {//100보다 큼, 양수, 홀수 경우1
//        	System.out.println("입력한 수는 100보다 크고, 양수이고, 홀수 입니다.");
//        }else if(input > 100 && input%2 == 0) 
//        {//100보다 큼, 양수, 짝수 경우2
//        	System.out.println("입력한 수는 100보다 크고, 양수이고, 짝수 입니다.");
//        }
//        else if(input > 90 && input%2 != 0)  {//90보다 큼, 양수, 홀수 경우1
//        	System.out.println("입력한 수는 90보다 크고, 양수이고, 홀수 입니다.");
//        }else if(input > 90 && input%2 == 0) {//90보다 큼, 양수, 짝수 경우2
//        	System.out.println("입력한 수는 90보다 크고, 양수이고, 짝수 입니다.");
//        }
//        else if(input > 80 && input%2 != 0)  {//80보다 큼, 양수, 홀수 경우1
//        	System.out.println("입력한 수는 80보다 크고, 양수이고, 홀수 입니다.");
//        }else if(input > 80 && input%2 == 0) {//80보다 큼, 양수, 짝수 경우2
//        	System.out.println("입력한 수는 80보다 크고, 양수이고, 짝수 입니다.");
//        }
//        else if(input > 70 && input%2 != 0)  {//70보다 큼, 양수, 홀수 경우1
//        	System.out.println("입력한 수는 70보다 크고, 양수이고, 홀수 입니다.");
//        }else if(input > 70 && input%2 == 0) {//70보다 큼, 양수, 짝수 경우2
//        	System.out.println("입력한 수는 70보다 크고, 양수이고, 짝수 입니다.");
//        }
//        else if(input > 60 && input%2 != 0)  {//60보다 큼, 양수, 홀수 경우1
//        	System.out.println("입력한 수는 60보다 크고, 양수이고, 홀수 입니다.");
//        }else if(input > 60 && input%2 == 0) {//60보다 큼, 양수, 짝수 경우2
//        	System.out.println("입력한 수는 60보다 크고, 양수이고, 짝수 입니다.");
//        }
//        else if(input > 50 && input%2 != 0)  {//50보다 큼, 양수, 홀수 경우1
//        	System.out.println("입력한 수는 50보다 크고, 양수이고, 홀수 입니다.");
//        }else if(input > 50 && input%2 == 0) {//50보다 큼, 양수, 짝수 경우2
//        	System.out.println("입력한 수는 50보다 크고, 양수이고, 짝수 입니다.");
//        }
//        else if(input > 40 && input%2 != 0)  {//40보다 큼, 양수, 홀수 경우1
//        	System.out.println("입력한 수는 40보다 크고, 양수이고, 홀수 입니다.");
//        }else if(input > 40 && input%2 == 0) {//40보다 큼, 양수, 짝수 경우2
//        	System.out.println("입력한 수는 40보다 크고, 양수이고, 짝수 입니다.");
//        }
//        else if(input > 30 && input%2 != 0)  {//30보다 큼, 양수, 홀수 경우1
//        	System.out.println("입력한 수는 30보다 크고, 양수이고, 홀수 입니다.");
//        }else if(input > 30 && input%2 == 0) {//30보다 큼, 양수, 짝수 경우2
//        	System.out.println("입력한 수는 30보다 크고, 양수이고, 짝수 입니다.");
//        }
//        else if(input > 20 && input%2 != 0)  {//20보다 큼, 양수, 홀수 경우1
//        	System.out.println("입력한 수는 20보다 크고, 양수이고, 홀수 입니다.");
//        }else if(input > 20 && input%2 == 0) {//20보다 큼, 양수, 짝수 경우2
//        	System.out.println("입력한 수는 20보다 크고, 양수이고, 짝수 입니다.");
//        }
//        else if(input > 10 && input%2 != 0)  {//10보다 큼, 양수, 홀수 경우1
//        	System.out.println("입력한 수는 10보다 크고, 양수이고, 홀수 입니다.");
//        }else if(input > 10 && input%2 == 0) {//10보다 큼, 양수, 짝수 경우2
//        	System.out.println("입력한 수는 10보다 크고, 양수이고, 짝수 입니다.");
//        }
//        else if(input > 1 && input < 10 && input%2 != 0)  {//10보다 작음, 양수, 홀수 경우1
//        	System.out.println("입력한 수는 10보다 작고, 양수이고, 홀수 입니다.");
//        }else if(input > 1 && input < 10 && input%2 == 0) {//10보다 작음, 양수, 짝수 경우2
//        	System.out.println("입력한 수는 10보다 작고, 양수이고, 짝수 입니다.");
//        }
//        else if(input < 1 && input%2 != 0)  {//1보다 작음, 음수, 홀수 경우1
//        	System.out.println("입력한 수는 1보다 작고, 음수이고, 홀수 입니다.");
//        }else if(input < 1 && input%2 == 0) {//1보다 작음, 음수, 짝수 경우2
//        	System.out.println("입력한 수는 1보다 작고, 음수이고, 짝수 입니다.");
//        }
        
        
        // 문제9
        // 온도를 입력받아서 다음과 같이 출력
        // 예 : -3
        // 영하 3도 입니다
        // 예 : 5
        // 영상 5도 입니다
//        Scanner scanner = new Scanner(System.in);
//        System.out.println("온도를 입력하시오.: ");
//        int input = scanner.nextInt();
//        
//        if(input > 0) {
//        	System.out.println("영상"+input+"도 입니다.");
//        }else if(input < 0) {
//        	System.out.println("영하"+(input*-1)+"도 입니다.");
//        }else {
//        	System.out.println("0도 입니다.");
//        }
         
        // ----- 멘탈 챙길 자신 있음면 ------
        // 문제10
        // 시, 분을 입력 받아서 35분 후의 시, 분을 출력
        // 3, 51을 입력받으면
        // 4시 26분 출력
//        Scanner scanner = new Scanner(System.in);
//        System.out.print("시간을 입력하시오.(예: 3): ");
//        int input = scanner.nextInt();
//        System.out.print("분을 입력하시오.(예: 51): ");
//        int input1 = scanner.nextInt();
//        
//        input1 = input1 + 35;//분에 +35분
//
//        if (input1 >= 60) {//60분 이상
//            input1 = input1 - 60;
//            input = input + 1;
//            System.out.println(input + "시 " + input1 + "분");
//        }


        
		
		
		
		
		
		
        // 문제11
        // 두자리 숫자를 입력받아서
        // 10의 자리와 1의 자리가 같은지 판단
        // 예 : 77 => 같음, 94 => 다름
//        Scanner scanner = new Scanner(System.in);
//        System.out.println("두자리 숫자를 입력하시오.: ");
//        int input = scanner.nextInt();
//        
//        if(input/10 == (input%10)) { //10으로 나누면 7.7, 10으로 나눈 나머지 7
//        	System.out.println("같다!");
//        }else if(!(input/10 == (input%10))) {
//        	System.out.println("다르다!");
//        }
        
        
        
        // 문제12
        // 1~99까지 369게임
        // 임의의 수를 받아서 3,6,9 숫자가 있으면 "박수" 출력
        // 없으면 그 숫자 그대로 출력
        // 예 : 33 => 박수, 31 => 박수, 12 => 12, 14 => 14
//        Scanner scanner = new Scanner(System.in);
//        System.out.print("숫자를 입력하시오.: ");
//		int input = scanner.nextInt();
//		
		//3, 6, 9만 출력
		//십의 자리, 일의 자리가 3, 6, 9가 되는 것
//		if(input/10 == 3 || input%10 == 3) {
//			System.out.println("짝!");
//		}else if(input/10 == 6 || input%10 == 6) {
//			System.out.println("짝");	
//		}else if(input/10 == 9 || input%10 == 9) {
//			System.out.println("짝");
//		}

        // 문제13
        // 사각형의 한쪽 모서리 : x1:10, y1:20
        // 반대편 모서리 : x2:90, y2:100
        // 입력받은 두 수를 좌표로 하는 점이 사각형에 겹치는가
		Scanner scanner = new Scanner(System.in);
		System.out.print("x 숫자를 입력하시오.: ");
		int input = scanner.nextInt();
		System.out.print("y 숫자를 입력하시오.: ");
		int input1 = scanner.nextInt();
		//두 수 입력 받기
		
//		 int x1 = 10;
//		 int y1 = 20;
//		 int x2 = 90;
//		 int y2 = 100; //선언 및 덮어쓰기
		 
		 // 사각형의 한쪽 모서리 : x1:10, y1:20
	     // 반대편 모서리 : x2:90, y2:100 
		 //(x1, y1),1~10/1~20   안쪽이 다 x1, y1 영역
		 //(x2, y2) x2 >= 90, y2 >= 100 안쪽이 다 x2, y2 영역
//		 if((input <= x1 && input >= 1) && (input <= y1 && input >= 1)) {
//			 System.out.println("x1, y1 사각형에 겹친다!");
//		 }else if(input <= x2 && input >= 1) {
//			 
//		 }
		 //강사님 답안
		int x1 = 10;
		int x2 = 90;
		int y1 = 20;
		int y2 = 100;
		int x3 = 70;
		int y3 =50;
		 
		if((x3 >= x1 && x1 <= x2)&&(y3 >= y1 && y3 <= y2)) {
			System.out.println("겹친다"); 
		}
		 
		 
		 
			
		
		
		
		
		
	}	

}
