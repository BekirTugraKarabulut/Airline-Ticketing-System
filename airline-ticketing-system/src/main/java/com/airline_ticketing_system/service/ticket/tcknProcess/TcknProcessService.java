package com.airline_ticketing_system.service.ticket.tcknProcess;

import org.springframework.stereotype.Service;

@Service
public class TcknProcessService {

    public boolean processTckn(String tckn) {

        if (tckn.length() != 11 || tckn == null) {
            return false;
        }

        if (!tckn.matches("\\d{11}")) {
            return false;
        }

        Integer[] tcknArray = new Integer[11];

        for (int i = 0; i < tckn.length(); i++) {
            tcknArray[i] = Integer.parseInt(String.valueOf(tckn.charAt(i)));
        }

        if(tcknArray[10] % 2 != 0 || tcknArray[0] == 0 || tcknArray.length != 11){
            return false;
        }

        int oddSum = tcknArray[0] + tcknArray[2] + tcknArray[4] + tcknArray[6] + tcknArray[8];
        int evenSum = tcknArray[1] + tcknArray[3] + tcknArray[5] + tcknArray[7];
        int algoritma1 = (oddSum * 7 - evenSum) % 10;
        int algoritma2 = (oddSum + evenSum + tcknArray[9]) % 10;

        if(algoritma1 != tcknArray[9] || algoritma2 != tcknArray[10]){
            return false;
        }

        return true;
    }

}
