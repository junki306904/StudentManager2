import java.util.Scanner;

public class InputMenu {
    Scanner sc = new Scanner(System.in);

    public int inputMainMenu() {
        System.out.println("================================");
        System.out.println("상속 기반 학생 정보 관리 프로그램");
        System.out.println("================================");
        System.out.println("2. 전체 학생 조회");
        System.out.println("2. 전체 학생 조회");
        System.out.println("3. 학번으로 학생 검색");
        System.out.println("4. 이름으로 학생 검색");
        System.out.println("5. 학생 정보 수정");
        System.out.println("6. 학생 삭제");
        System.out.println("7. 학생별 총점 및 평균 출력");
        System.out.println("8. 전체 학생 평균 출력");
        System.out.println("9. 최고 평균 학생 출력");
        System.out.println("10. 학과별 학생 조회");
        System.out.println("11. 학년별 학생 조회");
        System.out.println("12. 학생 유형별 조회");
        System.out.println("13. 출석 미달 학생 조회");
        System.out.println("14. 장학생 조회");
        System.out.println("15. 학생 유형별 장학생 수 출력");
        System.out.println("16. 평균 점수 순으로 정렬하여 출력");
        System.out.println("17. 이름 오름차순 정렬하여 출력");
        System.out.println("18. 학과별 평균 점수 출력");
        System.out.println("19. 학생 유형별 평균 점수 출력");
        System.out.println("20. 출석일수 가장 높은 학생 출력");
        System.out.println("21. 부모 타입으로 전체 학생 출력");
        System.out.println("22. 종료");
        System.out.println("================================");
        System.out.print("메뉴 선택 : ");
        return sc.nextInt();
    }

    public int inputStudentType() {
        System.out.println("================================");
        System.out.println("학생 유형을 선택하세요");
        System.out.println("================================");
        System.out.println("1. 학부생");
        System.out.println("2. 대학원생");
        System.out.println("3. 교환학생");
        System.out.println("================================");
        System.out.print("선택 : ");
        return sc.nextInt();
    }

    public int inputStudentNumber() {
        System.out.println("학번 : ");
        return sc.nextInt();
    }

    public String inputName() {
        System.out.print("이름 : ");
        return sc.next();
    }
    public int inputGrade() {
        System.out.print("학년 : ");
        return sc.nextInt();
    }
    public String inputDept() {
        System.out.print("학과 : ");
        return sc.next();
    }

    public int inputKor() {
        System.out.print("국어 점수 : ");
        return sc.nextInt();
    }

    public int inputEng() {
        System.out.print("영어 점수 : ");
        return sc.nextInt();
    }

    public int inputMath() {
        System.out.print("수학 점수 : ");
        return sc.nextInt();
    }

    public int inputAttend() {
        System.out.print("출석 일수 : ");
        return sc.nextInt();
    }

    public String inputClubName() {
        System.out.print("동아리명 : ");
        return sc.next();
    }

    public int inputMajorCredit() {
        System.out.print("전공 이수 학점 : ");
        return sc.nextInt();
    }

    public String inputLabName() {
        System.out.print("연구실명 : ");
        return sc.next();
    }

    public int inputPresentation() {
        System.out.println("논문 발표 횟수 : ");
        return sc.nextInt();
    }

    public String inputOrigin() {
        System.out.print("출신 국가 : ");
        return sc.next();
    }

    public int inputKorLevel() {
        System.out.print("한국어 등급 : ");
        return sc.nextInt();
    }

    public int inputNumber() {
        return sc.nextInt();
    }

    public String inputType() {
        System.out.print("학생 유형 : ");
        return sc.next();
    }
}
