package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    @DisplayName("add: эерэг тоонууд")
    void addPositive() {
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    @DisplayName("add: сөрөг тоо")
    void addNegative() {
        assertEquals(-1, calc.add(2, -3));
    }

    @Test
    @DisplayName("subtract: энгийн тохиолдол")
    void subtractBasic() {
        assertEquals(4, calc.subtract(7, 3));
    }

    @Test
    @DisplayName("subtract: үр дүн сөрөг")
    void subtractNegativeResult() {
        assertEquals(-4, calc.subtract(3, 7));
    }

    @Test
    @DisplayName("multiply: эерэг тоонууд")
    void multiplyPositive() {
        assertEquals(24, calc.multiply(6, 4));
    }

    @Test
    @DisplayName("multiply: тэгээр үржүүлэх")
    void multiplyByZero() {
        assertEquals(0, calc.multiply(8, 0));
    }

    @Test
    @DisplayName("multiply: сөрөг тоо")
    void multiplyNegative() {
        assertEquals(-15, calc.multiply(-3, 5));
    }

    @Test
    @DisplayName("multiply: хоёр сөрөг тоо")
    void multiplyTwoNegatives() {
        assertEquals(12, calc.multiply(-3, -4));
    }

    @Test
    @DisplayName("multiply: нэгээр үржүүлэх")
    void multiplyByOne() {
        assertEquals(9, calc.multiply(9, 1));
    }

    @Test
    @DisplayName("divide: энгийн хуваалт")
    void dividePositive() {
        assertEquals(5, calc.divide(10, 2));
    }

    @Test
    @DisplayName("divide: сөрөг бүхэл хуваалт")
    void divideNegativeTruncation() {
        assertEquals(-3, calc.divide(-7, 2));
    }

    @Test
    @DisplayName("divide: тэгээр хуваах")
    void divideByZeroThrows() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> calc.divide(10, 0));
        assertEquals("0-д хуваах боломжгүй", exception.getMessage());
    }

    @Test
    @DisplayName("divide: тэгийг хуваах")
    void divideZeroDividend() {
        assertEquals(0, calc.divide(0, 5));
    }

    @Test
    @DisplayName("divide: сөрөг хуваагч")
    void divideNegativeDivisor() {
        assertEquals(-5, calc.divide(10, -2));
    }

    @Test
    @DisplayName("divide: нэгээр хуваах")
    void divideByOne() {
        assertEquals(12, calc.divide(12, 1));
    }

    @Test
    @DisplayName("divide: хасах нэгээр хуваах")
    void divideByNegativeOne() {
        assertEquals(-12, calc.divide(12, -1));
    }

    @Test
    void percentOfBasic() {
        assertEquals(50.0, calc.percentOf(25, 50), 0.0001);
    }

    @Test
    void percentOfZeroDivisor() {
        assertEquals(0.0, calc.percentOf(10, 0), 0.0001);
    }

    @Test
    void percentOfZeroValue() {
        assertEquals(0.0, calc.percentOf(0, 100), 0.0001);
    }

    @Test
    void percentOfNegativeValue() {
        assertEquals(-25.0, calc.percentOf(-25, 100), 0.0001);
    }

    @Test
    void percentOfDecimalResult() {
        assertEquals(33.333333, calc.percentOf(1, 3), 0.0001);
    }

    @Test
    void percentOfGreaterThanHundred() {
        assertEquals(150.0, calc.percentOf(150, 100), 0.0001);
    }
}
