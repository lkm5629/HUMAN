package chap04;

import java.util.Scanner;

public class ForExam_03 {
	public static void main(String[] args) {
		int sum = 0;
		//for문의 기본형식
		//for(;;){ }
		for(int i=1; i<=100; i++) {//i에 +1씩 해주기 100까지만
			sum = sum + i;//sum += i;, i는 출력 안됨(지역변수라)
		}

		System.out.println(sum);
	
		//퀴즈1
		//1부터 10까지 출력
		for(int i =1; i <= 10; i++) {
			System.out.println(i);
		}
		
		//1을 5번 더 하시오
		int sum1 = 0;
		for(int j = 1; j <= 5; j++) {
			sum1 = sum1 + 1;
		
		}
		System.out.println(sum1);
		//1~5까지 합 구하기
		sum = 0;
		int k = 1;
		sum = sum + k;//k=1
		k++;
		sum = sum + k;//k=2
		k++;
		sum = sum + k;//k=3
		
		for(k=1; k <= 5; k++) {
			sum = sum + k;
			
		}
		//퀴즈2
		//구구단 2단 출력
		//2 x 1 = 2 <<로 나오도록
		
		int asum = 0;
		for(int a = 1; a <= 9; a++) {//2*9까지만 출력, a가 1씩 올라가고
			asum = a *2;
			System.out.println("2 x "+ a +" = " + asum);
			//string이랑 int 만나서 자동 형 변환되므로 출력이 됨
		}
		
		//10부터 1까지 출력
		for(int b = 10; b >= 1 && b <= 10; b--) {//10부터 10전까지
			System.out.println(b);
		}
		
		
		
		//10부터 2까지 짝수만 출력
		//짝수 -> c%2 == 0
		for(int c = 10; c >= 1 && c <= 10; c--) {
			if(c%2 == 0) {
				System.out.println(c);
			}//지웠던 sc = c%2 == 0;이 안 된 이유는 sc는 int/c%2 == 0 자체는 문자임
			System.out.println("--------------------------");
			//문제1
			//1~5까지 출력
			//홀수인지 짝수인지 같이 출력(예) 1:홀수
//			for(int a = 1; a <= 5; a++) {
//				if(a%2 == 0) {
//					System.out.println(a+": " + "짝수");
//				}else if(a%2 != 0){
//					System.out.println(a +": "+"홀수");
//				}
//				
//				
//			}
			
			// 문제2
	        // 1~100까지 홀수의 합과 개수
			sum = 1;
			
	        for(int a = 1; a <= 100; a += 2) {
	        	sum = sum + a;//홀수의 합
	        	
	        	
	        }System.out.println("홀수의 합: " + sum);
	        
	        int s0um = 0;
	        for(int a = 1; a <= 100; a ++) {//1씩 증가
	        	if(a%2 != 0) {//홀수가 들어옴, if가 홀수때만 작동함(짝수땐 작동 안 함)
	        		s0um = s0um+1;//홀수의 개수
	        		//홀수가 나올 때마다 1개씩 증가(작동 횟수는 출력이 안됨으로)
	        		
	        		
	        		
	        	}
	        		
	        }System.out.println("홀수의 개수: " + s0um);
			
			
			
	        // 문제3
	        // 1 ~ 입력 받은 수 까지 더하기
//	        int sum0 = 0;
//	        Scanner scanner = new Scanner(System.in);
//	        System.out.println("숫자를 입력하시오.: ");
//	        int input = scanner.nextInt();
//	        
//	        for(int a0 = 1; a0 <= input; a0++) {//1씩 증가
//	        	sum0 = sum0+a0;//input에 1씩 증가
//	        	
//	        }System.out.println("합계: " + sum0);
	        
	        
	        
	        System.out.println("-----------------------");
	        // --- 조금 난이도 있는 ---
	        // 문제4
	        // 1~10까지 3개씩 옆으로 찍
	        //    1  2  3
	        //    4  5  6 
	        //    7  8  9
	        //    10
	       
	        //int a = 1; a <= 10; a++ 1에서 10까지
	        //
	        
	        for(int a = 1; a <= 10; a++) {
	        	if(a%3 == 0) {//3의 배수일때 마다 엔터
	        		System.out.print(a);
	        		System.out.println();
	        	}else {
	        		System.out.print(a+",");
	        	}
	        }
	        
	        
	        
	        
	        
	        // --- 시간 남으면 예습 ---
	        // 문제1
//	        // 구구단 모든 단 출력
//	        for(int dan =2; dan <= 9; dan++) {
//	        	System.out.println(dan+"단");
//	        	for(int a = 1; a <= 9; a++) {//2*9까지만 출력, a가 1씩 올라가고
//					System.out.println("2 x "+ a +" = " + dan*2);
//					
//				}
//	        }
	        
	        
	        
	        
	        
			
	        //
	        System.out.println("\n"+"문제2--------------------");
	        //문제2 
	        //구구단 출력
	        //구구단 단마다 옆으로 출력
	        //2x1=2 2x2=4 
	        
//	        for(int dan1 = 1; dan1 <= 9; dan1++) {
//	        		
//	        	System.out.println("\n"+dan1+"단");
//		    	for(int dan = 1; dan <=9; dan++) {
//		    	
//		    		System.out.print(dan1+"x"+dan+"="+dan*dan1+" ");
//		    
//		        }
//	        }

	        //문제3
	        //구구단 3단씩 옆으로 출력
	        //2x1=2 3x1=3 
	        //2x2=4 3x2=6 
	        //2x3=6 3x3=9 
	       System.out.println("문제3-----------------------");
//	       for(int dan1 = 1; dan1 <= 9 ; dan1++) {//1x1=, 2x1=,...
//	    	   if(dan1 <= 9) {
//	    		   System.out.println();
//	    	   }
//	    	   for(int dan = 1; dan <= 9 ; dan++) {
//	    		   
//		    	   System.out.print(dan+"x"+dan1+"="+dan*dan1+" "); //1x= 2x=,...
//		    	
//		       }
//	       }
	     //답안
//	         for(int i = 2; i <= 9; i += 3) {
//	         for(int j = 1; j <= 9; j++) {
//	        	 System.out.print(i + " X " + j + " = " + (i * j) + "\t");
//	        	 if(i + 1 <= 9) {
//	          System.out.printf((i + 1)+ " X " + j + " = " + ((i + 1) * j) + "\t");
//	          }
//	        	 if(i + 2 <= 9) {
//	        		 System.out.printf((i + 2)+ " X " + j + " = " + ((i + 2) * j) + "\t");
//	          }
//	        	 	System.out.println();
//	          }
//	          		System.out.println();
//	          }
////	       
	    	System.out.println("문제4------------------");
	        //문제4
	        //주사위 2개를 굴려서
	        //나올 수 있는 모든 조합 출력
	        //[1,1][1,2][6,6]
	        
	        //random 함수 써야겠다
//	        int random = (int)(Math.random()*6+1);//1~6까지
//	        int random1 = (int)(Math.random()*6+1);//2개 굴리기
//	        for(random = 1; random <=6; random++) {
//	        	if(random <= 6) {
//	        		System.out.println();//줄 바꿈
//	        	}
//	        
//	        	for(random1 = 1; random1 <=6; random1++) {
//	        		System.out.print("["+random+","+random1+"]");
//	        		
//	        	}
//	        }
	        System.out.println("문제5----------------");
	        //문제5
	        //주사위 2개를 굴려서
	        //합 별로 출력
	        //합2: [1,1]
	        //합3: [1,2][2,1]
//	    	int random = (int)(Math.random()*6+1);//1~6까지
//	        int random1 = (int)(Math.random()*6+1);//2개 굴리기
//	    	for(int random3 = 2; random3 <= 12; random3++) {
//	    		System.out.print("합"+random3+":"+" ");//2부터 시작
//	    			
//			        for(random = 1; random <= 6; random++) {
//			        	
//			    		for(random1 = 1; random1 <= 6; random1++) {
//			    			if(random3 == random+random1) {
//			    				System.out.print("["+random+","+random1+"]");
//			    			}
//			    			
//			    		}
//			    	}System.out.println();
//	    	}
	        //문제6
	        //주사위 2개를 굴려서 나올 조합에서
	        //중복 없이 출력
	        //예: [1,2][2,1]의 경우 중복이라 -> [1,2]
	        
//	        int random = (int)(Math.random()*6+1);//1~6까지
//	        int random1 = (int)(Math.random()*6+1);//2개 굴리기
//	        for(random = 1; random <=6; random++) {
//	        	if(random <= 6) {
//	        		System.out.println();//줄 바꿈
//	        	}
//	        
//	        	for(random1 = 1; random1 <=6; random1++) {
//	        		if(random <= random1) {
//	        			System.out.print("["+random+","+random1+"]");
//	        		}
//	        		
//	        		
//	        	}
//	        }
//	        
	        System.out.println("문제7----------------");
	        //----*---- 1-8
	        //---***--- 3-6
	        //--*****-- 5-4
	        //-*******- 7-2
	        //********* 9-0
	        String star0 = "*";
	        String bar0 = "-";

	        for(int star = 1; star <= 9; star += 2) {//2씩 커짐
	            for(int i = 0; i < star; i++) {//별 찍기
	            	System.out.print(star0);
	            
	            }
	        	System.out.println();
	        }
	        
	        
	        
			
		}
		
	}
	
	//반복문 만드는 원리
	 //1. 반복 되는 것 찾기
	 //2. 반복 되지 않는 것의 패턴 찾기 -> 변수로 바꿔서 더 이상 
	 //바뀌지 않게 만들기
	 //3. 반복 되는 것 찾기
	 //4. 종료 조건 파악
	
	
	
	
	
	
	
	
	
	
}
