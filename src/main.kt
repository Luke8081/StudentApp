fun main(args: Array<String>) {
    enrolStudent()
}

fun getStudentDetails() : MutableList<Student> {
    var enrolledStudents = mutableListOf<Student>()
    var name = ""
    println("Name: ")
    name = readln()
    while(name != "quit"){

        println("Course: ")
        var course = readln()
        println("Mark: ")
        var mark = readln().toInt()

        val student = Student("2", name = name, course = course, mark = mark)
        println(student.toString())
        enrolledStudents.add(student)

        println("Name: ")
        name = readln()
    }
    return enrolledStudents
}

fun enrolStudent(){
    var enrolStudent = getStudentDetails()

}