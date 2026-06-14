package tobby.ktbcommunity.user.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor // UserService에서 호출 시 모든 인자를 전달받아 생성함
public class SignUpResponseDto {

    @JsonProperty("user_id")
    private Long userId;

    private String email;

    private String nickname;

    @JsonProperty("profile_image_url")
    private String profileImageUrl;

    @JsonProperty("created_at")
    private LocalDateTime createdAt;
}
