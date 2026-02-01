🚀 Kotlin Backend REST API (Spring Boot)

Mini project backend menggunakan Kotlin & Spring Boot yang menerapkan konsep fundamental backend development seperti REST API, validation, service layer, error handling, dan clean architecture dasar.

Project ini dirancang sebagai fondasi backend yang siap dikembangkan ke level production.

🎯 Tujuan Project

Mempelajari backend development dengan Kotlin

Menerapkan arsitektur backend yang rapi

Memahami alur request → controller → service → response

Menyiapkan portfolio backend untuk GitHub & interview

✨ Fitur Utama

✅ Create User (POST API)

✅ Get All Users (GET API)

✅ Input validation (name & age)

✅ Global error handling

✅ Response API konsisten

✅ Struktur project clean & scalable

✅ Siap dikembangkan ke database & auth

🧰 Tech Stack

Language: Kotlin

Framework: Spring Boot

Build Tool: Gradle

Validation: Jakarta Bean Validation

Web Server: Embedded Tomcat

Data Storage: In-memory (List)

📂 Struktur Project
src/main/kotlin/com/example/kotlinbackend
├── controller
│   └── UserController.kt        # REST API endpoint
├── service
│   └── UserService.kt           # Business logic
├── model
│   └── User.kt                  # Data model + validation
├── dto
│   └── ApiResponse.kt           # Standar response API
├── exception
│   └── GlobalExceptionHandler.kt # Centralized error handling
└── KotlinBackendApplication.kt  # Entry point


📌 Struktur ini mengikuti best practice Spring Boot dan mudah dikembangkan ke project skala besar.

▶️ Cara Menjalankan Project
1️⃣ Prasyarat

Java 17

Git

IntelliJ IDEA (disarankan)

2️⃣ Clone Repository
git clone https://github.com/USERNAME/simple-kotlin-backend-api.git
cd simple-kotlin-backend-api

3️⃣ Jalankan Aplikasi
./gradlew bootRun


Atau langsung run dari IntelliJ IDEA.

4️⃣ Akses Aplikasi
http://localhost:8080

📌 API Endpoint
🔹 POST /users

Menambahkan user baru.

Request Body

{
"name": "ari",
"age": 25
}


Response (201 Created)

{
"success": true,
"message": "User berhasil dibuat",
"data": {
"name": "ari",
"age": 25
}
}

🔹 GET /users

Mengambil semua user.

Response (200 OK)

{
"success": true,
"message": "Berhasil mengambil data",
"data": []
}

❌ Contoh Error Validasi
Name kosong
{
"success": false,
"message": "Validasi gagal",
"data": {
"name": "Name tidak boleh kosong"
}
}

Umur < 18
{
"success": false,
"message": "Validasi gagal",
"data": {
"age": "Umur minimal 18 tahun"
}
}


Status:

400 Bad Request

🧠 Arsitektur & Design Notes

Controller hanya menangani HTTP request/response

Service berisi business logic

Model dilengkapi validasi

Exception handler terpusat (clean & maintainable)

Response API dibuat konsisten untuk frontend