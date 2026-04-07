package kr.ac.kopo.ctc.aisw.kopo01;

class Contract extends kr.ac.kopo.ctc.aisw.kopo01.Employee {
    private double hourlyRate;
    private int hoursWorked;

    Contract(String Name, int age, String department, double hourlyRate, int hoursWorked) {
        super(Name, age, department);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calcSalary() {
        return hourlyRate * hoursWorked / 10000;
    }

    @Override
    public String getType() { return "계약직"; }

    @Override
    public void print() {
        System.out.printf("[%s] %s | %d세 | %s | 시급: %.0f원 | 월급: %.4f만원%n",
                getType(), getName(), getAge(), getDepartment(), hourlyRate, calcSalary());
    }
}