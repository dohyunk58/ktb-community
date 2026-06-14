package tobby.ktbcommunity.global.exception.code;

import org.springframework.http.HttpStatus;
import tobby.ktbcommunity.global.exception.ErrorCode;

// 공통 에러
public enum CommonErrorCode implements ErrorCode {

    // 검증 실패
    INVALID_INPUT_VALUE(HttpStatus.UNPROCESSABLE_ENTITY, "Invalid input value"),
    // 서버 오류
    INTERNAL_SERVER_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "internal server error");

    private final HttpStatus status;
    private final String message;

    CommonErrorCode(HttpStatus status, String message) {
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
