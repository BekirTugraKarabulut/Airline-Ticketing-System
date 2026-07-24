package com.airline_ticketing_system.service.ticket.tcknProcess;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TcknProcessServiceTest {

    private TcknProcessService tcknProcessService;

    @BeforeEach
    void setUp() {
        tcknProcessService = new TcknProcessService();
    }

    @Test
    void processTckn_shouldReturnTrue_whenTcknIsValid() {

        boolean result =
                tcknProcessService.processTckn("10000000146");

        assertTrue(result);
    }

    @Test
    void processTckn_shouldReturnFalse_whenTcknIsNull() {

        boolean result =
                tcknProcessService.processTckn(null);

        assertFalse(result);
    }

    @Test
    void processTckn_shouldReturnFalse_whenTcknIsShorterThanElevenCharacters() {

        boolean result =
                tcknProcessService.processTckn("1000000014");

        assertFalse(result);
    }

    @Test
    void processTckn_shouldReturnFalse_whenTcknIsLongerThanElevenCharacters() {

        boolean result =
                tcknProcessService.processTckn("100000001466");

        assertFalse(result);
    }

    @Test
    void processTckn_shouldReturnFalse_whenTcknContainsLetters() {

        boolean result =
                tcknProcessService.processTckn("1000000014A");

        assertFalse(result);
    }

    @Test
    void processTckn_shouldReturnFalse_whenTcknContainsSpecialCharacters() {

        boolean result =
                tcknProcessService.processTckn("1000000014-");

        assertFalse(result);
    }

    @Test
    void processTckn_shouldReturnFalse_whenFirstDigitIsZero() {

        boolean result =
                tcknProcessService.processTckn("00000000146");

        assertFalse(result);
    }

    @Test
    void processTckn_shouldReturnFalse_whenLastDigitIsOdd() {

        boolean result =
                tcknProcessService.processTckn("10000000145");

        assertFalse(result);
    }

    @Test
    void processTckn_shouldReturnFalse_whenTenthDigitAlgorithmIsInvalid() {

        boolean result =
                tcknProcessService.processTckn("10000000246");

        assertFalse(result);
    }

    @Test
    void processTckn_shouldReturnFalse_whenEleventhDigitAlgorithmIsInvalid() {

        boolean result =
                tcknProcessService.processTckn("10000000148");

        assertFalse(result);
    }
}