
open class Person(var name: String, var address: String) {

    override fun toString(): String {
        return "$name($address)"
    }
}

class Student(name: String, address: String) : Person(name, address) {

    var numCourses = 0

    val courses = mutableListOf<String>()
    val grades = mutableListOf<Int>()

    fun addCourseGrade(course: String, grade: Int) {
        courses.add(course)
        grades.add(grade)
        numCourses++
    }

    fun printGrades() {
        for (i in courses.indices) {
            println("${courses[i]}: ${grades[i]}")
        }
    }

    fun getAverageGrades(): Double {

        if (grades.size == 0) {
            return 0.0
        }

        var sum = 0

        for (i in grades) {
            sum += i
        }

        return sum.toDouble() / grades.size
    }

    override fun toString(): String {
        return "Student: ${super.toString()}"
    }
}

class Teacher(name: String, address: String) : Person(name, address) {

    var numCourses = 0

    val courses = mutableListOf<String>()

    fun addCourse(course: String): Boolean {

        for (i in courses) {
            if (i == course) {
                return false
            }
        }

        courses.add(course)
        numCourses++

        return true
    }

    fun removeCourse(course: String): Boolean {

        for (i in courses.indices) {

            if (courses[i] == course) {
                courses.removeAt(i)
                numCourses--

                return true
            }
        }

        return false
    }

    override fun toString(): String {
        return "Teacher: ${super.toString()}"
    }
}

fun main() {

    val student = Student("Ahmed", "Cairo")

    student.addCourseGrade("Kotlin", 90)
    student.addCourseGrade("Java", 80)
    student.addCourseGrade("Android", 100)

    println(student)

    student.printGrades()

    println("Average = ${student.getAverageGrades()}")

    println("Number of Courses = ${student.numCourses}")

    println()

    val teacher = Teacher("Mohamed", "Giza")

    println(teacher)

    println("Add Kotlin: ${teacher.addCourse("Kotlin")}")
    println("Add Java: ${teacher.addCourse("Java")}")
    println("Add Kotlin Again: ${teacher.addCourse("Kotlin")}")

    println("Remove Java: ${teacher.removeCourse("Java")}")
    println("Remove Python: ${teacher.removeCourse("Python")}")

    println("Number of Courses = ${teacher.numCourses}")
}
