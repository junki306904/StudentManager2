public class ExchangeStudent extends Student{

    private String originCountry;
    private int koreanLevel;
    private final String studentType = "교환학생";

    public ExchangeStudent(int number, String name, int grade, String dept, int kor, int eng, int math,
                           int attend, String originCountry, int koreanLevel) {
        super(number, name, grade, dept, kor, eng, math, attend);
        this.originCountry = originCountry;
        this.koreanLevel = koreanLevel;
    }

    public void setOriginCountry(String originCountry) {
        this.originCountry = originCountry;
    }

    public void setKoreanLevel(int koreanLevel) {
        this.koreanLevel = koreanLevel;
    }

    @Override
    public String getStudentType() {
        return studentType;
    }

    @Override
    public boolean scholar() {
        return getAverage()>=85 && getAttend()>=18 && koreanLevel<=3;
    }

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println("학생 유형 : " + studentType);
        System.out.println("출신 국가 : " + originCountry);
        System.out.println("한국어 등급 : " + koreanLevel);
        if(scholar()) {
            System.out.println("장학생 여부 : O");
        }
        else{
            System.out.println("장학생 여부 : X");
        }
    }
    @Override
    public void updateInfoMenu() {
        super.updateInfoMenu();
        System.out.println("7. 출신 국가");
        System.out.println("8. 한국어 등급");
        System.out.println("=========================");
        System.out.print("선택 : ");
    }
}
