package chap05;

import java.util.Scanner;

public class ArrayExam02 {

	public static void main(String[] args) {
		/*
		 * 배열 array
		 * 한번에 여러 변수를 만드는 방법
		 * 생성할 때 전체 크기를 지정해줘야 함
		 * 생성된 여러 변수들은 index로 관리
		 * 	index는 0번 부터 시작
		 * 
		 */
		
		//선언 방법
//		int[] a1;//자바 스타일 선언 방법
//		int a3[];//c언어 스타일 선언 방법
//		
//		//배열 변수는 참조 타입이라서 null을 넣을 수 있음
//		a1 = null;
//		
//		int score_0 = 90;
//		int score_1 = 85;
//		int score_2 = 70;
//		
//		int[] score = new int[30];
//		/*
//		 * 첫번째[]: int[]
//		 * 	int만으로 구성된 배열 변수 타입임
//		 * 두번째 []: new int[30]
//		 * 	배열의 크기 즉, 한번에 만들 변수의 개수
//		 * 세번째[]: score[0]
//		 *  만들어진 변수 중에서 몇 번째인가?
//		 *  index는 0부터 시작함
//		 *  
//		 */
//		//배열을 선언하는 첫 번째 방법
//		
//		score[0] = 90;
//		score[1] = 85;
//		score[2] = 70;
////		score[3] = null;
//		
//		System.out.println("score[0]: "+score[0]);
//		
////		score[50] = 2; // java.lang.ArrayIndexOutOfBoundsException: Index 30 out of bounds for length 30
//		//길이가 30이라서 0~29까지 가능한데 
//		//50은 범위를 벗어나 에러가 났음
//		
//		String[] str = new String[3];
//		System.out.println("str[0]: "+str[0]);
//		System.out.println("score[5]: "+score[5]);
//		
////		int a;
////		System.out.println(a);
//		//배열 생성 후 기본 값
//		//0, false, null로 초기화 됨
//		
//		//배열을 선언하는 두번째 방법
//		//넣을 값을 모두 알고 있는 경우
//		int[] i1 = new int[] {90, 85, 70};
//		System.out.println("i1[1]: "+i1[1]);
//		
//		//선언과 초기화를 따로 할 수 있음
//		int[] i2 = null; 
//		i2 = new int[] {90, 85, 70};
//		//모든 변수는 배열로 만들 수 있음
//		
//		//배열을 선언하는 세번째 방법
//		//선언과 동시에 초기화 하는 경우만 사용 가능
//		int[] i3 = {90, 85, 70};
//		
//		int sum = 0;
////		sum = sum + i3[0];
////		sum = sum + i3[1];
//		
//		for(int i=0; i<3; i++) {
//			sum = sum + i3[i];
//		}
//		System.out.println("총 합: "+sum);
//		System.out.println("총 평균: "+sum/3.0);
//		
//		sum = 0;
//		System.out.println("배열의 길이: "+i3.length);
//		for(int i=0; i<i3.length; i++) {
//			sum = sum + i3[i];
//		}
//		
//		//5개 변수를 한번에 만들기
//		//5개 크기의 int 배열 만들기
//		int[] a5 = new int[5];
//		//첫 번째 변수에 1 넣기
//		a5[0] = 1;
//		a5[1] = 1;
//		
//		//깜짝 퀴즈
//		//첫 번째 반복문에서
//		//10개의 변수에 각 1~10 값 담기
//		//두번째 반복문에서
//		//모든 값을 순서대로 출력
//		int[] q1 = new int[10];
//		//첫 번째
////		int j = 0;
////		q1[j] = j+1;
////		j = j+1;
////		q1[j]=j+1;
////		j=j+1;
////		q1[j]=j+1;
//		for(int j = 0; j < 10; j++) {//배열의 인덱스는 0부터 들어감!!(중요)
//			System.out.println(q1[j]=j+1);//index 역할: 인덱스(방번호)라고 생각하면 됨
//		}//q1[j](인덱스 번호)=j+1(할당 된 값)
////		q1[0]=1;//할당, 아래 주석을 위의 반복문으로 바꿀 수 있음
////		q1[1]=2;
////		q1[2]=3;
////		q1[3]=4;
////		q1[4]=5;
////		q1[5]=6;
////		q1[6]=7;
////		q1[7]=8;
////		q1[8]=9;
////		q1[9]=10;
//		//두 번째
//		for(int i = 0; i < q1.length; i++) { //q1.length;의 최대 길이!(직접 숫자로 범위 지정을 하지 않아 간편함)
//			System.out.println(q1[i]);//i 번째 인덱스에 할당 된 값을 불러냄 
//		}
//		
////		q1.length = 4; // 변경 불가
//		
//		//null인지 혹시 몰라서 출력
//		System.out.println("args: "+args); //@368239c8 : 주소에 대한 힌트
//		if(args != null) {
//			
//		}
//		//args의 개수 출력
//		System.out.println("args 개수: "
//				+ ""+args.length);
//		//args의 모든 내용 출력
//		for(int i = 0; i < args.length; i++) {
//			System.out.println(args[i]);
//		}
		//문제2
		//7, 12, 8을 순서대로 저장한 배열이 있을 때
		//다른 배열에도 7, 12, 8으로 저장되게 복사 하시오!(배열2개)
		//단, b = a 안됨
//		int[] num1 = new int[3];//num에 인덱스 3까지
//		
//		num1[0] = 7;
//		num1[1] = 12;
//		num1[2] = 8;//인덱스에 값 할당
//		
//		int[] num2 = new int[3];//다른 인덱스
//		
//		for(int q2 = 0; q2 < num1.length; q2++) {
//			System.out.println(num2[q2]=num1[q2]);
//		}
		

		// 문제3
		// 7, 12, 8을 순서대로 저장한 배열이 있을 때
		// 다른 배열에 거꾸로 8, 12, 7로 저장되게
//		int[] num1 = new int[3];//num에 인덱스 3까지
//		
//		num1[0] = 7;
//		num1[1] = 12;
//		num1[2] = 8;//인덱스에 값 할당
//		
//		int[] num2 = new int[3];//다른 인덱스
//	
//		for(int q2 = 2; q2 >= 0 && q2 < num1.length; q2--) {
//			num2[q2]=num1[q2];
//			System.out.println(num2[q2]);//할당 후 num2 출력
//		}
		// 문제4
		// {3, 4, 7, 5, 1, 4, 6}
		// 4-1. 배열에서 홀수의 개수 구하기
		// 4-2. 4보다 큰 수의 개수 구하기
//		int[] num1 = new int[] {3, 4, 7, 5, 1, 4, 6};//선언 및 할당
//		int count = 0;//개수 카운드 변수 선언
//		int count1 = 0;//개수 카운드 변수 선언, count 누적으로 하나 더 선언
//		//0, 1, 2, 3, 4, 5, 6
//		for(int q4 = 0; q4 < num1.length; q4++) {//0~num1.length까지 +1씩
//			if(num1[q4]%2 != 0) {//할당 값 자체가 홀수일 때
//				count = count+1;//if문 실행 횟수 = 홀수 개수, 예상 4
//				System.out.println("홀수 개수: "+count);
//			}else if(num1[q4] > 4) {//할당 값 자체가 4보다 큰 것, 예상 3
//				count1 = count1+1;
//				
//			}
//		}
//		System.out.println("홀수 개수: "+count);
//		System.out.println("4보다 큰 수의 개수: "+count1);
		// --- 응용(멘탈챙겨) ---
		// 문제5
		/*
		 * 마라톤에 5명의 선수가 참여했음
		 * 선수들은 1번부터 5번까지 등번호가 있음
		 * 대회가 끝났을 때 완주하지 못한 선수를 찾으시오
		 * 완주 목록 {2, 4, 5, 1}
		 */
		//예상 결과: 3번
		//접근 방식: 1부터 확인 2확인,...
//		int[] q5 = {2, 4, 5, 1}; // 완주한 선수 번호 목록
//
//		for (int i = 1; i <= 5; i++) { // i = 선수 번호 (1~5)
//		    boolean flag = false;     // 이 선수가 완주했는지 표시하는 깃발
//
//		    // 완주자 배열을 전부 검사
//		    for (int j = 0; j < q5.length; j++) { // j = 배열 인덱스 (0~3)
//		        if (q5[j] == i) {   // 완주자 목록에 i번 선수가 있으면
//		            flag = true;    // 완주했으므로 깃발 세움
//		            break;          // 더 볼 필요 없으니 반복 종료
//		        }
//		    }
//
//		    // 끝까지 봤는데도 flag가 false면
//		    if (!flag) { // 완주자 목록에 없다는 뜻
//		        System.out.println("빠진 사람: " + i);
//		    }
//		}

		
		//첫 번째가 아니어도 그 이후에 나올 수 있으므로 안 됨
//		for(int i = 1; i<=5; i++) {//선수 번호 1~5까지
//			if(q5[i-1]==i)
//				System.out.println("완주");
//			
//		}else {
//			System.out.println("완주 못 함");
//		}
		// 문제6
		// {3, 4, 7, 5, 1, 4, 6}
		// 여기서 가장 큰 수 찾기
		//예상 값: 7
		//하나씩 비교하는 접근은 맞았음 -> q6[0]>q6[i1] 이렇게 비교하면 
		//항상 3>3로 나와서 추출 안됨(대입을 하면서 코딩을 해보자)
//		int[] q6 = {3, 4, 7, 5, 1, 4, 6};//선언 및 할당
//		int max = q6[0];//대표 비교값 하나 확정 지정
//		for(int i1 = 0; i1 < q6.length; i1++) {
//			if(q6[i1]>max) {
//				max = q6[i1];//가장 큰 수 max에 담기
//			}
//		}
//		System.out.println("가장 큰 수: "+max);
		
		//문제7
		// {3, 4, 7, 5, 1, 4, 6}
		// 여기서 두번째 큰 수 찾기
		//예상 값: 6
		//하나씩 비교하는 접근은 맞았음 -> q6[0]>q6[i1] 이렇게 비교하면 
		//항상 3>3로 나와서 추출 안됨(대입을 하면서 코딩을 해보자)
//		int[] q6 = {3, 4, 7, 5, 1, 4, 6};//선언 및 할당
//		int max = q6[5];//대표 비교값 하나 확정 지정
		
//		int max2 = q6[2];//내가 찾은 특정한 상황의 값을 지정했기 때문에
		//값을 전혀 모르더라도 또는 값이 바뀌더라도 코드를 수정하지 않는
		//방향으로 가야 함
		
//		for(int i1 = 0; i1 < q6.length; i1++) {//인덱스 0부터 6까지 비교
//			if(q6[i1] > max) {
//				max = q6[i1];//가장 큰 값
//			}else {
//				max2 = q6[i1];//두번째 큰 수 max에 담는다(덮어쓰기)
//			}
////			
//		}
//		System.out.println("두번째로 큰 수: "+max2);
		
		//방법2(강사님)
		int max1 = Integer.MIN_VALUE;
		int max2 = Integer.MIN_VALUE;
		int[] q7 = {3, 4, 7, 5, 1, 4, 6};
		//전략: 최대 값 찾아 놓고나서 
		//다시 최대값 찾는데
//		단, 아까 찾은 최대닶이 아닌 값 중에서 최대값
		//max1 찾기
		for(int i=0; i<q7.length; i++) {
			if(q7[i] > max1) {
				max1 = q7[i];
			}
		}
		//max2 찾기
		for(int i=0; i<q7.length; i++) {
			if(max1 != q7[i]) {//아까 찾은 최대값이 아닌 값 중에서
				if(q7[i]>max2) {
					max2 = q7[i];
				}
					
			}
		}
		// 문제8
        // 오른쪽으로 한칸 씩 밀기 
        // 왼쪽은 0으로 채우기
        // 예: 
        // 1라운드: {3, 4, 7, 5, 1, 4, 6} 
        // 2라운드: {0, 3, 4, 7, 5, 1, 4}
        // 3라운드: {0, 0, 3, 4, 7, 5, 1}
//        int[] q8 = {3, 4, 7, 5, 1, 4, 6};//1차원 배열 선언 및 할당
//        int[] q8_1 = {0, 0, 0, 0, 0, 0, 0};//0으로 밀 것, 0 7개 담김
//        
//        for(int i1 = 1; i1 < q8_1.length; i1++) {//인덱스 1~6까지 반복문
//        	System.out.print(i1+"라운드");
//        	 for(int i = 0; i < q8.length; i++) {//인덱스 0~6까지 반복문
//        		if(i < (i1-1)) {//gpt도움. 무조건 0이어야 하는 구간
//        			q8_1[i] = 0;
//        			System.out.print(q8_1[i]);
//        		}else {
//        			q8_1[i] = q8[i - (i1 - 1)];//gpt 도움.
//        			System.out.print(q8_1[i]);
//        		}
//        		
//        	 }
//        	 System.out.println();
//        }
		
//      방법2(강사님)
//		System.out.println("문제8-----------------------");
		//전략: 뒤에서부터 한칸씩 뒤로 밀고
		//맨 처음을 0으로 바꿈
//		int[] q8 = {3, 4, 7, 5, 1, 4, 6};
//		for(int jj = 0; jj <7; jj++) {
//			for(int i = (q8.length-1)-1; i>=0; i--) {
//				q8[i+1]=q8[i];
//			}
//			q8[0]=0;
//			for(int i = 0; i<q8.length; i++) {
//				System.out.print(q8[i]);
//			}
//		}
//		System.out.println("문제8 종료---------------------");
//		
        // 문제9
        // 오른쪽으로 한칸 씩 밀기
        // 맨 끝 값은 맨 처음으로 보내기
        // 예:
        // 1라운드: {3, 4, 7, 5, 1, 4, 6} 인덱스 [0]에서 그 다음 인덱스는 [1],,,
		//쭉 가서 인덱스[6]까지 출력하고, 2(i)라운드 출력 부터는 인덱스[6]이 먼저 나오는 순서
        								 
		// 2라운드: {6, 3, 4, 7, 5, 1, 4}
        // 3라운드: {4, 6, 3, 4, 7, 5, 1}
//       int[] q9 = {3, 4, 7, 5, 1, 4, 6};//1차원 배열 선언 및 할당
//       int[] q9_1 = {3, 4, 7, 5, 1, 4, 6};//1차원 배열 선언 및 할당, 바뀐 배열 적용 할 것 선언
//       
//       for(int i1 = 1; i1 < q9.length; i1++) {   // 라운드
//    	    System.out.print(i1 + "라운드: "+"{");
//
//    	    for(int i = 0; i < q9.length; i++) { // 출력 위치
//
//    	        int idx = i - i1;   //gpt 도움, 현재 출력 위치 i에 들어올 값이
//    	        //    원래 배열에서 어디 있었는지 계산, 규칙) 한 칸씩 줄어듦
//
//    	        if(idx < 0) {
//    	            idx = idx + q9.length; //gpt 도움, idx가 음수라는 건
//    	            // "배열 앞을 넘어갔다"는 뜻
//    	            // → 배열의 맨 뒤에서 가져와야 함
//    	            //예)idx = -1 + 7
//    	            //idx = 6
//    	        }
//
//    	        q9_1[i] = q9[idx]; //gpt 도움,계산된 인덱스 위치의 값을
//    	        // 결과 배열에 넣어줌 
//    	        System.out.print(q9_1[i] + ",");
//    	    }
//    	    System.out.println("}");
//    	    System.out.println();
//    	}
        // 문제10
        // 임시비밀번호 8자리
        // 10-1 : 숫자만
        // 10-2 : 소문자만
        // 10-3 : 숫자2개 이상, 대/소문자 각 1개 이상
//        String[] num = {"0", "1", "2", "3", "4", "5", "6", "7", "8", "9"};
////        String[] text = {"a", "b", "c", "d", "e", "f", "g", "h", "i", "j", 
////        		"k", "l", "m", "n", "o", "p", "q", "r", "s",
////        		"t", "u", "v", "w", "x", "y", "z"};  
//        
//        Scanner scan = new Scanner(System.in);
//        System.out.print("임시 비밀번호를 입력하세요.(숫자): ");
//		String input = scan.next();
//		boolean is = false;
//		
//        for(int i = 0; i < num.length; i++) {//숫자 비밀번호 num 인덱스 0~ num.length까지 반복
//        	if(input.equals((num[i])) && input.length() == 8) {//숫자, 8자리만
//        		 is = true;    // 숫자임을 기억
//        	     break;
//        	}
//        	}
//	        if(is == true) {//boolen이 true인 경우 반복문 종료 후 출력
//	            System.out.println("저장 되었습니다.");
//	        } else {
//	            System.out.println("잘못 입력하셨습니다.");
//	        }	
        	
		//방법1(강사님), 이건 못 풀었음
		//10-1
		int[] q10 = new int[10];
		for(int i = 0; i<q10.length; i++) {
			q10[i] = (int)Math.random()*q10.length;
			
		}
		//97~122, a~z, 10-2
		char[] q10c = new char[8];
		for(int i = 0; i<q10c.length; i++) {
			q10[i] = (char)((int)(Math.random()*(127-97+1))+97);
			
		}
		for(int i =0; i<q10c.length; i++) {
			System.out.println(q10c+" ");
		}
		System.out.println();
		//10-3
		//대문자 하나, 소문자 하나, 나머지 숫자 (1)
		//숫자 2개 대문자 하나, 나머지 소문자 (2)
		//랜덤하게 숫자, 대문자, 소문자 고르고 (가위바위보처럼)
		//랜덤 뽑을 때 몇개 뽑았는지 카운드 해놓기
		//중간에 무조건 대1소1숫2 앞뒤 랜덤 (3)
//		char[] password = new char[8];
//		int count = 0;
//		for(i=0; i<2; i++) { // 숫자 두개 일단 생성
//		password[count] = (char)((int)(Math.random()*10) + 48);
//		count++;
//		}
//		password[count]= (char)((int)(Math.random()*26)+97); // 소문자 하나 생성
//		count++;
//		password[count] = (char)((int)(Math.random()*26)+65); // 대문자 하나 생성
//		count++;
//
//		for(j=count; j
//		int tp = (int)(Math.random()*3); // 0~2까지 랜덤으로 뽑아서
//
//		if(tp == 0) { // tp가 0이면 숫자 생성
//		password[j] = (char)((int)(Math.random() * 10) + 48);
//		} else if (tp == 1) { // tp가 1이면 소문자 생성
//		password[j] = (char)((int)(Math.random() * 26) + 97);
//		} else { // tp가 2면 대문자 생성
//		password[j] = (char)((int)(Math.random() * 26) + 65);
//		}
//		}
//
//		for (i=0; i int k = (int)(Math.random()* password.length);
//		private char[] password;
//		// 변수 k를 배열 수가 랜덤으로 나오게 저장
//		char han = password[i]; // i일때 변수로 저장
//		password[i] = password[k]; // 랜덤으로 나온 한개를 i번째로 저장
//		password[k] = han; // 변수로 저장했던 i번째를 k번째로 저장
//		}
//
//		System.out.print("임시 비밀번호: ");
//		for (i=0; i System.out.print(password[i]);
//		}
		
		
        // 문제11
        // 자리가 10개 있는 소극장의 예약 시스템
        // 자리 번호는 1~10번까지 번호의 자리가 있습니다
        // 메뉴 : "1.예약 2.모든 좌석 현황 3.잔여 좌석 0.종료"
        // 조건1 : 예약이 가능하다면 "n번 자리 예약 되었습니다"
        // 조건2 : 예약이 되어있다면 "이미 예약 되어 있습니다"
//        int[] number = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};//좌석 번호 1~10까지
//        System.out.println("1.예약 2.모든 좌석 현황 3.잔여 좌석 0.종료");
//        Scanner scan1 = new Scanner(System.in);
//        System.out.print("메뉴를 선택하시오. : ");
//		int input1 = scan1.nextInt();
//		
//		//이미 예약 되어있는 좌석 번호 자체 지정해주기
//		//1, 3, 5, 7, 9 예약 완료 좌석
//		for(int i1 = 0; i1 < number.length; i1++) {
//			
//			if(input1 == 2) {
//				System.out.println("모든 좌석 현황");
//				if(number[i1]%2 == 0) {//반복문 짝수이면
//					System.out.println(i1+"번 <예약 가능>");
//				}if(number[i1]%2 != 0) {//반복문 홀수이면
//					System.out.println(i1+"번 <예약 불가능>");
//				}
//				
//			}
//		}
//		
//		for(int i = 0; i < number.length; i+=2) {
//			if(input1 == 3) {
//				System.out.println("잔여좌석 "+i+"번 자리 예약 가능");//짝수출력
//			}else if(input1 == 1) {//짝수 예약 가능
//				Scanner scan2 = new Scanner(System.in);
//		        System.out.print("예약하실 좌석을 입력해주세요.: ");
//				int input2 = scan1.nextInt();
//					if(input2%2 == 0) {//짝수인 경우
//						System.out.println(input2+"번 자리 예약 되었습니다.");
//						break;
//					}else if(input2%2 != 0) {//홀수 인 경우
//						System.out.println("이미 예약 되어 있습니다");
//					}
//			}else if(input1 == 0) {
//				System.out.println("종료 합니다.");
//			}else {
//				System.out.println("종료 합니다.");
//			}
//		}
		
        // 문제12
        // 로또 번호 6개 배열에 저장
        // 단, 중복 없이!
		System.out.println("로또 번호 추천--------");
		int[] num = {
			    1, 2, 3, 4, 5,
			    6, 7, 8, 9, 10,
			    11, 12, 13, 14, 15,
			    16, 17, 18, 19, 20,
			    21, 22, 23, 24, 25,
			    26, 27, 28, 29, 30,
			    31, 32, 33, 34, 35,
			    36, 37, 38, 39, 40,
			    41, 42, 43, 44, 45
			};
		
		int random1 = num[(int)(Math.random() * num.length)];//배열 num 랜덤으로 받기 준비
		int random2 = num[(int)(Math.random() * num.length)];//배열 num 랜덤으로 받기 준비
		int random3 = num[(int)(Math.random() * num.length)];//배열 num 랜덤으로 받기 준비
		int random4 = num[(int)(Math.random() * num.length)];//배열 num 랜덤으로 받기 준비
		int random5 = num[(int)(Math.random() * num.length)];//배열 num 랜덤으로 받기 준비
		int random6 = num[(int)(Math.random() * num.length)];//배열 num 랜덤으로 받기 준비
//		System.out.print(random1+",");
//		System.out.print(random2+",");
//		System.out.print(random3+",");
//		System.out.print(random4+",");
//		System.out.print(random5+",");
//		System.out.println(random6);
		int[] ro = {random1,random2,random3,random4,random5,random6};//랜덤 선언 로또(중복있음)
		
		
		
		for(int i = 0; i < ro.length; i++) {//6개 반복문
			boolean is = false;//중복 참/거짓 위한 boolean
			//gpt 도움, boolen 위치 왜 for문 안에 와야 하는가?
			//is가 밖에 선언돼서 한 번 true가 되면, 그 뒤 i 반복에서도 true 상태 유지
			//즉, 중복 없는 숫자라도 이전에 어떤 숫자가 중복이었으면 출력 안 됨
			//그래서 출력 개수가 6개, 4개, 2개 등 배열 상태에 따라 달라짐
			
//			즉, 처음 한 번 true 되면 그 뒤 숫자는 무조건 출력 안 됨
		    for(int j = i + 1; j < ro.length; j++) {//gpt 도움,자기 자신과 비교가 안되므로 비교를 위한 반복문2
		    	//i번째 뒤부터 비교 하므로 +1
		        if(ro[i] == ro[j]) {//중복인 경우
		            is = true;
		            break;
		        }//gpt 도움, else가 못 쓰이는 이유: 한번 실행 하고 boolean의
		        //true면 else로 넘어가서 실행하므로 중복을 전부 다 걸러주지 않음
		    }
		    if(is == false) {
		    	
			    System.out.print(ro[i]+" ");
		    }
		}
        // 문제13
        // 주차장에 
        // 0: 주차되어있음
        // 1: 비어있음
        /*
         * {
         *         {0, 0, 0, 0},    // 1층
         *         {0, 0, 0, 1},    // 2층//2중 배열
         *         {1, 0, 1, 0},
         *         {1, 0, 1, 1},
         *         {1, 1, 1, 1},
         * }
         */
//        int[][] parking = { //주차장
//            {0, 0, 0, 0}, // 1층
//            {0, 0, 0, 1}, // 2층
//            {1, 0, 1, 0},
//            {1, 0, 1, 1},
//            {1, 1, 1, 1}
//        };
//
//        int car = 0;   // 빈 자리
//        int car1 = 0; // 주차된 차
//
//        for (int i = 0; i < parking.length; i++) {          // 층
//            for (int i1 = 0; i1 < parking[i].length; i1++) {   // 자리
//                if (parking[i][i1] == 1) {
//                    car++;
//                } else {
//                    car1++;
//                }
//            }
//        }
//
//        System.out.println("빈 자리 수: " + car);
//        System.out.println("주차된 차 수: " + car1);
//    }
	

		
		
		
		
        // 13-1 : 2층에 주차된 차량 수 출력
        // 13-2 : 전체 남은 자리 수 출력
	}
}
        
	
	
