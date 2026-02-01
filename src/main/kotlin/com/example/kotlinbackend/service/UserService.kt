package com.example.kotlinbackend.service

import com.example.kotlinbackend.model.User
import org.springframework.stereotype.Service

@Service
class UserService {

    private val users = mutableListOf<User>()

    fun addUser(user: User): User {
        users.add(user)
        return user
    }

    fun getUsers(): List<User> = users
}