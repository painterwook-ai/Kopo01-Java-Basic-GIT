package kr.ac.kopo.ctc.aisw.kopo01;

class Intern extends kr.ac.kopo.ctc.aisw.kopo01.Employee {
    private double stipend;

    Intern(String Name, int age, String department, double stipend) {
        super(Name, age, department);
        this.stipend = stipend;
    }

    @Override
    public double calcSalary() { return stipend; }

    @Override
    public String getType() { return "인턴"; }

    @Override
    public void print() {
        System.out.printf("[%s] %s | %d세 | %s | 수당: %.0f만원%n",
                getType(), getName(), getAge(), getDepartment(), stipend);
    }
}