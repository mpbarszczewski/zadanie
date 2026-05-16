import org.junit.jupiter.api.Test;

import java.time.Duration;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertTimeout;

public class CalculatorTest
{
    // Zadanie 1
    @Test
    public void testSumyDwochLiczbDodatnich() {
        assertThat(Calculator.add_numbers(3, 10)).isEqualTo(13);
    }

    @Test
    public void testSumyLiczbyDodatniejIUjemnej()
    {
        assertThat(Calculator.add_numbers(5, -8)).isEqualTo(-3);
    }

    @Test
    public void testSumyDwochLiczbUjemnych()
    {
        assertThat(Calculator.add_numbers(-5, -7)).isEqualTo(-12);
    }

    @Test
    public void testGdyJednaZLiczbToZero()
    {
        assertThat(Calculator.add_numbers(5, 0)).isEqualTo(5);
        assertThat(Calculator.add_numbers(0, -2)).isEqualTo(-2);
    }

    // Zadanie 2
    @Test
    public void testLiczbyParzystej()
    {
        assertThat(Calculator.is_even(4)).isTrue();
        assertThat(Calculator.is_even(10)).isTrue();
    }

    @Test
    public void testLiczbyNieparzystej()
    {
        assertThat(Calculator.is_even(3)).isFalse();
        assertThat(Calculator.is_even(7)).isFalse();
        assertThat(Calculator.is_even(-1)).isFalse();
    }

    @Test
    public void testLiczbyZeroDlaParzystosci()
    {
        assertThat(Calculator.is_even(0)).isTrue();
    }

    @Test
    public void testDuzejLiczbyDlaParzystosci()
    {
        assertThat(Calculator.is_even(1000000)).isTrue();
        assertThat(Calculator.is_even(9999999)).isFalse();
    }

    // Zadanie 3
    @Test
    public void testStandardowejTemperatury()
    {
        assertThat(Calculator.celsius_to_fahrenheit(0)).isCloseTo(32.0, within(0.001));
        assertThat(Calculator.celsius_to_fahrenheit(100)).isCloseTo(212.0, within(0.001));
    }

    @Test
    public void testWartosciUjemnejCelsjusza()
    {
        assertThat(Calculator.celsius_to_fahrenheit(-10)).isCloseTo(14.0, within(0.001));
    }

    @Test
    public void testDuzychWartosciCelsjusza()
    {
        assertThat(Calculator.celsius_to_fahrenheit(1000)).isCloseTo(1832.0, within(0.001));
    }

    @Test
    public void testWartosciZeroCelsjusza()
    {
        assertThat(Calculator.celsius_to_fahrenheit(0)).isCloseTo(32.0, within(0.001));
    }

    // Zadanie 4
    @Test
    public void testMalychLiczbSilnia()
    {
        assertThat(Calculator.factorial(0)).isEqualTo(1);
        assertThat(Calculator.factorial(1)).isEqualTo(1);
        assertThat(Calculator.factorial(2)).isEqualTo(2);
    }

    @Test
    public void testDuzychLiczbSilnia()
    {
        assertThat(Calculator.factorial(5)).isEqualTo(120);
        assertThat(Calculator.factorial(10)).isEqualTo(3628800);
    }

    @Test
    public void testLiczbUjemnychSilnia()
    {
        assertThatThrownBy(() -> Calculator.factorial(-1))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("nie jest zdefiniowana");
    }

    @Test
    public void testWydajnosciSilnia()
    {
        assertTimeout(Duration.ofMillis(10), () ->
        {
            Calculator.factorial(20);
        });
    }

    // Zadanie 5

    @Test
    public void testLiczbPierwszych()
    {
        assertThat(Calculator.is_prime(2)).isTrue();
        assertThat(Calculator.is_prime(3)).isTrue();
        assertThat(Calculator.is_prime(5)).isTrue();
        assertThat(Calculator.is_prime(7)).isTrue();
    }

    @Test
    public void testLiczbNiepierwszych()
    {
        assertThat(Calculator.is_prime(4)).isFalse();
        assertThat(Calculator.is_prime(6)).isFalse();
        assertThat(Calculator.is_prime(8)).isFalse();
        assertThat(Calculator.is_prime(9)).isFalse();
    }

    @Test
    public void testLiczbMniejszychNiz2()
    {
        assertThat(Calculator.is_prime(1)).isFalse();
        assertThat(Calculator.is_prime(0)).isFalse();
        assertThat(Calculator.is_prime(-5)).isFalse();
    }

    @Test
    public void testDuzychLiczbPierwszych()
    {
        assertThat(Calculator.is_prime(7919)).isTrue();
    }
}
