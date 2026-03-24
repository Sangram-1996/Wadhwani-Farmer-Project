package com.wadhwani.farmer.common;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ErrorCodes {
   public static ErrorCode INVALID_BEARER_TOKEN = new ErrorCode(1, "invalid.auth.token");
   public static ErrorCode INVALID_LANGUAGE =
         new ErrorCode(2, "invalid.language.requested");
}
