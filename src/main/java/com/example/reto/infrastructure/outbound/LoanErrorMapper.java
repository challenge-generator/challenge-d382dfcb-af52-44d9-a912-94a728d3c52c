// TODO(reto): archivo stubbeado; implementa los cuerpos.
package com.example.reto.infrastructure.outbound;

import com.example.reto.domain.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Component
public class LoanErrorMapper {

    public static ResponseEntity<ErrorResponse> mapException(Exception ex) {
      throw new UnsupportedOperationException("TODO(reto): mapException");
    }
}