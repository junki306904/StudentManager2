public class GraduateStudent extends Student{

    private String labName;
    private int presentation;
    private final String studentType = "대학원생";

    public GraduateStudent(int number, String name, int grade, String dept, int kor, int eng, int math,
                           int attend, String labName, int presentation) {
        super(number, name, grade, dept, kor, eng, math, attend);
        this.labName = labName;
        this.presentation = presentation;
    }

    @Override
    public String getStudentType() {
        return studentType;
    }

    public void setLabName(String labName) {
        this.labName = labName;
    }

    public void setPresentation(int presentation) {
        this.presentation = presentation;
    }

    @Override
    public boolean scholar() {
        return getAverage()>=85 && getAttend()>=16 && presentation>=1;
    }

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println("학생 유형 : " + studentType);
        System.out.println("연구실명 : " + labName);
        System.out.println("논문 발표 횟수 : " + presentation);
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
        System.out.println("7. 연구실명");
        System.out.println("8. 논문 발표 횟수");
        System.out.println("=========================");
        System.out.print("선택 : ");
    }
}
