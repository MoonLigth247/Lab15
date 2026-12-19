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

    /**
     * Бүхэл ноогдвор; бутархай хэсгийг тэг рүү тасална.
     * Integer.MIN_VALUE / -1 нь Java int-ийн дүрмээр Integer.MIN_VALUE буцаана.
     */
    public int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("0-д хуваах боломжгүй");
        }
        return a / b;
    }

    /** a нь b-ийн тэмдэгтэй хэдэн хувь болохыг double-оор тооцно; b тэг бол 0. */
    public double percentOf(int a, int b) {
        if (b == 0) {
            return 0;
        }
        return a * 100.0 / b;
    }
}
