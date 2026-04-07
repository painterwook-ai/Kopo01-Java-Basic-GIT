package kr.ac.kopo.ctc.aisw.kopo01;


public class PrintableTest {

    // Printable 배열로 일괄 출력 — instanceof 없이 동작
    static void printItems(Printable[] items) {
        for (Printable item : items) {
            item.print();
        }
    }

    public static void main(String[] args) {
        // 직원 객체들 (모두 Printable 구현)
        Printable[] items = {
                new kr.ac.kopo.ctc.aisw.kopo01.FullTime("김자바", 30, "개발팀", 5000),
                new kr.ac.kopo.ctc.aisw.kopo01.Contract("박파이썬", 28, "데이터팀", 25000, 160),
                new kr.ac.kopo.ctc.aisw.kopo01.Intern("정코틀린", 22, "개발팀", 180)
        };

        System.out.println("=== Printable 인터페이스 테스트 ===");
        printItems(items);

        System.out.println("\n=== 개별 타입 확인 (instanceof) ===");
        for (Printable item : items) {
            if (item instanceof kr.ac.kopo.ctc.aisw.kopo01.FullTime) {
                System.out.println(((kr.ac.kopo.ctc.aisw.kopo01.Employee) item).getName() + " → 정규직");
            } else if (item instanceof kr.ac.kopo.ctc.aisw.kopo01.Contract) {
                System.out.println(((kr.ac.kopo.ctc.aisw.kopo01.Employee) item).getName() + " → 계약직");
            } else if (item instanceof kr.ac.kopo.ctc.aisw.kopo01.Intern) {
                System.out.println(((kr.ac.kopo.ctc.aisw.kopo01.Employee) item).getName() + " → 인턴");
            }
        }

        System.out.println("\n[Day 6 예고] 여기에 CSV 내보내기 기능이 추가됩니다!");
    }
}