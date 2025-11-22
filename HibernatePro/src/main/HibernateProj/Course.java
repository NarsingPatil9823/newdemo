package narsing.patil.Stud;

import jakarta.persistence.*;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.hibernate.annotations.Cache;
import java.util.ArrayList;
import java.util.List;
@Entity
@Table(name="course")
@Cacheable
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name="course_id")
    private Long id;

    @Column(name="course_name")
    private String courseName;

    @Column(name="course_marks")
    private int marks;

    //inverse side of the many to many relation
    @ManyToMany(mappedBy = "courses")

    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    private List<Student> student=new ArrayList<>();

    public Course() {
    }
    public Course(String courseName, int marks) {
        this.courseName = courseName;
        this.marks = marks;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }

    public List<Student> getStudent() {
        return student;
    }

    public void setStudent(List<Student> student) {
        this.student = student;
    }

    @Override
    public String toString() {
        return "Course{" +
                "id=" + id +
                ", courseName='" + courseName + '\'' +
                ", marks=" + marks +
                ", student=" + student +
                '}';
    }
}
