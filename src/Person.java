public class Person {

    private int number;
    private String name;

    public void printInfo() {
        System.out.println("==========================");
        System.out.println("학번 : " + number);
        System.out.println("이름 : " + name);
    }

    public Person(int number, String name) {
        this.number = number;
        this.name = name;
    }

    public int getNumber() {
        return number;
    }

    public String getName() {
        return name;
    }

}
