package kr.ac.kopo.ctc.aisw.kopo01;

interface Printable {
    void print();
}

abstract class Employee implements Printable {
    private String Name;
    private int age;
    private String department;
    private static int totalCount = 0;

    // 기본 생성자
    public Employee() {
        this.Name = "아무개";
        this.age = 0;
        this.department = "아무부";
        totalCount++;
    }

    // 매개변수 생성자 (salary 제거 — 자식이 각자 관리)
    public Employee(String Name, int age, String department) {
        this.Name = Name;
        this.age = (age > 0) ? age : 0;
        this.department = department;
        totalCount++;
    }

    // abstract 메서드 — 자식이 반드시 구현
    public abstract double calcSalary();
    public abstract String getType();

    // getter
    public String getName() { return Name; }
    public int getAge() { return age; }
    public String getDepartment() { return department; }
    public static int getTotalCount() { return totalCount; }

    // setter + 검증
    public void setAge(int age) {
        if (age < 0 || age > 150) {
            System.out.println("잘못된 나이: " + age + " ▶▶ 무시");
            return;
        }
        this.age = age;
    }
}