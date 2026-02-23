package chap03;

public class OPExam {

	public static void main(String[] args) {

		int x = 10;
		
		
		x++;//x=x+1(단, ++는 1만 증가 시 사용) -> x += 1; 이건 축약형
		//나한테 +1해서 다시 나한테 저장할 때 줄여쓰는 형태
		System.out.println("x: "+x);
		
		x = 10;
		++x; //++앞에 쓰는 것 또한 가능
		System.out.println("++x: " + x);
		
		x = 10;
		int z = ++x;
		System.out.println("z(++x): " + z);
		System.out.println("x(++x): " + x);
		
		x = 10;
		z = x++;
		System.out.println("z(x++): " + z); //결과 10
		System.out.println("x(++x): " + x); //결과 11
		
		x = 10;
		System.out.println("++x: "+ x++ + " x: " + x);
		//(여러 항이 있는)한 줄에서 x에 10을 먼저 부여 받고 
		//다음 항에서 ++처리 +1
		
//		x = 10;
//		z = x++ + ++x;
//		//z=10+ +1+1+10=22?
//		System.out.println(z);
		
		x = 1;
		z = x++ - --x * x++ - x--;
		//z=1 - +1 -1 * 2 - 1-1 = -2
		System.out.println(z);
		
		int b = 10;
		System.out.println(b++); //10
		System.out.println(b); //앞에서 넘어와서 10+1=11
		//한 줄이 아니므로 10
		
		//나누기 할 때 0으로 나누지 않도록 조심
//		int b = 10;
//		int c = b/0;
		double d = 7.3;
		double e = d / 0;
		System.out.println("d/0: " + e);//Infinity
		
		//나머지, 10을 3으로 나눈 나머지
		int f = 10 % 3;
		System.out.println(f);
		
		//특징이 0 나머지 하는 숫자 ~ 나머지 하는 숫자보다 하나 작은 것
		//으로만 나온다
		
		//문제7, %를 한번 이상 활용해서 풀어볼 것
		//--------
		//출력결과
		//--------
		//"백의 자리: 1"
		//"십의 자리: 4"
		//"일의 자리: 9"
		int ii = 149;
		int ii1 = (ii-ii%100)/100;
		int ii2 = ii%100/10;
		int ii0 = ii%10;
		System.out.println("백의 자리: "+ii1);
		System.out.println("십의 자리: "+ii2);
		System.out.println("일의 자리: "+ii0);
		
		System.out.println(0.1);
		System.out.println(0.1f);
		//소수점은 근사치로 저장됨
		//그나마 같은 타입으로 뱐환해사 비교하면 수월함
		System.out.println(0.1f == 0.1);
		
		String s1 = "s1";
		String s2 = "s1";
		System.out.println(s1 == s2);
		//글씨는 무조건 equals로 비교함
		System.out.println(s1.equals(s2));
	
		System.out.println("비교: ".equals(s1));
		
		int c1 = 22;
		int c2 = 4;
		System.out.println("몫: "+c1/c2);
		System.out.println("나머지: "+c1%c2);
		
		//문제1
		//돈이 10000원 있음
		//1. 4500원 짜리 쌍화차를 최대 몇 잔 마실 수 있는가?
		//2. 그리고 잔돈은 얼마인가?
		
		int moneny = 10000;
		int moneny1 = moneny/4500;
		int moneny2 = moneny%4500;
		System.out.println(moneny1+"잔");
		System.out.println(moneny2+"원");
		
		//문제2
		//올영에서 꿀홍차가 8000원
		//15%세일 한 가격은?
		int cup = 8000;
		int cup1 = cup-(cup*15/100);
		System.out.println("세일가: "+cup1);
		
		//문제3-0
		//1234를 1200만 남기시오
		int num = 1234;
		int num1 = (num/100)*100;
		System.out.println("1200만 남기시오: "+num1);
		
		//문제3,p137(2번)
		double v1= 1000;
		double v2 = 794.0;
		//v1/v2에서 소수점 3자리까지만 출력
		//오칙연산만 쓸 것
		double v3 = (v1/v2)*1000;
		int v4 = (int)v3;
		double v5 = v4/ 1000.0; //방법2, 산술연산자(서로 다른 타입이면 더 큰 쪽으로)
//		int v4 = (int)v3;//정수, int로 원하는 부분까지 잘라냄
//		double v5 = (double)v4/1000;//방법1, 실수, 강제 타입 변환(float도 됨)
		
		System.out.println("소수점 3자리까지 출력: "+v5);
		
		//문제4
		//17000원이 있을 때 
		//5000원 몇장(먼저)
		//1천원 몇장
		int m1 = 17000;
		int m2 = m1/5000;
		int m3 = (m1-(m2*5000))/1000;
		System.out.println("5000원권: "+m2+"장");
		System.out.println("1000원권: "+m3+"장");
		
		//1010
		//1100
		//----
		//1000이 나옴, 비교 연산자(&)
		
		int score = 95;
		String grade = (score > 90) ? "A" : "B";
		System.out.println("grade: "+grade);
		
		
		
		
	}

}
