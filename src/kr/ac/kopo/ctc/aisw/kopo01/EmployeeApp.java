package kr.ac.kopo.ctc.aisw.kopo01;

public class EmployeeApp {
    public static void main(String[] args) {

        // Employee[] 배열 — 모든 직원 유형을 하나로 관리
        kr.ac.kopo.ctc.aisw.kopo01.Employee[] employees = {
                new kr.ac.kopo.ctc.aisw.kopo01.FullTime("잰슨황", 25, "개발팀", 4800),
                new kr.ac.kopo.ctc.aisw.kopo01.FullTime("이재용", 30, "데이터팀", 5400),
                new kr.ac.kopo.ctc.aisw.kopo01.Contract("정의선", 28, "백엔드팀", 15000, 160),
                new kr.ac.kopo.ctc.aisw.kopo01.Intern("김인턴", 22, "QA팀", 180)
        };

        kr.ac.kopo.ctc.aisw.kopo01.EmployeeService service = new kr.ac.kopo.ctc.aisw.kopo01.EmployeeService();

        // for문 하나로 일괄 출력 — instanceof 없이 동작
        service.printAll(employees);

        System.out.println("=================================================================================");
        System.out.println("총 직원 수: " + kr.ac.kopo.ctc.aisw.kopo01.Employee.getTotalCount());
        System.out.printf("전체 월급 합계: %.0f만원%n", service.getTotalSalary(employees));
    }
}