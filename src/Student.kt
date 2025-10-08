class Student(val id: String, var name: String, var course: String, var mark: Int) {
    /*
    var id = 0
    val name : String
    var course : String
    var mark: String


    init {
        this.name = uName
        this.course = ucourse
        this.mark = umark
    }
    */
    public override fun toString() : String {
        return "ID=$id, name=$name, course=$course, mark=$mark"
    }

}