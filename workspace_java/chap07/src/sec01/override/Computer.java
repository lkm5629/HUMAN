package sec01.override;

public class Computer extends Calc {
	@Override
	public double areaCircle(double r) {
		System.out.println("Computer의 areaCircle 실행");
		return Math.PI * r * r;
	}

	@Override
	public int plus(int x, int y) {
		System.out.println("Computer의 plus 실행");
		int result = super.plus(x, y); //공식이 너무 긴 경우 super로 부모 쪽에
		//만들어진 공식 부르면 됨
		return result;
	}

}
