// TODO(reto): archivo stubbeado; implementa los cuerpos.
package com.example.reto.infrastructure.inbound;


import com.example.reto.infrastructure.outbound.LoanErrorMapper;
import com.example.reto.domain.InterestResponse;
import com.example.reto.domain.LoanCalculator;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;

@RestController
public class LoanController {

    private final LoanCalculator loanCalculator;
    private final LoanErrorMapper errorMapper;

    public LoanController(LoanCalculator loanCalculator, LoanErrorMapper errorMapper) {
        this.loanCalculator = loanCalculator;
        this.errorMapper = errorMapper;
    }

    @GetMapping("/interest/fixed")
    public ResponseEntity<InterestResponse> calculateFixedRateInterest(
            @RequestParam BigDecimal principal,
            @RequestParam BigDecimal rate,
            @RequestParam int term) {
              throw new UnsupportedOperationException("TODO(reto): GetMapping");
            }

    @GetMapping("/interest/variable")
    public ResponseEntity<InterestResponse> calculateVariableRateInterest(
            @RequestParam BigDecimal principal,
            @RequestParam List<BigDecimal> rates,
            @RequestParam int term) {
              throw new UnsupportedOperationException("TODO(reto): GetMapping");
            }
}