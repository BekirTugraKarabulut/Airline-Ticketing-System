package com.airline_ticketing_system.service.ticket.creditCardService;

import org.springframework.stereotype.Service;

@Service
public class CreditCardService {

    public String normalizeAndMarkProcess(String creditCardNumber) {

        if (creditCardNumber == null || creditCardNumber.isBlank()) {
            throw new IllegalArgumentException("Credit card number cannot be empty");
        }

        if (!creditCardNumber.matches("[0-9\\s,-]+")) {
            throw new IllegalArgumentException("Credit card number contains invalid characters");
        }

        String normalized = creditCardNumber.replaceAll("\\s", "")
                                            .replace("-", "")
                                            .replace(",", "");

        if (normalized.length() != 16) {
            throw new IllegalArgumentException("Credit card number must contain 16 digits");
        }

        return maskCreditCardNumber(normalized);
    }

    public String maskCreditCardNumber(String normalizedCreditCardNumber){

        return normalizedCreditCardNumber.substring(0,6)
                + "******"
                + normalizedCreditCardNumber.substring(12);

    }

}
