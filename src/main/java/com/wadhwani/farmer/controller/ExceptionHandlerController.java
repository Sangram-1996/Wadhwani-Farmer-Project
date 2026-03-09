package com.wadhwani.farmer.controller;

import ai.smarthub.infer.software.model.common.ErrorMessage;
import com.wadhwani.farmer.exception.ConflictException;
import com.wadhwani.farmer.exception.IncorrectMetadataException;
import com.wadhwani.farmer.exception.InvalidRequestException;
import com.wadhwani.farmer.exception.ResourceNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Locale;
import java.util.Objects;

import static ai.smarthub.infer.software.model.common.ErrorCodes.ACCESS_DENIED;
import static ai.smarthub.infer.software.model.common.ErrorCodes.INVALID_PROPERTY_METADATA_VALUES;

@RestControllerAdvice
@AllArgsConstructor
public class ExceptionHandlerController {

   @Autowired
   private MessageSource messageSource;

   /**
    * This Exception is raised when the Service Layer while validating the input
    * runs into an error.
    *
    * @param ex Exception from within the Service Layer related to Invalid Request
    * @param locale Locale used to resolve the error code to the appropriate error message
    * @return The ErrorMessage response object
    */
   @ExceptionHandler(value = {InvalidRequestException.class})
   @ResponseStatus(value = HttpStatus.BAD_REQUEST)
   public ErrorMessage invalidRequestException(InvalidRequestException ex, Locale locale) {
      return new ErrorMessage(400, ex.getErrorCode().getApiErrorCode(),
            messageSource.getMessage(ex.getErrorCode().getErrorCode(), ex.getArguments(), locale));
   }

   /**
    * This exception is raised while validating the input request runs into an error
    *
    * @param e MethodArgumentNotValidException
    * @return The ErrorMessage response object
    */
   @ExceptionHandler(value = {MethodArgumentNotValidException.class})
   @ResponseStatus(value = HttpStatus.BAD_REQUEST)
   public ErrorMessage customValidationExceptionHandler(MethodArgumentNotValidException e) {
      return new ErrorMessage(400, 0, Objects.requireNonNull(
            e.getBindingResult().getFieldError()).getDefaultMessage() == null ?
            "" : e.getBindingResult().getFieldError().getDefaultMessage());
   }

   /**
    * This exception is raised when a resource is already exists.
    *
    * @param ex ConflictException
    * @param locale Locale used to resolve the error code to the appropriate error message
    * @return The ErrorMessage response object
    */
   @ExceptionHandler(value = {ConflictException.class})
   @ResponseStatus(value = HttpStatus.CONFLICT)
   public ErrorMessage conflictException(ConflictException ex, Locale locale) {
      return new ErrorMessage(409, ex.getErrorCode().getApiErrorCode(),
            messageSource.getMessage(ex.getErrorCode().getErrorCode(), ex.getArguments(), locale));
   }

   /**
    * This exception is raised when a resource is not found.
    *
    * @param ex ResourceNotFoundException
    * @param locale Locale used to resolve the error code to the appropriate error message
    * @return The ErrorMessage response object
    */
   @ExceptionHandler(value = {ResourceNotFoundException.class})
   @ResponseStatus(value = HttpStatus.NOT_FOUND)
   public ErrorMessage resourceNotFoundException(ResourceNotFoundException ex, Locale locale) {
      return new ErrorMessage(404, ex.getErrorCode().getApiErrorCode(),
            messageSource.getMessage(ex.getErrorCode().getErrorCode(), ex.getArguments(), locale));
   }

   /**
    * This Exception is raised when the API client doesn't have the necessary permissions
    * to perform the API operation
    *
    * @param ex Exception from within the REST Layer
    * @param locale Locale used to resolve the error code to the appropriate error message
    * @return The ErrorMessage response object
    */
   @ExceptionHandler(value = {AccessDeniedException.class})
   @ResponseStatus(value = HttpStatus.FORBIDDEN)
   public ErrorMessage accessDeniedException(AccessDeniedException ex, Locale locale) {
      return new ErrorMessage(403, ACCESS_DENIED.getApiErrorCode(),
            messageSource.getMessage(ACCESS_DENIED.getErrorCode(), null, locale));
   }

   /**
    * This Exception is raised when in the request metadata values are invalid.
    *
    * @param ex IncorrectMetadataException
    * @param locale Locale used to resolve the error code to the appropriate error message
    * @return The ErrorMessage response object
    */
   @ExceptionHandler(value = {IncorrectMetadataException.class})
   @ResponseStatus(value = HttpStatus.FORBIDDEN)
   public ErrorMessage incorrectMetadataException(IncorrectMetadataException ex, Locale locale) {
      return new ErrorMessage(400, INVALID_PROPERTY_METADATA_VALUES.getApiErrorCode(),
            messageSource.getMessage(INVALID_PROPERTY_METADATA_VALUES.getErrorCode(), null, locale));
   }
}
