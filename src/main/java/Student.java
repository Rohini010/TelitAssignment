import java.util.List;

public class Student {
    private String name;
    private  int age;
    private String studentId;
    private List<String> courses;

    public Student(String name, int age, String studentId) {
        if(validAge(age) && validName(name)) {
            this.name = name;
            this.age = age;
            this.studentId = studentId;
        }
    }

    public static  boolean validName(String name){
        if(name!=null && !name.isBlank() && name.matches("[a-zA-Z]+([ '-][a-zA-Z]+)*")){
            return  true;
        }
        else {
            throw new IllegalArgumentException("invalid");
        }
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
    if(validName(name))
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if(validAge(age))
            this.age = age;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public List<String> getCourses() {
        return courses;
    }

    public void setCourses(List<String> courses) {
        this.courses = courses;
    }

    public static boolean validAge(int age){
        if(age>0 && age<=30){
            return  true;
        }
        else{
            throw  new IllegalArgumentException("Invalid age entered!!");
        }


    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", studentId='" + studentId + '\'' +
                ", courses=" + courses +
                '}';
    }
}