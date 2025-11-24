package com.gdn.training;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class StringHelperTest {

  @Test
  void testToUpperCase_normalList() {
    List<String> input = Arrays.asList("hello", "world");
    List<String> result = StringHelper.toUpperCase(input);
    assertEquals(Arrays.asList("HELLO", "WORLD"), result);
  }

  @Test
  void testToUpperCase_withNullValues() {
    List<String> input = Arrays.asList("abc", null, "xyz");
    List<String> result = StringHelper.toUpperCase(input);
    assertEquals(Arrays.asList("ABC", "XYZ"), result);
    assertFalse(result.contains(null));
  }

  @Test
  void testToUpperCase_emptyList() {
    List<String> input = Arrays.asList();
    List<String> result = StringHelper.toUpperCase(input);
    assertTrue(result.isEmpty());
  }

  @Test
  void testToUpperCase_nullInput_shouldThrowException() {
    assertThrows(NullPointerException.class, () -> StringHelper.toUpperCase(null));
  }
}