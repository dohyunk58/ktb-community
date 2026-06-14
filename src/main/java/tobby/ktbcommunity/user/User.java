package tobby.ktbcommunity.user;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@NoArgsConstructor(access = AccessLevel.PROTECTED) // JPA를 위한 기본생성자
public class User {

    @Getter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Long userId;

    @Getter
    @Column(name = "email", nullable = false, unique = true, length = 320)
    private String email;

    @Getter
    @Column(name = "nickname", nullable = false, unique = true, length = 10)
    private String nickname;

    @Column(name = "password_hash", nullable = false, length = 255)
    private String passwordHash;

    @Getter
    @Column(name = "profile_image_id")
    private Long profileImageId;

    @Getter
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @Column(name = "deleted_at")
    private LocalDateTime deletedAt;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 10)
    private UserStatus status = UserStatus.ACTIVE;

    // 메서드

    /**
     * 회원가입 시 회원을 생성하는 메서드
     *
     * @param email         이메일
     * @param passwordHash  해시로 암호화된 이메일
     * @param nickname      닉네임
     * @param profileImageId    프로필 이미지 ID
     * @return  회원가입 성공 시 User 객체 반환
     */
    public static User create(
        String email,
        String passwordHash,
        String nickname,
        Long profileImageId
    ) {
        User user = new User();
        user.email = email;
        user.passwordHash = passwordHash;
        user.nickname = nickname;
        user.profileImageId = profileImageId;
        user.status = UserStatus.ACTIVE;
        return user;
    }

    /**
     * 회원의 상태가 정상(ACTIVE)인지 반환
     *
     * @return  회원 상태가 ACTIVE라면 true, 그 외에는 false 반환
     */
    public boolean isActive() {
        return this.status == UserStatus.ACTIVE;
    }

    /**
     * 회원 생성 시 생성/수정 시간에 현재 시간을 저장하고, 회원 상태를 활성(ACTIVE)로 저장함
     */
    @PrePersist
    public void prePersist() {
        LocalDateTime now = LocalDateTime.now();
        this.createdAt = now;
        this.updatedAt = now;

        if (this.status == null) {
            this.status = UserStatus.ACTIVE;
        }
    }

    /**
     * 회원 수정 시 수정 시간에 현재 시간을 저장함
     */
    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}
