package com.gdn.training;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.text.SimpleDateFormat;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Date Helper Test")
class DateFormatterTest {
  @Test
  void testGetFormattedYearMonthWithValidDate() {
    Date date = new Date(0); // Jan 1, 1970
    String result = DateFormatter.getFormattedYearMonth(date);
    assertEquals("1970-01", result);
  }

  @Test
  void testGetFormattedYearMonthWithCustomDate() throws Exception {
    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
    Date date = sdf.parse("2023-12-15");
    String result = DateFormatter.getFormattedYearMonth(date);
    assertEquals("2023-12", result);
  }

  @Test
  void testGetFormattedYearMonthWithNullDateShouldThrowException() {
    IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
        () -> DateFormatter.getFormattedYearMonth(null));
    assertEquals("date is null", exception.getMessage());
  }
}