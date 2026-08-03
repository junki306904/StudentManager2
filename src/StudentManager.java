import java.util.*;

public class StudentManager {
    private ArrayList<Student> stu = new ArrayList<>();
    private final String[] DEPT = {"컴공", "경영", "영문"};

    public void addStudent(InputMenu menu) {
        int type = menu.inputStudentType();
        int number = menu.inputStudentNumber();
        for (int i = 0; i < stu.size(); i++) {
            if (stu.get(i).getNumber() == number) {
                System.out.println("이미 등록된 번호입니다");
                return;
            }
        }
        String name = menu.inputName();
        int grade = menu.inputGrade();
        String dept = menu.inputDept();
        int kor = menu.inputKor();
        int eng = menu.inputEng();
        int math = menu.inputMath();
        int attend = menu.inputAttend();
        if (type == 1) {
            String club = menu.inputClubName();
            int mc = menu.inputMajorCredit();
            stu.add(new UndergraduateStudent(number, name, grade, dept, kor, eng, math, attend, club, mc));
        } else if (type == 2) {
            String labName = menu.inputLabName();
            int pst = menu.inputPresentation();
            stu.add(new GraduateStudent(number, name, grade, dept, kor, eng, math, attend, labName, pst));
        } else if (type == 3) {
            String origin = menu.inputOrigin();
            int korLevel = menu.inputKorLevel();
            stu.add(new ExchangeStudent(number, name, grade, dept, kor, eng, math, attend, origin, korLevel));
        }
        System.out.println("학생 등록이 완료되었습니다");
    }

    public void printAllStudentInfo() {
        if (stu.size() == 0) {
            System.out.println("등록된 학생이 없습니다");
            return;
        }
        for (int i = 0; i < stu.size(); i++) {
            stu.get(i).printInfo();
        }
    }

    public void findStudentByNumber(InputMenu menu) {
        int number = menu.inputStudentNumber();
        for (int i = 0; i < stu.size(); i++) {
            if (stu.get(i).getNumber() == number) {
                stu.get(i).printInfo();
                return;
            }
        }
        System.out.println("해당 학생을 찾을 수 없습니다");
    }

    public void findStudentByName(InputMenu menu) {
        int count = 0;
        String name = menu.inputName();
        for (int i = 0; i < stu.size(); i++) {
            if (stu.get(i).getName().equals(name)) {
                stu.get(i).printInfo();
                count++;
            }
        }
        if (count == 0) {
            System.out.println("해당 학생을 찾을 수 없습니다");
        }
    }

    public void updateInfo(InputMenu menu) {
        int number = menu.inputStudentNumber();
        for (int i = 0; i < stu.size(); i++) {
            if (stu.get(i).getNumber() == number) {

                stu.get(i).updateInfoMenu();
                int num = menu.inputNumber();
                switch (num) {
                    case 1:
                        int grade = menu.inputGrade();
                        stu.get(i).setGrade(grade);
                        break;
                    case 2:
                        String dept = menu.inputDept();
                        stu.get(i).setDept(dept);
                        break;
                    case 3:
                        int kor = menu.inputKor();
                        stu.get(i).setKor(kor);
                        break;
                    case 4:
                        int eng = menu.inputEng();
                        stu.get(i).setKor(eng);
                        break;
                    case 5:
                        int math = menu.inputMath();
                        stu.get(i).setKor(math);
                        break;
                    case 6:
                        int attend = menu.inputAttend();
                        stu.get(i).setKor(attend);
                        break;
                    case 7:
                        if (stu.get(i) instanceof UndergraduateStudent) {
                            String club = menu.inputClubName();
                            ((UndergraduateStudent) stu.get(i)).setClubName(club);
                        } else if (stu.get(i) instanceof GraduateStudent) {
                            String lab = menu.inputLabName();
                            ((GraduateStudent) stu.get(i)).setLabName(lab);
                        } else if (stu.get(i) instanceof ExchangeStudent) {
                            String origin = menu.inputOrigin();
                            ((ExchangeStudent) stu.get(i)).setOriginCountry(origin);
                        }
                        break;
                    case 8:
                        if (stu.get(i) instanceof UndergraduateStudent) {
                            int major = menu.inputMajorCredit();
                            ((UndergraduateStudent) stu.get(i)).setMajorCredit(major);
                        } else if (stu.get(i) instanceof GraduateStudent) {
                            int pst = menu.inputPresentation();
                            ((GraduateStudent) stu.get(i)).setPresentation(pst);
                        } else if (stu.get(i) instanceof ExchangeStudent) {
                            int korLevel = menu.inputKorLevel();
                            ((ExchangeStudent) stu.get(i)).setKoreanLevel(korLevel);
                        }
                        break;
                }
                stu.get(i).scholar();
                System.out.println("수정이 완료되었습니다");
                return;
            }
        }
        System.out.println("해당 학생을 찾을 수 없습니다");
    }

    public void deleteStudent(InputMenu menu) {
        int number = menu.inputNumber();
        for (int i = 0; i < stu.size(); i++) {
            if (stu.get(i).getNumber() == number) {
                stu.remove(i);
                System.out.println("학생 삭제가 완료되었습니다");
                return;
            }
        }
        System.out.println("해당 학생을 찾을 수 없습니다");
    }

    public void allStudentTypeTotalAvg() {
        if (stu.size() == 0) {
            System.out.println("등록된 학생이 없습니다");
            return;
        }
        for (int i = 0; i < stu.size(); i++) {
            System.out.println(stu.get(i).getName() + " / " + stu.get(i).getStudentType() + " = 총점 : " +
                    stu.get(i).getTotal() + ", 평균 : " + stu.get(i).getAverage());
        }
    }

    public void overallAverage() {
        if (stu.size() == 0) {
            System.out.println("등록된 학생이 없습니다");
            return;
        }
        double sum = 0;
        double count = 0;
        for (int i = 0; i < stu.size(); i++) {
            sum += stu.get(i).getAverage();
            count++;
        }
        System.out.println("전체 학생 평균 : " + sum / count);
    }

    public void bestAverage() {
        if (stu.size() == 0) {
            System.out.println("등록된 학생이 없습니다");
        }
        double max = 0;
        for (int i = 0; i < stu.size(); i++) {
            if (stu.get(i).getAverage() > max) {
                max = stu.get(i).getAverage();
            }
        }
        for (int i = 0; i < stu.size(); i++) {
            if (stu.get(i).getAverage() == max) {
                stu.get(i).printInfo();
            }
        }
    }

    public void findStudentByDept(InputMenu menu) {
        int count = 0;
        String dept = menu.inputDept();
        for (int i = 0; i < stu.size(); i++) {
            if (stu.get(i).getDept().equals(dept)) {
                stu.get(i).printInfo();
                count++;
            }
        }
        if (count == 0) {
            System.out.println("해당 학과 학생이 없습니다");
        }
    }

    public void findStudentByGrade(InputMenu menu) {
        int count = 0;
        int grade = menu.inputGrade();
        for (int i = 0; i < stu.size(); i++) {
            if (stu.get(i).getGrade() == grade) {
                stu.get(i).printInfo();
                count++;
            }
        }
        if (count == 0) {
            System.out.println("해당 학년 학생이 없습니다");
        }
    }

    public void findStudentByType(InputMenu menu) {
        int count = 0;
        String type = menu.inputType();
        for (int i = 0; i < stu.size(); i++) {
            if (stu.get(i).getStudentType().equals(type)) {
                stu.get(i).printInfo();
                count++;
            }
        }
        if (count == 0) {
            System.out.println("해당 유형의 학생을 찾을 수 없습니다");
        }
    }

    public void lowAttendance() {
        int count = 0;
        for (int i = 0; i < stu.size(); i++) {
            if (stu.get(i).getAttend() < 15) {
                stu.get(i).printInfo();
                count++;
            }
        }
        if (count == 0) {
            System.out.println("출석 미달 학생이 없습니다");
        }
    }

    public void scholarStudent() {
        int count = 0;
        for (int i = 0; i < stu.size(); i++) {
            if (stu.get(i).scholar() == true) {
                stu.get(i).printInfo();
                count++;
            }
        }
        if (count == 0) {
            System.out.println("장학생이 없습니다");
        }
    }

    public void countScholarByType() {
        int[] count = new int[3];
        for (int i = 0; i < stu.size(); i++) {
            if (stu.get(i) instanceof UndergraduateStudent && stu.get(i).scholar() == true) {
                count[0]++;
            } else if (stu.get(i) instanceof GraduateStudent && stu.get(i).scholar() == true) {
                count[1]++;
            } else if (stu.get(i) instanceof ExchangeStudent && stu.get(i).scholar() == true) {
                count[2]++;
            }
        }
        System.out.println("학부생 장학생 수 : " + count[0] + "명");
        System.out.println("대학원생 장학생 수 : " + count[1] + "명");
        System.out.println("교환학생 장학생 수 : " + count[2] + "명");
    }

    public void sortByAverage() {
        for (int i = 0; i < stu.size() - 1; i++) {
            for (int j = i + 1; j < stu.size(); j++) {
                if (stu.get(i).getAverage() < stu.get(j).getAverage()) {
                    Student tmp = stu.get(i);
                    stu.set(i, stu.get(j));
                    stu.set(j, tmp);
                }
            }
        }
        for (int i = 0; i < stu.size(); i++) {
            System.out.println(stu.get(i).getName());
        }
    }

    public void sortByName() {
        for (int i = 0; i < stu.size() - 1; i++) {
            for (int j = i + 1; j < stu.size(); j++) {
                if (stu.get(i).getName().compareTo(stu.get(j).getName()) > 0) {
                    Student tmp = stu.get(i);
                    stu.set(i, stu.get(j));
                    stu.set(j, tmp);
                }
            }
        }
        for (int i = 0; i < stu.size(); i++) {
            System.out.println(stu.get(i).getName());

        }
    }


        public void averageByDept () {
            if (stu.size() == 0) {
                System.out.println("등록된 학생이 없습니다");
                return;
            }
            double[] sum = new double[DEPT.length];
            double[] count = new double[DEPT.length];
            for (int i = 0; i < stu.size(); i++) {
                for (int j = 0; j < DEPT.length; j++) {
                    if (stu.get(i).getDept().equals(DEPT[j])) {
                        sum[j] += stu.get(i).getAverage();
                        count[j]++;
                    }
                }
            }
            for (int i = 0; i < DEPT.length; i++) {
                if (sum[i] != 0) {
                    System.out.println(DEPT[i] + "과 평균 : " + sum[i] / count[i]);
                }
            }
        }

        public void averageByType () {
            double[] sum = new double[3];
            double[] count = new double[3];
            for (int i = 0; i < stu.size(); i++) {
                if (stu.get(i) instanceof UndergraduateStudent) {
                    sum[0] += stu.get(i).getAverage();
                    count[0]++;
                } else if (stu.get(i) instanceof GraduateStudent) {
                    sum[1] += stu.get(i).getAverage();
                    count[1]++;
                } else if (stu.get(i) instanceof ExchangeStudent) {
                    sum[2] += stu.get(i).getAverage();
                    count[2]++;
                }
            }
            System.out.println("학부생 평균 : " + sum[0] / count[0]);
            System.out.println("대학원생 평균 : " + sum[1] / count[1]);
            System.out.println("교환학생 평균 : " + sum[2] / count[2]);
        }

        public void bestAttendance () {
            if (stu.size() == 0) {
                System.out.println("등록된 학생이 없습니다");
                return;
            }
            int best = 0;
            for (int i = 0; i < stu.size(); i++) {
                if (stu.get(i).getAttend() > best) {
                    best = stu.get(i).getAttend();
                }
            }
            for (int i = 0; i < stu.size(); i++) {
                if (stu.get(i).getAttend() == best) {
                    stu.get(i).printInfo();
                }
            }
        }

        public void printAll () {
            for (int i = 0; i < stu.size(); i++) {
                Student student = stu.get(i);
                student.printInfo();
            }
        }
    }
