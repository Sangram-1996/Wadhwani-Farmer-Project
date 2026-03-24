package com.wadhwani.farmer.exception;

import com.wadhwani.farmer.common.ErrorCode;
import lombok.Getter;

@Getter
public class InvalidRequestException extends BaseException {
   public InvalidRequestException(ErrorCode errorCode, String errorMessage, String... arguments) {
      super(errorCode, errorMessage, arguments);
   }
}
