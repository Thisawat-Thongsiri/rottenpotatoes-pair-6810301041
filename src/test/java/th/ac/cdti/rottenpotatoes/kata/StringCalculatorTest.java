package th.ac.cdti.rottenpotatoes.kata;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class StringCalculatorTest {

  @Test
  void emptyStringIsZero() {
    assertThat(StringCalculator.add("")).isZero();
  }

  @Test
  void singleNumberReturnsItself() {
    assertThat(StringCalculator.add("1")).isEqualTo(1);
  }

  @Test
  void commaAndNewlineSeparatorsAreSummed() {
    assertThat(StringCalculator.add("1,2\n3")).isEqualTo(6);
  }

  @Test
  void negativesAreRejected() {
    assertThatThrownBy(() -> StringCalculator.add("1,-2,-3"))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("negatives not allowed");
  }
}