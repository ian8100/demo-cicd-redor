package org.sebsy.cicd;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Arrange / Act / Assert, one behaviour per test — the shape the labs extend. */
class VersionTest {

  @Test
  @DisplayName("parse reads MAJOR.MINOR.PATCH")
  void parse_reads_the_three_numbers() {
    Version version = Version.parse("1.4.2");   // Executé

    assertEquals(1, version.major());      // Vérifié
    assertEquals(4, version.minor());      // Vérifié
    assertEquals(2, version.patch());      // Vérifié
  }

  @Test
  @DisplayName("a feature resets the patch")
  void next_minor_resets_the_patch() {
    Version next = Version.parse("1.4.2").nextMinor();

    assertEquals("1.5.0", next.toString());
  }

  @Test
  @DisplayName("versions compare number by number, not as text")
  void compare_is_numeric() {
    assertTrue(Version.parse("1.10.0").compareTo(Version.parse("1.9.0")) > 0);
  }

  @Test
  @DisplayName("a malformed version is rejected, never guessed")
  void parse_rejects_garbage() {
    assertThrows(IllegalArgumentException.class, () -> Version.parse("1.4"));
  }

  @Test
  @DisplayName("check if major digit is incremented")
  void next_major_increments_major_digit() {
    Version next = Version.parse("1.4.2").nextMajor();
    assertEquals("2.0.0", next.toString());
  }

  @Test
  @DisplayName("zero version is accepted as a valid boundary")
  void parse_accepts_zero_version() {
    Version version = Version.parse("0.0.0");

    assertEquals(0, version.major());
    assertEquals(0, version.minor());
    assertEquals(0, version.patch());
    assertEquals("0.0.0", version.toString());
  }

  @Test
  @DisplayName("major bump overtakes high minor and patch versions")
  void compare_2_0_0_is_greater_than_1_99_99() {
    Version twoZeroZero = Version.parse("2.0.0");
    Version oneNinetyNine = Version.parse("1.99.99");

    assertTrue(twoZeroZero.compareTo(oneNinetyNine) > 0);
    assertTrue(oneNinetyNine.compareTo(twoZeroZero) < 0);
  }
/** ----------Tests en plus pour atteindre plus de 80% de couverture----------------- */
  @Test
  @DisplayName("negative version numbers are rejected")
  void constructor_rejects_negative_numbers() {
    assertThrows(IllegalArgumentException.class, () -> new Version(-1, 0, 0));
    assertThrows(IllegalArgumentException.class, () -> new Version(0, -1, 0));
    assertThrows(IllegalArgumentException.class, () -> new Version(0, 0, -1));
  }

  @Test
  @DisplayName("equal versions compare to zero and equal minor compares patch")
  void compare_handles_equal_versions_and_patch_tie_breaker() {
    assertEquals(0, Version.parse("1.4.2").compareTo(Version.parse("1.4.2")));
    assertTrue(Version.parse("1.4.3").compareTo(Version.parse("1.4.2")) > 0);
  }


}
