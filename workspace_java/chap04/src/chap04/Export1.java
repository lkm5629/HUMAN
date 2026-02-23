package chap04;

public class Export1 {

	public static void main(String[] args) {
		
		//1부터 5까지 출력
		for(int i = 1; i <= 5; i++) {
			System.out.println(i);
		}
		//5부터 1까지 출력
		System.out.println("심화2");
		for(int i1 = 5; i1 >= 1 && i1 <= 5; i1--) {
			System.out.println(i1);
		}
		//1부터 16까지 
		//3의 배수 출력
		//총 몇개인지 출력
		int count = 0;
		for(int i2 = 1; i2 <= 16; i2++) {
			if(i2%3 == 0) {
				count = count+1;//if 돌린 횟수 count에 1만큼 저장, 예상: 5
				System.out.println(i2);	//3의 배수가 뭔지 출력
				
			}
		
		}
		System.out.println("총 개수: "+count);//for문이 다 끝난 후에 개수를 
		//저장해야 하므로 for문 밖에 작성함
	}

}
