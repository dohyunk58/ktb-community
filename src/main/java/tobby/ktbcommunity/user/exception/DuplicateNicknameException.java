package tobby.ktbcommunity.user.exception;

import tobby.ktbcommunity.global.exception.BusinessException;
import tobby.ktbcommunity.global.exception.code.UserErrorCode;

public class DuplicateNicknameException extends BusinessException {

    public DuplicateNicknameException() {
        super(UserErrorCode.NICKNAME_DUPLICATED);
    }
}