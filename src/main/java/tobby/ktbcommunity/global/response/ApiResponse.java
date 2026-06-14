package tobby.ktbcommunity.global.response;

import lombok.Getter;

@Getter
public class ApiResponse<T> {

    /*
    JSON 응답 구성
    {
        "message": "메세지",
        "data": { 데이터 }
    }
     */

    private final String message;
    private final T data;

    private ApiResponse(String message, T data) {
        this.message = message;
        this.data = data;
    }

    public static <T> ApiResponse<T> of(String message, T data) {
        return new ApiResponse<>(message, data);
    }

    public static ApiResponse<Void> error(String message) {
        return new ApiResponse<>(message, null);
    }
}
