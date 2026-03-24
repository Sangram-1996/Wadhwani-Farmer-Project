package com.wadhwani.farmer.exception;

import com.wadhwani.farmer.common.ErrorCode;
import lombok.Getter;

@Getter
public class IncorrectMetadataException extends BaseException {

   public IncorrectMetadataException(ErrorCode errorCode, String errorMessage, String... args) {
      super(errorCode, errorMessage, args);
   }
}
