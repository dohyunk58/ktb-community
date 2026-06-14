package tobby.ktbcommunity.user;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tobby.ktbcommunity.global.response.ApiResponse;
import tobby.ktbcommunity.user.dto.SignUpRequestDto;
import tobby.ktbcommunity.user.dto.SignUpResponseDto;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    /**
     * 회원가입 요청 컨트롤 메서드
     *
     * @param request   회원가입 시 필요한 정보(이메일, 비밀번호, 닉네임, 이미지ID-선택적)
     * @return          회원가입 성공 시 201 CREATED와 SignUpResponseDto, 실패시
     */
    @PostMapping
    public ResponseEntity<ApiResponse<SignUpResponseDto>> signUp(
        @Valid @RequestBody SignUpRequestDto request // 입력 요청값 검증
    ) {

        SignUpResponseDto response = userService.signUp(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.of("signup success", response));
    }
}
