package ru.netology.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CashBackHackerServiceTest {
    private final CashBackHackerService service = new CashBackHackerService();

      @Test
      void shouldReturnZeroIfAmountIs1000() {
          int amount = 1000;
          int expected = 0;
          int actual = service.remain(amount);
          assertEquals(expected, actual);
      }

    @Test
    void shouldReturn100IfAmountIs900() {
        int amount = 900;
        int expected = 100;
        int actual = service.remain(amount);
        assertEquals(expected, actual);
    }
}