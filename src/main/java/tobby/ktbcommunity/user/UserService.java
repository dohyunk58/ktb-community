package tobby.ktbcommunity.user;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tobby.ktbcommunity.user.dto.SignUpRequestDto;
import tobby.ktbcommunity.user.dto.SignUpResponseDto;
import tobby.ktbcommunity.user.exception.DuplicateEmailException;
import tobby.ktbcommunity.user.exception.DuplicateNicknameException;

@Service
public class UserService {

    // 스프링 빈에 등록된 UserRepository 객체를 주입받아 사용(생성자 주입 방식)
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    /**
     * 회원가입
     *
     * @param request   회원가입 시 필요한 정보(이메일, 비밀번호, 닉네임, 이미지ID-선택적)
     * @return          회원가입 성공 시 회원 정보 전달(회원ID, 이메일, 닉네임, 이미지URL, 생성시간)
     */
    @Transactional
    public SignUpResponseDto signUp(SignUpRequestDto request) {

        // 중복 확인 및 예외 처리
        // 이메일 중복 확인
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateEmailException();
        }

        // 닉네임 중복 확인
        if (userRepository.existsByNickname(request.getNickname())) {
            throw new DuplicateNicknameException();
        }

        // 유저 엔티티 생성
        User user = User.create(
            request.getEmail(),
            request.getPassword(), // 지금 단게에서는 비밀번호 암호화 없이 평문 저장
            request.getNickname(),
            request.getProfileImageId()
        );

        User savedUser = userRepository.save(user);

        // 회원가입 성공 시 회원 정보 전달
        return new SignUpResponseDto(
            savedUser.getUserId(),
            savedUser.getEmail(),
            savedUser.getNickname(),
            null,
            savedUser.getCreatedAt()
        );
    }
}
