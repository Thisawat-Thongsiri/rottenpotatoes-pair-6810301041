package th.ac.cdti.rottenpotatoes.kata;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/** String calculator kata utilities for Lab L4. */
public final class StringCalculator {

  private StringCalculator() {
  }

  /**
   * Adds numbers separated by commas or newlines.
   *
   * @param numbers input string, empty returns 0
   * @return sum of parsed integers
   * @throws IllegalArgumentException if any negative number is present
   */
  public static int add(final String numbers) {
    if (numbers == null || numbers.isEmpty()) {
      return 0;
    }
    List<Integer> values = Arrays.stream(numbers.split("[,\n]"))
        .map(String::trim)
        .map(Integer::parseInt)
        .toList();
    List<Integer> negatives = values.stream()
        .filter(n -> n < 0)
        .toList();
    if (!negatives.isEmpty()) {
      String joined = negatives.stream()
          .map(String::valueOf)
          .collect(Collectors.joining(", "));
      throw new IllegalArgumentException("negatives not allowed: " + joined);
    }
    return values.stream().mapToInt(Integer::intValue).sum();
  }
}