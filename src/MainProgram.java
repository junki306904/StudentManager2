import java.util.Scanner;
public class MainProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();
        boolean run = true;

        while(run) {
            Menu.mainMenu();
            switch(manager.selectMenu(sc.nextInt())) {
                case 1:
                    manager.addStudent();
                    break;
                case 2:
                    manager.printAllStudentInfo();
                    break;
                case 3:
                    manager.findStudentByNumber();
                    break;
                case 4:
                    manager.findStudentByName();
                    break;
                case 5:
                    manager.updateInfo();
                    break;
                case 6:
                    manager.deleteStudent();
                    break;
                case 7:
                    manager.allStudentTypeTotalAvg();
                    break;
                case 8:
                    manager.overallAverage();
                    break;
                case 9:
                    manager.bestAverage();
                    break;
                case 10:
                    manager.findStudentByDept();
                    break;
                case 11:
                    manager.findStudentByGrade();
                    break;
                case 12:
                    manager.findStudentByType();
                    break;
                case 13:
                    manager.lowAttendance();
                    break;
                case 14:
                    manager.scholarStudent();
                    break;
                case 15:
                    manager.countScholarByType();
                    break;
                case 16:
                    manager.sortByAverage();
                    break;
                case 17:
                    manager.sortByName();
                    break;
                case 18:
                    manager.averageByDept();
                    break;
                case 19:
                    manager.averageByType();
                    break;
                case 20:
                    manager.bestAttendance();
                    break;
                case 21:
                    manager.printAll();
                    break;
                case 22:
                    System.out.println("프로그램을 종료합니다");
                    run = false;
            }
        }
    }
}
