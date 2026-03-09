package com.wadhwani.farmer.exception;

import com.wadhwani.farmer.common.ErrorCode;
import lombok.Getter;

@Getter
public class AuthenticationException extends BaseException {

   public AuthenticationException(ErrorCode errorCode, String errorMessage) {
      super(errorCode, errorMessage, null);
   }
}
