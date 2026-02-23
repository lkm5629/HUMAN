package chap05;

public class 다차원배열Exam03 {

	public static void main(String[] args) {
		int a0 =5;
		int a1 =15;
		int a2 =34;
		
		int[] b0 = new int[3];
		//b 첫 번째 변수에 a0 넣기
		b0[0] = a0;
		b0[1] = a1;
		b0[2] = a2;
		
		int[] b1 = new int[3];
		b1[0] = a0+1;
		b1[1] = a1+1;
		b1[2] = a2+1;
		
		//b0과 b1을 배열로 만들기
		int[][] c0 = new int[2][3];//원래 부모 포함이니까 3 앞에 진짜 만들건 2
		c0[0] = b0;//타입: int배열
		c0[1] = b1;//타입: int배열
		
		//a1 뽑는 법
		System.out.println(c0[0][1] == a1); //c0[0][1] 이거 자체가 b1[1]
		
		System.out.println("c0.length: "+c0.length);
		System.out.println("b1의 길이: "+c0[1].length);
		
		int[][] c1 = new int[][] {{1,2,3},new int[]{4,5,6}};
		int[][] c2 = {
				{1,2,3},
				{4,5,6}

		};//위와 같다7
		
		int[][] arr = new int[2][];
		//가장 바깥 차원은 꼭 있어야 함
		//heap에 공간은 만들어야 해서
		//모두 null로 초기화
		//참조 공간만 만들고 실제 배열은 나중에 만들기
		//가변(비정형) 배열
		//공간을 연속으로 잡지 않아서 고성능에서는 불리할 수 있음
		
		System.out.println(c0);
		System.out.println(c0[0]);
		System.out.println(c0[0][0]);
		
		System.out.println("-----------------------------");
		
		int k1 = 10;
		int k2 = k1;
		System.out.println(k2);
		k1 = 5;
		System.out.println(k2);
		
		int[] d1 = {1,2,3};
		//얕은 복사
		//또는 for by reference(참조에 의한 복사)
		//= 기호는 stack의 값(또는 주소)만 복사
		//원본을 변경하는 경우 사본도 바뀜
		//값을 변경하는 경우 원본도 바뀜
		int[] d2 = d1;
		
		System.out.println(d2[0]);
		d1[0] = 4;
		System.out.println(d2[0]);
		System.out.println(d1[2]);
		d2[2] = 40;
		System.out.println(d1[2]);
		
		//깊은 복사(call by value)
		int[] d3 = new int[d1.length];
		for(int i=0; i<d1.length; i++) {
			d3[i] = d1[i];
		}
		
		//문제1
		//꼭 반복문 쓰기
		//1~5, 11~15, 101~105까지를 저장하는 
		//2차원 배열을 만들어라
		//그리고 다른곳에서 다른 반복으로 모두 출력
		int[] q01 = new int[5];
		int[] qq1 = new int[5];
		int[] qqq1 = new int[5];
//		q01[0] =1;
//		q01[1] =2;
//		q01[2] =3;
//		q01[3] =4;
//		q01[4] =5;
		//1~5까지
		//for 반복문
		for(int q = 0; q < q01.length; q++) {
			q01[q]=q+1;//q가 1씩 증가하므로 1~5까지 넣어줘야 해서 +1
			qq1[q]=q+11;//위와 같이 11~15니까 +11
			qqq1[q]=q+101;//위와 같이 101~105니까 +101 // 반복문이 겹치니까 한곳에 쓰기
			
		}
		//이중 배열
		int[][] qqqq1 = new int[5][5];//이중 배열, 자식의 개수/자식의 자리수
		
		for(int qq = 0; qq < qqqq1.length; qq++) {
				System.out.println("q01 모두 출력: "+q01[qq]);
		}
		for(int qq = 0; qq < qqqq1.length; qq++) {
			System.out.println("qq1 모두 출력: "+qq1[qq]);
		}
		for(int qq = 0; qq < qqqq1.length; qq++) {
			System.out.println("qqq1 모두 출력: "+qqq1[qq]);
		}
		//삼중 배열
//		int[][][] qqqqq1 = new int[5][3][1]; 
//		for(int qqq = 0; qqq < qqqqq1.length; qqq++) {
//			System.out.println("삼중 배열 출력: "+qqqqq1);
//		}
		
//		qq1[0] = q0;
//		qq1[1] = q1;
//		qq1[2] = q2;
//		qq1[3] = q2;
//		qq1[4] = q2;//qq1에 q0~q4까지 저장
		
		
//		qqq1[0] = q0+1;
//		qqq1[1] = q1+1;
//		qqq1[2] = q2+1;
//		qqq1[3] = q3+1;
//		qqq1[4] = q4+1;
//		for(int qqq = 0; qqq < qqq1.length; qqq++) {
//			System.out.println("qq1 1~5: "+qqq1[qqq]);
//		}
		//q1_1 반복문 넣기+출력
		int[] q1_1 = new int[5];
//		q1_1[0]=1;
//		q1_1[1]=2;
		for(int t = 0; t < q1_1.length; t++) {
			q1_1[t] = t+1;//t가 0~4까지이므로 값에는 +1을 해줌
		}
		for(int tt = 0; tt < q1_1.length; tt++) {
			System.out.println("q1_1 값 모두 출력: "+q1_1[tt]);
		}
		//11~15까지
		int[] q1_2 = new int[5];
		for(int t = 0; t < q1_2.length; t++) {
			q1_2[t] = t+11;//t가 11~15까지이므로 값에는 +1을 해줌
		}
		//101~105까지
		int[] q1_3 = new int[5];
		for(int t = 0; t < q1_3.length; t++) {
			q1_3[t] = t+101;//t가 101~105까지이므로 값에는 +1을 해줌
		}
		//2차원 만들기
		int[][] q1_4 = new int[3][5];//5개 짜리가 3개 들어감
		q1_4[0]=q1_1;
		q1_4[1]=q1_2;
		q1_4[2]=q1_3;
		
		//q1_4를 모두 출력
		for(int pp = 0; pp < q1_4.length; pp++) {
			for(int ppp = 0; ppp < q1_4[pp].length; ppp++) {//q1_4.length; 안되는 이유 
				//q1_4.length;의 길이는 [3]이므로, q1_4[pp].length; 해줘야 5 전까지 돌아감
				System.out.println("모두 출력: "+q1_4[pp][ppp]);//반복 값 2때문에 한번 더 반복문
//			}
//			System.out.println("모두 출력: "+q1_4[pp][0]);//[pp]안의 값 출력
//			System.out.println("모두 출력: "+q1_4[pp][1]);//[pp]안의 값 출력
//			System.out.println("모두 출력: "+q1_4[pp][2]);//[pp]안의 값 출력
//			System.out.println("모두 출력: "+q1_4[pp][3]);//[pp]안의 값 출력
//			System.out.println("모두 출력: "+q1_4[pp][4]);//[pp]안의 값 출력
			}
		}
		//3차원 배열
		int[][][] q1_4_1 = new int[3][5][1];
		q1_4_1[0]=q1_4;
//		
//		
//			for(int pp = 0; pp < q1_4.length; pp++) {
//				for(int ppp = 0; ppp < q1_4[pp].length; ppp++) {//q1_4.length; 안되는 이유 
//					//q1_4.length;의 길이는 [3]이므로, q1_4[pp].length; 해줘야 5 전까지 돌아감
//					System.out.println("모두 출력: "+q1_4[pp][ppp]);//반복 값 2때문에 한번 더 반복문
//				
//				}
//			}

		

		
		

		

	}
	}
