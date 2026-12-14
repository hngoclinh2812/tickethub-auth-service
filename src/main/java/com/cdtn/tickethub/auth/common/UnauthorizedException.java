package com.cdtn.tickethub.auth.common;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.ErrorResponseException;

/** Trả về 401 dạng ProblemDetail khi sai email hoặc mật khẩu. */
public class UnauthorizedException extends ErrorResponseException {

    public UnauthorizedException(String detail) {
        super(HttpStatus.UNAUTHORIZED, ProblemDetail.forStatusAndDetail(HttpStatus.UNAUTHORIZED, detail), null);
    }
}
