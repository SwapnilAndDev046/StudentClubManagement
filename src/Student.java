import java.util.Objects;

public class Student {
    private int id;
    private String name;
    private String classroom;
//    private Object Objects;

    Student(int id, String name, String classroom){
        this.id = id;
        this.classroom=  classroom;
        this.name = name;
    }

    @Override
    public boolean equals(Object o) {
        if(this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return id == student.id && Objects.equals(name, student.name) && Objects.equals(classroom, student.classroom);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, classroom);
    }

    public String getClassroom() {
        return classroom;
    }

    public void setClassroom(String classroom) {
        this.classroom = classroom;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
