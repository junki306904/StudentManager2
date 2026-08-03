public class MainProgram {
    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        InputMenu menu = new InputMenu();
        boolean run = true;

        while(run) {
            int inputMenu = menu.inputMainMenu();
            switch(inputMenu) {
                case 1:
                    manager.addStudent(menu);
                    break;
                case 2:
                    manager.printAllStudentInfo();
                    break;
                case 3:
                    manager.findStudentByNumber(menu);
                    break;
                case 4:
                    manager.findStudentByName(menu);
                    break;
                case 5:
                    manager.updateInfo(menu);
                    break;
                case 6:
                    manager.deleteStudent(menu);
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
                    manager.findStudentByDept(menu);
                    break;
                case 11:
                    manager.findStudentByGrade(menu);
                    break;
                case 12:
                    manager.findStudentByType(menu);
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
