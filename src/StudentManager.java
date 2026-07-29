import java.util.Scanner;
public class StudentManager {
    Scanner sc = new Scanner(System.in);
    private final int MAX_STUDENT = 10;
    private final String[] DEPT = {"경영", "컴공", "영문", "생물"};
    Student[] stu = new Student[MAX_STUDENT];
    private int studentCount = 0;

    public int selectMenu(int menu) {
        return menu;
    }

    public void addStudent() {
        if (studentCount >= MAX_STUDENT) {
            System.out.println("더 이상 등록할 수 없습니다");
            return;
        }
        Menu.studentType();
        int type = sc.nextInt();
        System.out.print("학번 : ");
        int number = sc.nextInt();
        for(int i = 0; i < studentCount; i++) {
            if(stu[i].getNumber() == number) {
                System.out.println("이미 등록된 번호입니다");
                return;
            }
        }
        System.out.print("이름 : ");
        String name = sc.next();
        System.out.print("학년 : ");
        int grade = sc.nextInt();
        System.out.print("학과 : ");
        String dept = sc.next();
        System.out.print("국어 점수 : ");
        int kor = sc.nextInt();
        System.out.print("영어 점수 : ");
        int eng = sc.nextInt();
        System.out.print("수학 점수 : ");
        int math = sc.nextInt();
        System.out.print("출석 일수 : ");
        int attend = sc.nextInt();
        if (type == 1) {
            System.out.print("동아리명 : ");
            String clubName = sc.next();
            System.out.print("전공 이수 학점 : ");
            int majorCredit = sc.nextInt();
            stu[studentCount++] = new UndergraduateStudent(number, name, grade, dept, kor, eng, math,
                    attend, clubName, majorCredit);
        } else if (type == 2) {
            System.out.print("연구실명 : ");
            String labName = sc.next();
            System.out.print("논문 발표 횟수 : ");
            int presentation = sc.nextInt();
            stu[studentCount++] = new GraduateStudent(number, name, grade, dept, kor, eng, math,
                    attend, labName, presentation);
        } else if (type == 3) {
            System.out.print("출신 국가 : ");
            String originCountry = sc.next();
            System.out.print("한국어 등급 : ");
            int koreanLevel = sc.nextInt();
            stu[studentCount++] = new ExchangeStudent(number, name, grade, dept, kor, eng, math,
                    attend, originCountry, koreanLevel);
        }
        System.out.println("학생 등록이 완료되었습니다");
    }

    public void printAllStudentInfo() {
        if(studentCount == 0) {
            System.out.println("등록된 학생이 없습니다");
            return;
        }
        for(int i = 0; i <studentCount; i++) {
            stu[i].printInfo();
        }
    }

    public void findStudentByNumber() {
        System.out.print("학번 : ");
        int number = sc.nextInt();
        for(int i = 0; i < studentCount; i++) {
            if(stu[i].getNumber() == number) {
                stu[i].printInfo();
                return;
            }
        }
        System.out.println("해당 학생을 찾을 수 없습니다");
    }

    public void findStudentByName() {
        int count = 0;
        System.out.print("이름 : ");
        String name = sc.next();
        for(int i = 0; i < studentCount; i++) {
            if(stu[i].getName().equals(name)) {
                stu[i].printInfo();
                count++;
            }
        }
        if(count == 0) {
            System.out.println("해당 학생을 찾을 수 없습니다");
        }
    }

    public void updateInfo() {
        System.out.print("학번 : ");
        int number = sc.nextInt();
        for(int i = 0; i < studentCount; i++) {
            if(stu[i].getNumber() == number) {
                System.out.println("found");
                stu[i].updateInfoMenu();
                int menu = sc.nextInt();
                switch(menu) {
                    case 1:
                        System.out.print("학년 : ");
                        int grade = sc.nextInt();
                        stu[i].setGrade(grade);
                        break;
                    case 2:
                        System.out.print("학과 : ");
                        String dept = sc.next();
                        stu[i].setDept(dept);
                        break;
                    case 3:
                        System.out.print("국어 점수 : ");
                        int kor = sc.nextInt();
                        stu[i].setKor(kor);
                        break;
                    case 4:
                        System.out.print("영어 점수 : ");
                        int eng = sc.nextInt();
                        stu[i].setEng(eng);
                        break;
                    case 5:
                        System.out.print("수학 점수 : ");
                        int math = sc.nextInt();
                        stu[i].setMath(math);
                        break;
                    case 6:
                        System.out.print("출석 일수 : ");
                        int attend = sc.nextInt();
                        stu[i].setAttend(attend);
                        break;
                    case 7:
                        if(stu[i] instanceof UndergraduateStudent) {
                            System.out.print("동아리명 : ");
                            String clubName = sc.next();
                            ((UndergraduateStudent) stu[i]).setClubName(clubName);
                        }
                        else if(stu[i] instanceof  GraduateStudent) {
                            System.out.print("연구실명 : ");
                            String labName = sc.next();
                            ((GraduateStudent) stu[i]).setLabName(labName);
                        }
                        else if(stu[i] instanceof ExchangeStudent) {
                            System.out.print("출신 국가 : ");
                            String originCountry = sc.next();
                            ((ExchangeStudent) stu[i]).setOriginCountry(originCountry);
                        }
                        break;
                    case 8:
                        if(stu[i] instanceof UndergraduateStudent) {
                            System.out.print("전공 이수 학점 : ");
                            int majorCredit = sc.nextInt();
                            ((UndergraduateStudent) stu[i]).setMajorCredit(majorCredit);
                        }
                        else if(stu[i] instanceof  GraduateStudent) {
                            System.out.print("논문 발표 횟수 : ");
                            int presentation = sc.nextInt();
                            ((GraduateStudent) stu[i]).setPresentation(presentation);
                        }
                        else if(stu[i] instanceof ExchangeStudent) {
                            System.out.print("한국어 등급 : ");
                            int koreanLevel = sc.nextInt();
                            ((ExchangeStudent) stu[i]).setKoreanLevel(koreanLevel);
                        }
                        break;
                }
                stu[i].scholar();
                System.out.println("수정이 완료되었습니다");
                return;
            }
        }
        System.out.println("해당 학생을 찾을 수 없습니다");
    }

    public void deleteStudent() {
        System.out.print("학번 : ");
        int number = sc.nextInt();
        for(int i = 0; i < studentCount; i++) {
            if(stu[i].getNumber() == number) {
                for(int j = i; j <studentCount-1; j++) {
                    stu[j] = stu[j+1];
                }
            }
            stu[studentCount-1] = null;
            studentCount--;
            System.out.println("학생 삭제가 완료되었습니다");
            return;
        }
        System.out.println("해당 학생을 찾을 수 없습니다");
    }

    public void allStudentTypeTotalAvg() {
        if(stu[0] == null) {
            System.out.println("등록된 학생이 없습니다");
        }
        for(int i = 0; i < studentCount; i++) {
            System.out.println(stu[i].getName() + " / " + stu[i].getStudentType() + " = 총점 : " +
                    stu[i].getTotal() + ", 평균 : " + stu[i].getAverage());
        }
    }

    public void overallAverage() {
        if(stu[0] == null) {
            System.out.println("등록된 학생이 없습니다");
            return;
        }
        double sum = 0;
        double count = 0;
        for(int i = 0; i < studentCount; i++) {
            sum += stu[i].getAverage();
            count++;
        }
        System.out.println("전체 학생 평균 : " + sum/count);
    }

    public void bestAverage() {
        if(stu[0] == null) {
            System.out.println("등록된 학생이 없습니다");
        }
        double max = 0;
        for(int i = 0; i < studentCount; i++) {
            if(stu[i].getAverage() > max) {
                max = stu[i].getAverage();
            }
        }
        for(int i = 0; i < studentCount; i++) {
            if(stu[i].getAverage() == max) {
                stu[i].printInfo();
            }
        }
    }

    public void findStudentByDept() {
        int count = 0;
        System.out.print("학과 : ");
        String dept = sc.next();
        for(int i = 0; i < studentCount; i++) {
            if(stu[i].getDept().equals(dept)) {
                stu[i].printInfo();
                count++;
            }
        }
        if(count == 0) {
            System.out.println("해당 학과 학생이 없습니다");
        }
    }

    public void findStudentByGrade() {
        int count = 0;
        System.out.print("학년 : ");
        int grade = sc.nextInt();
        for(int i = 0; i < studentCount; i++) {
            if(stu[i].getGrade() == grade) {
                stu[i].printInfo();
                count++;
            }
        }
        if(count == 0) {
            System.out.println("해당 학년 학생이 없습니다");
        }
    }

    public void findStudentByType() {
        int count = 0;
        System.out.print("학생 유형 : ");
        String type = sc.next();
        for(int i = 0; i < studentCount; i++) {
            if(stu[i].getStudentType().equals(type)) {
                stu[i].printInfo();
                count ++;
            }
        }
        if(count == 0) {
            System.out.println("해당 유형의 학생을 찾을 수 없습니다");
        }
    }

    public void lowAttendance() {
        int count = 0;
        for(int i = 0; i < studentCount; i++) {
            if(stu[i].getAttend() < 15) {
                stu[i].printInfo();
                count++;
            }
        }
        if(count == 0) {
            System.out.println("출석 미달 학생이 없습니다");
        }
    }

    public void scholarStudent() {
        int count = 0;
        for(int i = 0; i < studentCount; i++) {
            if(stu[i].scholar() == true) {
                stu[i].printInfo();
            }
        }
        if(count == 0) {
            System.out.println("장학생이 없습니다");
        }
    }

    public void countScholarByType() {
        int[] count = new int[3];
        for(int i = 0; i < studentCount; i++) {
            if(stu[i] instanceof UndergraduateStudent && stu[i].scholar() == true) {
                count[0]++;
            }
            else if(stu[i] instanceof GraduateStudent && stu[i].scholar() == true) {
                count[1]++;
            }
            else if(stu[i] instanceof ExchangeStudent && stu[i].scholar() == true) {
                count[2]++;
            }
        }
        System.out.println("학부생 장학생 수 : " + count[0] + "명");
        System.out.println("대학원생 장학생 수 : " + count[1] + "명");
        System.out.println("교환학생 장학생 수 : " + count[2] + "명");
    }

    public void sortByAverage() {
        if(stu[0] == null) {
            System.out.println("등록된 학생이 없습니다");
            return;
        }
        Student[] copy = new Student[MAX_STUDENT];
        for(int i = 0; i < studentCount; i++) {
            copy[i] = stu[i];
        }
        for(int i = 0; i < studentCount-1; i++) {
            for(int j = i; j < studentCount; j++) {
                if(copy[i].getAverage() < copy[j].getAverage()) {
                    Student tmp = copy[i];
                    copy[i] = copy[j];
                    copy[j] = tmp;
                }
            }
        }
        for(int i = 0; i < studentCount; i++) {
            copy[i].printInfo();
        }
    }

    public void sortByName() {
        if(stu[0] == null) {
            System.out.println("등록된 학생이 없습니다");
            return;
        }
        Student[] copy = new Student[MAX_STUDENT];
        for(int i = 0; i < studentCount; i++) {
            copy[i] = stu[i];
        }
        for(int i = 0; i < studentCount-1; i++) {
            for(int j = i; j < studentCount; j++) {
                if(copy[i].getName().compareTo(stu[j].getName()) > 0) {
                    Student tmp = copy[i];
                    copy[i] = copy[j];
                    copy[j] = tmp;
                }
            }
        }
        for(int i = 0; i < studentCount; i++) {
            copy[i].printInfo();
        }
    }

    public void averageByDept() {
        if(stu[0] == null) {
            System.out.println("등록된 학생이 없습니다");
            return;
        }
        double[] sum = new double[DEPT.length];
        double[] count = new double[DEPT.length];
        for(int i = 0; i < studentCount; i++) {
            for(int j = 0; j < DEPT.length; j++) {
            if(stu[i].getDept().equals(DEPT[j])) {
                sum[j] += stu[i].getAverage();
                count[j]++;
            }
            }
        }
        for(int i = 0; i < DEPT.length; i++) {
            if(sum[i] != 0) {
                System.out.println(DEPT[i] + "과 평균 : " + sum[i] / count[i]);
            }
        }
    }

    public void averageByType() {
        double[] sum = new double[3];
        double[] count = new double[3];
        for(int i = 0; i < studentCount; i++) {
            if(stu[i] instanceof UndergraduateStudent) {
                sum[0] += stu[i].getAverage();
                count[0]++;
            }
            else if(stu[i] instanceof GraduateStudent) {
                sum[1] += stu[i].getAverage();
                count[1]++;
            }
            else if(stu[i] instanceof ExchangeStudent) {
                sum[2] += stu[i].getAverage();
                count[2]++;
            }
        }
        System.out.println("학부생 평균 : " + sum[0]/count[0]);
        System.out.println("대학원생 평균 : " + sum[1]/count[1]);
        System.out.println("교환학생 평균 : " +sum[2]/count[2]);
    }

    public void bestAttendance() {
        if(stu[0] == null) {
            System.out.println("등록된 학생이 없습니다");
            return;
        }
        int best = 0;
        for(int i = 0; i < studentCount; i++) {
            if(stu[i].getAttend() > best) {
                best = stu[i].getAttend();
            }
        }
        for(int i = 0; i < studentCount; i++) {
            if(stu[i].getAttend() == best) {
                stu[i].printInfo();
            }
        }
    }

    public void printAll() {
        for(int i = 0;i < studentCount; i++) {
            Student student = stu[i];
            student.printInfo();
        }
    }
}
