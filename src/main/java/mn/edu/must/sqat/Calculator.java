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

    /** Хоёр тооны үржвэр (int-ийн overflow нь Java-ийн стандарт дүрмээр). */
    public int multiply(int a, int b) {
        return a * b;
    }

    /** Хоёр тооны бүхэл ноогдвор. */
    public int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("0-д хуваах боломжгүй");
        }
        return a / b;
    }

    /** a нь b-ийн хэдэн хувь болохыг тооцоолно; b тэг бол 0 буцаана. */
    public double percentOf(int a, int b) {
        if (b == 0) {
            return 0;
        }
        return a * 100.0 / b;
    }
}
