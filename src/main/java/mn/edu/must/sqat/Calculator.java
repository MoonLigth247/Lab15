package mn.edu.must.sqat;

/**
 * Лаб 15 — Энгийн тооны машин.
 */
public final class Calculator {

    /** Хоёр тооны нийлбэр. */
    public int add(int a, int b) {
        return a + b;
    }

    /** Хоёр тооны ялгавар. */
    public int subtract(int a, int b) {
        return a - b;
    }

    /**
     * Хоёр тооны үржвэр. Лабораторийн int гэрээг зориуд хадгална:
     * overflow үед Java-ийн int wraparound зан төлөв үйлчилнэ.
     */
    public int multiply(int a, int b) {
        return a * b;
    }

    /**
     * Бүхэл ноогдвор; бутархай хэсгийг тэг рүү тасална.
     * Хуваагч тэг бол IllegalArgumentException шиднэ.
     * MIN_VALUE / -1 нь Java int-ийн дүрмээр MIN_VALUE буцаана;
     * энэ нь математикийн яг үр дүн биш, int гэрээг хадгалсан тусгай тохиолдол.
     */
    public int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("0-д хуваах боломжгүй");
        }
        return a / b;
    }

    /**
     * a нь b-ийн тэмдэгтэй хэдэн хувь болохыг double-оор тооцно.
     * Лабораторийн өгсөн тусгай гэрээгээр b тэг бол 0 буцаана.
     * Энэ 0 нь математик хувь биш, буцаах тусгай утга юм.
     */
    public double percentOf(int a, int b) {
        if (b == 0) {
            return 0;
        }
        return a * 100.0 / b;
    }
}
