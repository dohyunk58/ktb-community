package tobby.ktbcommunity.global.exception.code;

import lombok.Getter;
import org.springframework.http.HttpStatus;
import tobby.ktbcommunity.global.exception.ErrorCode;

// 공통 에러
@Getter
public enum CommonErrorCode implements ErrorCode {

    // 검증 실패 422
    INVALID_INPUT_VALUE(HttpStatus.UNPROCESSABLE_CONTENT, "Invalid input value"),
    // 서버 오류 500
    INTERNAL_SERVER_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "internal server error");

    private final HttpStatus status;
    private final String message;

    CommonErrorCode(HttpStatus status, String message) {
        this.status = status;
        this.message = message;
    }
}
