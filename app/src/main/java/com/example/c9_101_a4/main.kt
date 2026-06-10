package com.example.c9_101_a4

class Student(
    val name: String,
    val program: String,
    val isActive: Boolean
)

class User(
    val userName: String,
    val isVerified: Boolean,
    val followers: Int
) {
    fun showProfile() {
        println("Username: $userName")
        println("Followers: $followers")
        println("Verified User: $isVerified")
    }
}

// CHALLENGE 5
class Employee(
    val name: String,
    val position: String,
    val salary: Double
) {
    fun employeeSummary() {
        println("Name: $name")
        println("Position: $position")
        println("Salary: $salary")
    }
}

class Book(
    val title: String,
    val author: String,
    val year: Int
) {
    fun bookInfo() {
        println("Title: $title")
        println("Author: $author")
        println("Year: $year")
    }
}

fun main() {
    // CHALLENGE 1
    val originalPrice = 99.99
    val discountPercentage = 15.0

    val finalPrice = calculateDiscount(originalPrice, discountPercentage)

    println("Original price: $originalPrice")
    println("Discount: $discountPercentage%")
    println("Final price: %.2f".format(finalPrice))

    // LAMBDA EXAMPLE 1
    val sayHi = { println("Hi!") }
    sayHi()

    // LAMBDA EXAMPLE 2
    val multiply = { number1: Int, number2: Int -> number1 * number2 }
    println(multiply(4, 5))

    // LAMBDA THAT PRINTS "WELCOME"
    val welcome = { println("Welcome") }
    welcome()

    // LAMBDA THAT ADD 2 INTEGER NUMBERS
    val addNumbers = { number1: Int, number2: Int -> number1 + number2 }
    val result = addNumbers(5, 3)
    println("Sum: $result")

    // CHALLENGE 3
    println("---------------------------------------")
    val isEven = { number: Int -> number % 2 == 0 }
    println(isEven(4))
    println(isEven(7))

    // CLASSES AND OBJECTS
    println("---------------------------------------")
    val student1 = Student(name = "Paola", program = "MDI2", isActive = true)
    val student2 = Student(name = "Ramone", program = "MDI2", isActive = true)
    val student3 = Student(name = "Wendell", program = "MDI2", isActive = true)

    println("========== STUDENT 1 ==========")
    println("Name: ${student1.name}")
    println("Program: ${student1.program}")
    println("Is an active student? ${student1.isActive}")

    println("\n========== STUDENT 2 ==========")
    println("Name: ${student2.name}")
    println("Program: ${student2.program}")
    println("Is an active student? ${student2.isActive}")

    println("\n========== STUDENT 3 ==========")
    println("Name: ${student3.name}")
    println("Program: ${student3.program}")
    println("Is an active student? ${student3.isActive}")

    // CLASSES WITH FUNCTIONS AND OBJECTS
    println("\n========== CLASSES WITH FUNCTIONS AND OBJECTS ==========")
    val user1 = User(userName = "@ana_dev", isVerified = true, followers = 123456)

    println("========== USER 1 ==========")
    user1.showProfile()

    // CHALLENGE 4
    println("\n----------Challenge 4----------")
    val book1 = Book(title = "White Nights", author = "Dostoevsky", year = 1848)
    book1.bookInfo()

    println("\n========== CHALLENGE 5 ==========")
    val employee1 = Employee(name = "Paola", position = "Backend Developer", salary = 4000.00)
    val employee2 = Employee(name = "Dayana", position = "Cybersecurity Analyst", salary = 4000.00)

    employee1.employeeSummary()
    println()
    employee2.employeeSummary()

    // NULLABILITY EXAMPLE
    println("\n--------------- NULLABILITY -----------------")
    var middleName: String? = null
    println(middleName)

    var nickname: String? = null
    println(nickname?.length)

    val displayName = nickname ?: "No nickname"
    println(displayName)

    // CHALLENGE 6
    println("---------------------------------------")
    var middleName2: String? = null
    var gpa: Double? = null

    println(middleName2 ?: "No middle name")
    println(gpa ?: "No GPA")
}

// CHALLENGE 1 SESSION 4
fun calculateDiscount(price: Double, discount: Double): Double {
    val discountAmount = price * (discount / 100)
    val finalPrice = price - discountAmount
    return finalPrice
}