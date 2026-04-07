package kr.ac.kopo.ctc.aisw.kopo01;

class FullTime extends kr.ac.kopo.ctc.aisw.kopo01.Employee {
    private double annualSalary;

    FullTime(String name, int age, String department, double annualSalary) {
        super(name, age, department);
        this.annualSalary = annualSalary;
    }

    @Override
    public double calcSalary() { return annualSalary / 12; }

    @Override
    public String getType() { return "정규직"; }

    @Override
    public void print() {
        System.out.printf("[%s] %s | %d세 | %s | 월급: %.0f만원 | 연봉: %.0f만원%n",
                getType(), getName(), getAge(), getDepartment(), calcSalary(), annualSalary);
    }
}