package tobby.ktbcommunity.global.exception.code;

import org.springframework.http.HttpStatus;
import tobby.ktbcommunity.global.exception.ErrorCode;

// 회원 도메인에서 발생하는 비즈니스 에러
public enum UserErrorCode implements ErrorCode {

    EMAIL_DUPLICATED(HttpStatus.CONFLICT, "email duplicated"),
    NICKNAME_DUPLICATED(HttpStatus.CONFLICT, "nickname duplicated");

    private final HttpStatus status;
    private final String message;

    UserErrorCode(HttpStatus status, String message) {
        this.status = status;
        this.message = message;
    }

    public HttpStatus getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }
}
