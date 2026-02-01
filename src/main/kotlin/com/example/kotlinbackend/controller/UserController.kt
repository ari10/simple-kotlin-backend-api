package com.example.kotlinbackend.controller

import com.example.kotlinbackend.dto.ApiResponse
import com.example.kotlinbackend.model.User
import com.example.kotlinbackend.service.UserService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/users")
class UserController(
    private val userService: UserService
) {

    @PostMapping
    fun createUser(@Valid @RequestBody user: User): ResponseEntity<ApiResponse<User>> {
        val saved = userService.addUser(user)
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(ApiResponse(true, "User berhasil dibuat", saved))
    }

    @GetMapping
    fun getAllUsers(): ResponseEntity<ApiResponse<List<User>>> {
        val users = userService.getUsers()
        return ResponseEntity.ok(
            ApiResponse(true, "Berhasil mengambil data", users)
        )
    }
}