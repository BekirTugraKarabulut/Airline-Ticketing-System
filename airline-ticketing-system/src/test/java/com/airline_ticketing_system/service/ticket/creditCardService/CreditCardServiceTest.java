package com.airline_ticketing_system.service.ticket.creditCardService;

import com.airline_ticketing_system.exception.CreditCardException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CreditCardServiceTest {

    private CreditCardService creditCardService;

    @BeforeEach
    void setUp() {
        creditCardService = new CreditCardService();
    }

    @Test
    void normalizeAndMarkProcess_shouldMaskCard_whenCardNumberIsValid() {

        String result = creditCardService.normalizeAndMarkProcess(
                "4221161122330005"
        );

        assertEquals("422116******0005", result);
    }

    @Test
    void normalizeAndMarkProcess_shouldNormalizeSpacesAndMaskCard() {

        String result = creditCardService.normalizeAndMarkProcess(
                "4221 1611 2233 0005"
        );

        assertEquals("422116******0005", result);
    }

    @Test
    void normalizeAndMarkProcess_shouldNormalizeHyphensAndMaskCard() {

        String result = creditCardService.normalizeAndMarkProcess(
                "4221-1611-2233-0005"
        );

        assertEquals("422116******0005", result);
    }

    @Test
    void normalizeAndMarkProcess_shouldNormalizeCommasAndMaskCard() {

        String result = creditCardService.normalizeAndMarkProcess(
                "4221,1611,2233,0005"
        );

        assertEquals("422116******0005", result);
    }

    @Test
    void normalizeAndMarkProcess_shouldNormalizeMixedSeparatorsAndMaskCard() {

        String result = creditCardService.normalizeAndMarkProcess(
                "4221-1611 2233,0005"
        );

        assertEquals("422116******0005", result);
    }

    @Test
    void normalizeAndMarkProcess_shouldThrowCreditCardException_whenCardIsNull() {

        assertThrows(
                CreditCardException.class,
                () -> creditCardService.normalizeAndMarkProcess(null)
        );
    }

    @Test
    void normalizeAndMarkProcess_shouldThrowCreditCardException_whenCardIsBlank() {

        assertThrows(
                CreditCardException.class,
                () -> creditCardService.normalizeAndMarkProcess("   ")
        );
    }

    @Test
    void normalizeAndMarkProcess_shouldThrowCreditCardException_whenCardContainsLetters() {

        assertThrows(
                CreditCardException.class,
                () -> creditCardService.normalizeAndMarkProcess(
                        "422116112233000A"
                )
        );
    }

    @Test
    void normalizeAndMarkProcess_shouldThrowCreditCardException_whenCardContainsInvalidCharacters() {

        assertThrows(
                CreditCardException.class,
                () -> creditCardService.normalizeAndMarkProcess(
                        "4221.1611.2233.0005"
                )
        );
    }

    @Test
    void normalizeAndMarkProcess_shouldThrowCreditCardException_whenCardIsShort() {

        assertThrows(
                CreditCardException.class,
                () -> creditCardService.normalizeAndMarkProcess(
                        "422116112233"
                )
        );
    }

    @Test
    void normalizeAndMarkProcess_shouldThrowCreditCardException_whenCardIsLong() {

        assertThrows(
                CreditCardException.class,
                () -> creditCardService.normalizeAndMarkProcess(
                        "422116112233000512"
                )
        );
    }

    @Test
    void maskCreditCardNumber_shouldKeepFirstSixAndLastFourDigits() {

        String result = creditCardService.maskCreditCardNumber(
                "4221161122330005"
        );

        assertEquals("422116******0005", result);
    }
}