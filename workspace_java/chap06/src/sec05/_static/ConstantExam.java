package sec05._static;

public class ConstantExam {

    public static void main(String[] args) {

        int as = statusCheck("고장문의");
        if (as == Constant.E03) {
            System.out.println("냉매 충전이 필요");
        } else if (as == Constant.OK) {
            System.out.println("조치할 필요 있음");
        }

    }
    // ARS
    // 상품문의
    // 고장문의

    static int statusCheck(String request) {
        if ("상품문의".equals(request)) {
            return Constant.OK;   // ★ 수정: return 추가
        } else {
            return Constant.E03;
        }
    }
}
