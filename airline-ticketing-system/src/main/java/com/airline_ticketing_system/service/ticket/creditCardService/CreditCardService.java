package com.airline_ticketing_system.service.ticket.creditCardService;

import com.airline_ticketing_system.exception.CreditCardException;
import com.airline_ticketing_system.exception.ErrorMessage;
import com.airline_ticketing_system.exception.MessageType;
import org.springframework.stereotype.Service;

@Service
public class CreditCardService {

    public String normalizeAndMarkProcess(String creditCardNumber) {

        if (creditCardNumber == null || creditCardNumber.isBlank()) {
            throw new CreditCardException(new ErrorMessage(MessageType.CREDIT_CARD_NOT_EMPTY , creditCardNumber));
        }

        if (!creditCardNumber.matches("[0-9\\s,-]+")) {
            throw new CreditCardException(new ErrorMessage(MessageType.CREDIT_CARD_INVALID_CHARACTERS , creditCardNumber));
        }

        String normalized = creditCardNumber.replaceAll("\\s", "")
                                            .replace("-", "")
                                            .replace(",", "");

        if (normalized.length() != 16) {
            throw new CreditCardException(new ErrorMessage(MessageType.CREDIT_CARD_INVALID_LENGTH ,
                    creditCardNumber.substring(0,6) + "******" + creditCardNumber.substring(12)));
        }

        return maskCreditCardNumber(normalized);
    }

    public String maskCreditCardNumber(String normalizedCreditCardNumber){

        return normalizedCreditCardNumber.substring(0,6)
                + "******"
                + normalizedCreditCardNumber.substring(12);

    }

}
