package tobby.ktbcommunity.user.exception;

import tobby.ktbcommunity.global.exception.BusinessException;
import tobby.ktbcommunity.global.exception.code.UserErrorCode;

public class DuplicateEmailException extends BusinessException {

    public DuplicateEmailException() {
        super(UserErrorCode.EMAIL_DUPLICATED);
    }
}