package com.wadhwani.farmer.exception;


import com.wadhwani.farmer.common.ErrorCode;
import lombok.Getter;

@Getter
public class BaseException extends RuntimeException {
   private ErrorCode errorCode;
   private String errorMessage;
   private Object[] arguments;

   public BaseException(ErrorCode errorCode, String errorMessage, Object[] arguments) {
      this.errorCode = errorCode;
      this.errorMessage = errorMessage;
      this.arguments = arguments;
   }
}

