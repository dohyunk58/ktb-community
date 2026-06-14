package tobby.ktbcommunity.user.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.NoArgsConstructor;
import lombok.AccessLevel;
import lombok.Getter;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED) // Jackson 라이브러리로 JSON을 DTO로 변환할 때 사용(필드 값은 리플렉션 사용)
public class SignUpRequestDto {

    @NotBlank
    @Email
    @Size(max = 320)
    private String email;

    @NotBlank
    @Size(min = 8, max = 20)
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^A-Za-z0-9]).+$") // 소문자, 대문자, 숫자, 특수문자(영문,숫자가 아닌 문지) 포함
    private String password;

    @NotBlank
    @Size(max = 10)
    @Pattern(regexp = "^\\S+$") // 공백이 아닌 문자
    private String nickname;

    @JsonProperty("profile_image_id")
    private Long profileImageId;
}
