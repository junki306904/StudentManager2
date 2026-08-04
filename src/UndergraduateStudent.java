public class UndergraduateStudent extends Student{

    private String clubName;
    private int majorCredit;
    private final String studentType = "학부생";


    public UndergraduateStudent(int number, String name, int grade, String dept, int kor, int eng, int math,
                                int attend, String clubName, int majorCredit) {
        super(number, name, grade, dept, kor, eng, math, attend);
        this.clubName = clubName;
        this.majorCredit = majorCredit;
    }

    @Override
    public String getStudentType() {
        return studentType;
    }

    @Override
    public boolean scholar() {
        return getAverage()>=90 && getAttend()>=18 && majorCredit>=15;
    }

    public void setClubName(String clubName) {
        this.clubName = clubName;
    }

    public void setMajorCredit(int majorCredit) {
        this.majorCredit = majorCredit;
    }

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println("학생 유형 : " + studentType);
        System.out.println("동아리명 : " + clubName);
        System.out.println("전공 이수 학점 : " + majorCredit);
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
        System.out.println("7. 동아리명");
        System.out.println("8. 전공 이수 학점");
        System.out.println("=========================");
        System.out.print("선택 : ");
    }
}
