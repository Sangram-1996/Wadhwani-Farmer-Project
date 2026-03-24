package com.wadhwani.farmer.common;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ErrorCode {
   private int apiErrorCode;
   private String errorCode;
   public ErrorCode(int apiErrorCode, String errorCode) {
      this.apiErrorCode = apiErrorCode;
      this.errorCode = errorCode;
   }
}

