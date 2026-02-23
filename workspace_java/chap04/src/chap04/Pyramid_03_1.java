package chap04;

import java.util.Scanner;

public class Pyramid_03_1 {

	public static void main(String[] args) {

		//___+___
		//__+++__
		//_+++++_
		//+++++++
		
		//1단계: +++++ 5개 나와야 함
//		String plus = "+";
//		String bar = "_";
//		
//		for(int i = 1; i <= 9; i+=2) {
//			
//				System.out.print(plus);//+ 출력
//	
//		
//		}
		//2단계: +_+_+_+_+_
//		String plus = "+";
//		String bar = "_";
//		
//		for(int i = 1; i <= 9; i+=2) {
//			
//				System.out.print(plus);//+ 출력
//				System.out.print(bar);//+ 출력
//	
//		
//		}
		//3단계
		//+++++
		//+++++
		//+++++
//		String plus = "+";
//		String bar = "_";
//		
//		for(int i = 1; i <= 5; i+=2) {
//			
//			for(int plus1 = 1; plus1 <= 9; plus1++) {
//				if(plus1 <= 5) {
//					System.out.print(plus);//+ 출력
//				}
//				
//			}System.out.println();
//			
//				
//	
//		
//		}
		//4단계:
		//11111
		//22222
		//33333
		//44444
		//55555
//		String plus = "1";
//		String bar = "2";
//		
//		for(int i = 1; i <= 5; i++) {
//			
//			for(int plus1 = 1; plus1 <= 5; plus1++) {
//					System.out.print(i);//+ 출력, i가 1일때 12345이므로
//					//같은 숫자를 출력 원할땐 i출력
//				
//			}
//			System.out.println();
//		}
		
		//5단계
		//1
		//22
		//333
		//4444
		//55555
//		String plus = "1";
//		String bar = "2";
//		
//		for(int i = 1; i <= 5; i++) {
//			
//			for(int plus1 = 0; plus1 <= (i-plus1)*2; plus1++) {//전체 자리수에서 출력 자리수 뺀 것
//				System.out.print(i);
//			}
//			System.out.println();
//		}
		
		
		//6단계
		//+
		//++
		//+++
		//++++
		//+++++
//		String plus = "+";
//		String bar = "_";
//		
//		for(int i = 1; i <= 5; i++) {//+1씩
//			for(int plus1 = 0; plus1 < i; plus1++) {//+ 찍어내기
//					System.out.print(plus);//+ 출력
//				
//			}
//			
//				
//			System.out.println();
//		
//		}
		//7단계
		//11111
		//2222
		//333
		//44
		//5		
//		for(int i = 1; i <= 5; i++) {//1씩 늘어남
//			for(int plus1 = 5; plus1 >= i; plus1--) {
//				//전체 자리수에서 출력 자리수 뺀 것,plus1 >= i; : plus1보다 i가 클때 5개 출력
//				System.out.print(i);
//			}
//			System.out.println();
//		}
		
		//8단계
		//+____ 1-4
		//++___ 2-3 
		//+++__ 3-2
		//++++_ 4-1
		//+++++ 5-0
//		String plus = "+";
//		String bar = "_";
//		
//		for(int i = 1; i <= 5; i++) {//+1씩
//			for(int plus1 = 0; plus1 < i; plus1++) {//+ 찍어내기(자리수)
//					System.out.print(plus);//+ 출력
//				
//			}
//			for(int bar1 = 5; bar1 > i; bar1--) {//_ 찍어내기(자리수)
//				System.out.print(bar);
//			}//형제 관계이기 때문
//			System.out.println();
//		}
		//9단계
		//____+
		//___++
		//__+++
		//_++++
		//+++++
//		String plus = "+";
//		String bar = "_";
//		
//		for(int i = 1; i <= 5; i++) {//+1씩
//			for(int plus1 = 5; plus1 >= i; plus1--) {//+ 찍어내기(자리수)
//					System.out.print(bar);//- 출력
//				
//			}
//			for(int bar1 = 0; bar1 < i; bar1++) {//_ 찍어내기(자리수)
//				System.out.print(plus);
//			}//형제 관계이기 때문
//			System.out.println();
//		}
		//10단계
		//____+ 
		//___+++
		//__+++++
		//_+++++++
		//+++++++++
//		String plus = "+";
//		String bar = "_";
//		
//		for(int i = 1; i <= 5; i++) {//+1씩
//			for(int plus1 = 4; plus1 >= i; plus1--) {//_ 찍어내기(자리수)
//					System.out.print(bar);//_ 출력
//				
//			}
//			for(int bar1 = 0; bar1 < i; bar1++) {//+ 찍어내기(자리수)
//				System.out.print(plus);
//			}//형제 관계이기 때문
//			for(int bar1 = 1; bar1 < i; bar1++) {//+ 찍어내기(자리수)
//				System.out.print(plus);
//			}//형제 관계이기 때문
//			for(int bar1 = 4; bar1 >= i; bar1--) {//- 찍어내기(자리수)
//				System.out.print(bar);
//			}//형제 관계이기 때문
//			
//			System.out.println();
//		}
		
		//11단계
		//____+____ 1 8
		//___+++___ 3 6
		//__+++++__ 5 4
		//_+++++++_ 7 2
		//+++++++++ 9 0
//		String plus = "+";
//		String bar = "_";
//		
//		for(int i = 1; i <= 5; i++) {//+1씩
//			for(int plus1 = 4; plus1 >= i; plus1--) {//_ 찍어내기(자리수)
//					System.out.print(bar);//_ 출력
//				
//			}
//			for(int bar1 = 0; bar1 < i; bar1++) {//+ 찍어내기(자리수)
//				System.out.print(plus);
//			}//형제 관계이기 때문
//			for(int bar1 = 1; bar1 < i; bar1++) {//+ 찍어내기(자리수)
//				System.out.print(plus);
//			}//형제 관계이기 때문
//			for(int bar1 = 4; bar1 >= i; bar1--) {//- 찍어내기(자리수)
//				System.out.print(bar);
//			}//형제 관계이기 때문
//			
//			System.out.println();
//		}
		
		// 12단계
        // 입력 받은 줄 수 대로 출력
		Scanner scan = new Scanner(System.in);
		System.out.println("숫자를 입력하시오.: ");
		int input = scan.nextInt();
		
		
		
		
		
		
		
	}

}
