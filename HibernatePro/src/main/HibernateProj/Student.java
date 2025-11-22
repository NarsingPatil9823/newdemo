package narsing.patil.Stud;

import jakarta.persistence.*;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.hibernate.annotations.Cache;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="student")
@Cacheable
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class Student{

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name="stud_id")
    private Long id;

    @Column(name="stud_name")
    private String name;

    @Column(name="stud_age")
    private int age;

    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(
            name="stud_course",
            joinColumns = @JoinColumn(name="student_id"),// Foreign key in join table for this entity
            inverseJoinColumns = @JoinColumn(name="course_id") // Foreign key in join table for other entity
           )
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    private List<Course> courses=new ArrayList<>();


    public Student() {
    }

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public List<Course> getCours() {
        return courses;
    }

    public void setCours(List<Course> cours) {
        this.courses = cours;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", cours=" + courses +
                '}';
    }
}

/*
1️⃣ Student Table
ColumnName	DataType	 Notes
-------------------------------------
student_id	INT	        PrimaryKey
name	    VARCHAR  	Studentname
age	        INT	        Studentage
----------------------------------------------------
2️⃣ Course Table
ColumnName	DataType	Notes
---------------------------
course_id	INT	        Primary Key
title	    VARCHAR	    Course name
credits	    INT	        Number of credits
----------------------------------------------------
3️⃣ Join Table (student_course)
This table links Students and Courses. It contains foreign keys from both tables.

Column Name  	Data    Type	Notes
student_id	    INT	      FK → Student.student_id
course_id	    INT       FK → Course.course_id

student_id comes from joinColumns = @JoinColumn(name = "student_id")

course_id comes from inverseJoinColumns = @JoinColumn(name = "course_id")
Each row represents one enrollment of a student in a course.

4️⃣ Example Data
Students
-----------
student_id	name	age
1	        John	21
2	        Alice	22
---------------------------------------------------------------
Courses
------------
course_id	title	   credits
101	         Math	    4
102	         Physics	3
------------------------------
Join Table: student_course
student_id	   course_id
1	            101
1	            102
2	            101
------------------------------------
✅ Summary
joinColumns → column in join table pointing to this entity (Student).
inverseJoinColumns → column in join table pointing to the other entity (Course).

The join table is automatically created by Hibernate ORM when hbm2ddl.auto=update or create.
=================================================================================================================================

 1. What @JoinTable Does
---------------------------
In a Many-to-Many relationship, there is no foreign key in either entity’s table directly. Instead, Hibernate creates a join table to link them.
Example:

Student table: student_id, name, age
Course table: course_id, title, credits
Join table: student_course with two foreign keys:

student_course
--------------
student_id  (FK → student.student_id)
course_id   (FK → course.course_id)

This is how Hibernate knows which student is enrolled in which course.
--------------------------------

2. What joinColumns Means
---------------
joinColumns = @JoinColumn(name = "student_id")

This specifies the foreign key column in the join table that refers to THIS entity (Student).
Student is the owning side of the relationship.
The column student_id in student_course will reference student.student_id.

3. What inverseJoinColumns Means
-----------------------------------------
inverseJoinColumns = @JoinColumn(name = "course_id")
This specifies the foreign key column in the join table that refers to the OTHER entity (Course).
The column course_id in student_course will reference course.course_id.

---------------------------------------
 4. Putting It Together
-----------------------------------------
@ManyToMany
@JoinTable(
    name = "student_course",
    joinColumns = @JoinColumn(name = "student_id"),   // refers to Student
    inverseJoinColumns = @JoinColumn(name = "course_id") // refers to Course
)
private List<Course> courses;

name = "student_course" → the join table name.
joinColumns → column in join table pointing to this entity (Student).
inverseJoinColumns → column in join table pointing to the other entity (Course).

🔹 5. Important Notes
---------------------------
The owning side is the entity where you define @JoinTable.
The inverse side uses mappedBy = "courses" and does not define @JoinTable.
This ensures Hibernate doesn’t create two join tables for the same relationship.
-----------------------------------------------------------------------------------------
 1️⃣ Owning vs Inverse Side in Many-to-Many

In a Many-to-Many relationship:

Owning side → the entity that actually manages the join table (defines @JoinTable).

Inverse side → the entity that just references the relationship using mappedBy.

2️⃣ What happens if you don’t define an owning side

Example:

@Entity
public class Student {
    @ManyToMany(mappedBy = "students")
    private List<Course> courses;
}

@Entity
public class Course {
    @ManyToMany
    private List<Student> students;
}


Here, Course is the owning side (because it has @ManyToMany without mappedBy)
Student is the inverse side (mappedBy = "students")

✅ This works because Hibernate needs an owning side to write to the join table.
3️⃣ What if both sides have mappedBy or neither defines @JoinTable?
If both sides use mappedBy → Hibernate doesn’t know who owns the relationship, and you will get:
org.hibernate.MappingException: Both sides are marked as inverse
If neither side defines mappedBy or @JoinTable → Hibernate creates two join tables (one per side).

Example:
@ManyToMany
private List<Course> courses;  // no @JoinTable, no mappedBy
---------------------------------------------------
Hibernate will create student_courses and course_students, which is usually not what you want.
-------------------
4️⃣ Key Takeaways
Case	                                            Result
Owning side defined,                                inverse side uses mappedBy	✅ Works, one join table, Hibernate manages it correctly
Both sides use mappedBy	                            ❌ Error, Hibernate doesn’t know who owns the relationship
Neither side uses mappedBy or defines join table	⚠️ Hibernate creates two join tables, data duplication risk
-------------------
️⃣ Rule of Thumb

Always define an owning side.
Use the other side as inverse with mappedBy.
Owning side is usually the entity that “initiates” the relationship in your domain logic.
===============================================================================================
Scenario 1: Owning side defined (correct way)

Suppose we have:

@Entity
public class Student {
    @Id
    private int id;

    @ManyToMany(mappedBy = "students")  // inverse side
    private List<Course> courses;
}

@Entity
public class Course {
    @Id
    private int id;

    @ManyToMany  // owning side
    @JoinTable(
        name = "student_course",
        joinColumns = @JoinColumn(name = "course_id"),
        inverseJoinColumns = @JoinColumn(name = "student_id")
    )
    private List<Student> students;
}


Tables created:

Student Table
student_id	name
1	John
2	Alice
Course Table
course_id	title
101	Math
102	Physics
Join Table: student_course
course_id	student_id
101	1
101	2
102	1

✅ Only one join table is created, and Hibernate knows who owns it.

Scenario 2: No owning side defined (both sides inverse)
@Entity
public class Student {
    @Id
    private int id;

    @ManyToMany(mappedBy = "students")
    private List<Course> courses;  // inverse
}

@Entity
public class Course {
    @Id
    private int id;

    @ManyToMany(mappedBy = "courses")
    private List<Student> students; // also inverse
}


Tables created:

Hibernate does not know who owns it → will throw:

org.hibernate.MappingException: Both sides are marked as inverse


❌ No join table is created correctly.

Scenario 3: Neither side has mappedBy (both sides owning)
@Entity
public class Student {
    @ManyToMany
    private List<Course> courses;  // owning
}

@Entity
public class Course {
    @ManyToMany
    private List<Student> students; // owning
}


Tables created:

Hibernate creates two join tables, one for each side:

1.student_courses
--------------------------------
| student_id | course_id |
|------------|-----------|
| 1          | 101       |
|------------|-----------|

2.course_students
--------------------------------
| course_id | student_id |
|-----------|-----------|
| 101       | 1         |
|-----------|-----------|

⚠️ This is usually not desired, duplicates data, and confuses queries.
✅ Summary Table
Owning Side	Inverse Side	     Result
-------------------------------------------------------------------------------
Defined	mappedBy	             ✅ One join table, works correctly
Both mappedBy		             ❌ Hibernate error: “Both sides are inverse”
Neither mappedBy		         ⚠️ Two join tables created, duplicates risk
 */