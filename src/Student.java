public class Student extends Person {

    private int grade;
    private String dept;
    private int kor;
    private int eng;
    private int math;
    private int attend;
    private String studentType;


    public Student(int number, String name, int grade, String dept, int kor, int eng, int math,
                   int attend) {
        super(number, name);
        this.grade = grade;
        this.dept = dept;
        this.kor = kor;
        this.eng = eng;
        this.math = math;
        this.attend = attend;
    }

    public String getStudentType() {
        return studentType;
    }


    public int getAttend() {
        return attend;
    }

    public void setAttend(int attend) {
        this.attend = attend;
    }

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }

    public String getDept() {
        return dept;
    }

    public void setDept(String dept) {
        this.dept = dept;
    }

    public int getKor() {
        return kor;
    }

    public void setKor(int kor) {
        this.kor = kor;
    }

    public int getEng() {
        return eng;
    }

    public void setEng(int eng) {
        this.eng = eng;
    }

    public int getMath() {
        return math;
    }

    public void setMath(int math) {
        this.math = math;
    }

    public int getTotal() {
        return kor + eng + math;
    }

    public double getAverage() {
        return getTotal() / 3.0;
    }

    public boolean scholar() {
        return false;
    }

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println("학년 : " + grade);
        System.out.println("학과 : " + dept);
        System.out.println("국어 점수 : " + kor);
        System.out.println("영어 점수 : " + eng);
        System.out.println("수학 점수 : " + math);
        System.out.println("출석 일수 : " + attend);
    }

    public void updateInfoMenu() {
        System.out.println("=========================");
        System.out.println("1. 학년");
        System.out.println("2. 학과");
        System.out.println("3. 국어 점수");
        System.out.println("4. 영어 점수");
        System.out.println("5. 수학 점수");
        System.out.println("6. 출석 일수");
    }
}
