package kr.ac.kopo.ctc.aisw.kopo01;

public class EmployeeService {

    // Employee[] 배열 전체 출력 — instanceof 없이 print() 호출
    public void printAll(kr.ac.kopo.ctc.aisw.kopo01.Employee[] employees) {
        for (kr.ac.kopo.ctc.aisw.kopo01.Employee emp : employees) {
            emp.print();
        }
    }

    // 전체 급여 합계
    public double getTotalSalary(kr.ac.kopo.ctc.aisw.kopo01.Employee[] employees) {
        double total = 0;
        for (kr.ac.kopo.ctc.aisw.kopo01.Employee emp : employees) {
            total += emp.calcSalary();
        }
        return total;
    }
}