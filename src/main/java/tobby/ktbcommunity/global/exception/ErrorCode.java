package tobby.ktbcommunity.global.exception;

import org.springframework.http.HttpStatus;

// 모든 에러 코드가 공통으로 따라야하는 규칙
public interface ErrorCode {
    public HttpStatus getStatus();
    public String getMessage();
}
