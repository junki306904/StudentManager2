import java.util.*;

public class StudentManager {
    private final ArrayList<Student> stu = new ArrayList<>();
    private final String[] DEPT = {"컴공", "경영", "영문"};

    public void addStudent(InputMenu menu) {
        int type = menu.inputStudentType();
        int number = menu.inputStudentNumber();
        for (Student student : stu) {
            if (student.getNumber() == number) {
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
        if (stu.isEmpty()) {
            System.out.println("등록된 학생이 없습니다");
            return;
        }
        for (Student student : stu) {
            student.printInfo();
        }
    }

    public void findStudentByNumber(InputMenu menu) {
        int number = menu.inputStudentNumber();
        for (Student student : stu) {
            if (student.getNumber() == number) {
                student.printInfo();
                return;
            }
        }
        System.out.println("해당 학생을 찾을 수 없습니다");
    }

    public void findStudentByName(InputMenu menu) {
        int count = 0;
        String name = menu.inputName();
        for (Student student : stu) {
            if (student.getName().equals(name)) {
                student.printInfo();
                count++;
            }
        }
        if (count == 0) {
            System.out.println("해당 학생을 찾을 수 없습니다");
        }
    }

    public void updateInfo(InputMenu menu) {
        int number = menu.inputStudentNumber();
        for (Student student : stu) {
            if (student.getNumber() == number) {

                student.updateInfoMenu();
                int num = menu.inputNumber();
                switch (num) {
                    case 1:
                        int grade = menu.inputGrade();
                        student.setGrade(grade);
                        break;
                    case 2:
                        String dept = menu.inputDept();
                        student.setDept(dept);
                        break;
                    case 3:
                        int kor = menu.inputKor();
                        student.setKor(kor);
                        break;
                    case 4:
                        int eng = menu.inputEng();
                        student.setKor(eng);
                        break;
                    case 5:
                        int math = menu.inputMath();
                        student.setKor(math);
                        break;
                    case 6:
                        int attend = menu.inputAttend();
                        student.setKor(attend);
                        break;
                    case 7:
                        if (student instanceof UndergraduateStudent undergraduateStudent) {
                            String club = menu.inputClubName();
                            undergraduateStudent.setClubName(club);
                        } else if (student instanceof GraduateStudent graduateStudent) {
                            String lab = menu.inputLabName();
                            graduateStudent.setLabName(lab);
                        } else if (student instanceof ExchangeStudent exchangeStudent) {
                            String origin = menu.inputOrigin();
                            exchangeStudent.setOriginCountry(origin);
                        }
                        break;
                    case 8:
                        if (student instanceof UndergraduateStudent) {
                            int major = menu.inputMajorCredit();
                            ((UndergraduateStudent) student).setMajorCredit(major);
                        } else if (student instanceof GraduateStudent) {
                            int pst = menu.inputPresentation();
                            ((GraduateStudent) student).setPresentation(pst);
                        } else if (student instanceof ExchangeStudent) {
                            int korLevel = menu.inputKorLevel();
                            ((ExchangeStudent) student).setKoreanLevel(korLevel);
                        }
                        break;
                }
                student.scholar();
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
        if (stu.isEmpty()) {
            System.out.println("등록된 학생이 없습니다");
            return;
        }
        for (Student student : stu) {
            System.out.println(student.getName() + " / " + student.getStudentType() + " = 총점 : " +
                    student.getTotal() + ", 평균 : " + student.getAverage());
        }
    }

    public void overallAverage() {
        if (stu.isEmpty()) {
            System.out.println("등록된 학생이 없습니다");
            return;
        }
        double sum = 0;
        double count = 0;
        for (Student student : stu) {
            sum += student.getAverage();
            count++;
        }
        System.out.println("전체 학생 평균 : " + sum / count);
    }

    public void bestAverage() {
        if (stu.isEmpty()) {
            System.out.println("등록된 학생이 없습니다");
        }
        double max = 0;
        for (Student student : stu) {
            if (student.getAverage() > max) {
                max = student.getAverage();
            }
        }
        for (Student student : stu) {
            if (student.getAverage() == max) {
                student.printInfo();
            }
        }
    }

    public void findStudentByDept(InputMenu menu) {
        int count = 0;
        String dept = menu.inputDept();
        for (Student student : stu) {
            if (student.getDept().equals(dept)) {
                student.printInfo();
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
        for (Student student : stu) {
            if (student.getGrade() == grade) {
                student.printInfo();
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
        for (Student student : stu) {
            if (student.getStudentType().equals(type)) {
                student.printInfo();
                count++;
            }
        }
        if (count == 0) {
            System.out.println("해당 유형의 학생을 찾을 수 없습니다");
        }
    }

    public void lowAttendance() {
        int count = 0;
        for (Student student : stu) {
            if (student.getAttend() < 15) {
                student.printInfo();
                count++;
            }
        }
        if (count == 0) {
            System.out.println("출석 미달 학생이 없습니다");
        }
    }

    public void scholarStudent() {
        int count = 0;
        for (Student student : stu) {
            if (student.scholar()) {
                student.printInfo();
                count++;
            }
        }
        if (count == 0) {
            System.out.println("장학생이 없습니다");
        }
    }

    public void countScholarByType() {
        int[] count = new int[3];
        for (Student student : stu) {
            if (student instanceof UndergraduateStudent && student.scholar()) {
                count[0]++;
            } else if (student instanceof GraduateStudent && student.scholar()) {
                count[1]++;
            } else if (student instanceof ExchangeStudent && student.scholar()) {
                count[2]++;
            }
        }
        System.out.println("학부생 장학생 수 : " + count[0] + "명");
        System.out.println("대학원생 장학생 수 : " + count[1] + "명");
        System.out.println("교환학생 장학생 수 : " + count[2] + "명");
    }

    public void sortByAvg() {
        stu.sort(new Comparator<Student>() {
            @Override
            public int compare(Student o1, Student o2) {
                return Double.compare(o2.getAverage(), o1.getAverage());
            }
        });
        for(Student student : stu) {
            student.printInfo();
        }
    }

    public void sortByName() {
       stu.sort(new Comparator<Student>() {
           @Override
           public int compare(Student o1, Student o2) {
               return o1.getName().compareTo(o2.getName());
           }
       });
       for(Student student : stu) {
           student.printInfo();
       }
    }


    public void averageByDept() {
        if (stu.isEmpty()) {
            System.out.println("등록된 학생이 없습니다");
            return;
        }
        double[] sum = new double[DEPT.length];
        double[] count = new double[DEPT.length];
        for (Student student : stu) {
            for (int j = 0; j < DEPT.length; j++) {
                if (student.getDept().equals(DEPT[j])) {
                    sum[j] += student.getAverage();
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

    public void averageByType() {
        double[] sum = new double[3];
        double[] count = new double[3];
        for (Student student : stu) {
            if (student instanceof UndergraduateStudent) {
                sum[0] += student.getAverage();
                count[0]++;
            } else if (student instanceof GraduateStudent) {
                sum[1] += student.getAverage();
                count[1]++;
            } else if (student instanceof ExchangeStudent) {
                sum[2] += student.getAverage();
                count[2]++;
            }
        }
        System.out.println("학부생 평균 : " + sum[0] / count[0]);
        System.out.println("대학원생 평균 : " + sum[1] / count[1]);
        System.out.println("교환학생 평균 : " + sum[2] / count[2]);
    }

    public void bestAttendance() {
        if (stu.isEmpty()) {
            System.out.println("등록된 학생이 없습니다");
            return;
        }
        int best = 0;
        for (Student student : stu) {
            if (student.getAttend() > best) {
                best = student.getAttend();
            }
        }
        for (Student student : stu) {
            if (student.getAttend() == best) {
                student.printInfo();
            }
        }
    }

    public void printAll() {
        for (Student student : stu) {
            student.printInfo();
        }
    }
}
