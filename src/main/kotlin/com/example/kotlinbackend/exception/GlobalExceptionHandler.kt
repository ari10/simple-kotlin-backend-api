package com.example.kotlinbackend.exception

import com.example.kotlinbackend.dto.ApiResponse
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ControllerAdvice
import org.springframework.web.bind.annotation.ExceptionHandler

@ControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun handleValidationError(ex: MethodArgumentNotValidException)
            : ResponseEntity<ApiResponse<Map<String, String>>> {

        val errors = ex.bindingResult.fieldErrors.associate {
            it.field to (it.defaultMessage ?: "Invalid")
        }

        return ResponseEntity.badRequest()
            .body(ApiResponse(false, "Validasi gagal", errors))
    }

    @ExceptionHandler(Exception::class)
    fun handleGeneralError(ex: Exception)
            : ResponseEntity<ApiResponse<String>> {

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
            .body(ApiResponse(false, "Terjadi kesalahan server"))
    }
}