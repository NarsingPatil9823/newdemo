package org.example.entity;

import jakarta.persistence.*;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.List;
import java.util.Scanner;

public class MainAPP {

    public static void main(String[] args) {
        Configuration configuration = new Configuration().configure("hibernate.cfg.xml");
        configuration.addAnnotatedClass(Student.class);
        configuration.addAnnotatedClass(Course.class);

        try (SessionFactory sessionFactory = configuration.buildSessionFactory();
             Scanner sc = new Scanner(System.in)) {

            boolean exit = false;

            while (!exit) {
                System.out.println("\n--- Simple Console CRUD ---");
                System.out.println("1. Add Student");
                System.out.println("2. View Students");
                System.out.println("3. Update Student");
                System.out.println("4. Delete Student");
                System.out.println("5. Add Course");
                System.out.println("6. View Courses");
                System.out.println("7. Update Course");
                System.out.println("8. Delete Course");
                System.out.println("0. Exit");
                System.out.print("Choose option: ");

                int choice = sc.nextInt();
                sc.nextLine(); // consume newline
                switch (choice) {
                    case 1 -> addStudent(sessionFactory, sc);
                    case 2 -> viewStudents(sessionFactory);
                    case 3 -> updateStudent(sessionFactory, sc);
                    case 4 -> deleteStudent(sessionFactory, sc);
                    case 5 -> addCourse(sessionFactory, sc);
                    case 6 -> viewCourses(sessionFactory);
                    case 7 -> updateCourse(sessionFactory, sc);
                    case 8 -> deleteCourse(sessionFactory, sc);
                    case 0 -> exit = true;
                    default -> System.out.println("Invalid choice!");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // --- CRUD METHODS ---

    // Student CRUD
    private static void addStudent(SessionFactory sf, Scanner sc) {
        System.out.print("Enter student name: ");
        String name = sc.nextLine();
        System.out.print("Enter age: ");
        int age = sc.nextInt();
        sc.nextLine();

        try (Session session = sf.openSession()) {
            Transaction tx = session.beginTransaction();
            session.persist(new Student(name, age));
            tx.commit();
            System.out.println("Student added!");
        }
        // Print all students after addition
        viewStudents(sf);
    }

    private static void viewStudents(SessionFactory sf) {
        try (Session session = sf.openSession()) {
            List<Student> students = session.createQuery("from Student s order by s.id", Student.class).list();
            System.out.println("Students:");
            students.forEach(System.out::println);
        }
        // Print all students after addition

    }

    private static void updateStudent(SessionFactory sf, Scanner sc) {
        System.out.print("Enter student ID to update: ");
        Long id = sc.nextLong();
        sc.nextLine();

        try (Session session = sf.openSession()) {
            Transaction tx = session.beginTransaction();
            Student s = session.get(Student.class, id);
            if (s != null) {
                System.out.print("Enter new name: ");
                s.setName(sc.nextLine());
                System.out.print("Enter new age: ");
                s.setAge(sc.nextInt());
                sc.nextLine();
                session.merge(s);
                tx.commit();
                System.out.println("Student updated!");
            } else {
                System.out.println("Student not found!");
            }
        }
        // Print all students after addition
        viewStudents(sf);
    }

    private static void deleteStudent(SessionFactory sf, Scanner sc) {
        System.out.print("Enter student ID to delete: ");
        Long id = sc.nextLong();
        sc.nextLine();

        try (Session session = sf.openSession()) {
            Transaction tx = session.beginTransaction();
            Student s = session.get(Student.class, id);
            if (s != null) {
                session.remove(s);
                tx.commit();
                System.out.println("Student deleted!");
            } else {
                System.out.println("Student not found!");
            }
        }
        // Print all students after addition
        viewStudents(sf);
    }

    // Course CRUD
    private static void addCourse(SessionFactory sf, Scanner sc) {
        System.out.print("Enter course name: ");
        String name = sc.nextLine();

        try (Session session = sf.openSession()) {
            Transaction tx = session.beginTransaction();
            session.persist(new Course(name));
            tx.commit();
            System.out.println("Course added!");
        }
        // Print all students after addition
        viewStudents(sf);
    }

    private static void viewCourses(SessionFactory sf) {
        try (Session session = sf.openSession()) {
            List<Course> courses = session.createQuery("from Course c order by c.id", Course.class).list();
            System.out.println("Courses:");
            courses.forEach(System.out::println);
        }
    }

    private static void updateCourse(SessionFactory sf, Scanner sc) {
        System.out.print("Enter course ID to update: ");
        Long id = sc.nextLong();
        sc.nextLine();

        try (Session session = sf.openSession()) {
            Transaction tx = session.beginTransaction();
            Course c = session.get(Course.class, id);
            if (c != null) {
                System.out.print("Enter new name: ");
                c.setName(sc.nextLine());
                session.merge(c);
                tx.commit();
                System.out.println("Course updated!");
            } else {
                System.out.println("Course not found!");
            }
        }
        // Print all courses after addition
        viewCourses(sf);
    }

    private static void deleteCourse(SessionFactory sf, Scanner sc) {
        System.out.print("Enter course ID to delete: ");
        Long id = sc.nextLong();
        sc.nextLine();

        try (Session session = sf.openSession()) {
            Transaction tx = session.beginTransaction();
            Course c = session.get(Course.class, id);
            if (c != null) {
                session.remove(c);
                tx.commit();
                System.out.println("Course deleted!");
            } else {
                System.out.println("Course not found!");
            }
        }
        // Print all courses after addition
        viewCourses(sf);
    }

}


/*Sample Output:--------------------------------------------------------------------------------------
--- Simple Console CRUD ---
1. Add Student
2. View Students
3. Update Student
4. Delete Student
5. Add Course
6. View Courses
7. Update Course
8. Delete Course
0. Exit
Choose option: 2
Hibernate: select s1_0.stud_id,s1_0.stud_age,s1_0.stud_name from student s1_0 order by s1_0.stud_id
Students:
Hibernate: select c1_0.stud_id,c1_1.course_id,c1_1.course_name from stud_course c1_0 join course c1_1 on c1_1.course_id=c1_0.course_id where c1_0.stud_id=?
Student{id=1, name='Narsing Patil', age=24, courses=[]}
Hibernate: select c1_0.stud_id,c1_1.course_id,c1_1.course_name from stud_course c1_0 join course c1_1 on c1_1.course_id=c1_0.course_id where c1_0.stud_id=?
Student{id=2, name='Bob', age=22, courses=[]}
Hibernate: select c1_0.stud_id,c1_1.course_id,c1_1.course_name from stud_course c1_0 join course c1_1 on c1_1.course_id=c1_0.course_id where c1_0.stud_id=?
Student{id=3, name='Alice', age=20, courses=[]}
Hibernate: select c1_0.stud_id,c1_1.course_id,c1_1.course_name from stud_course c1_0 join course c1_1 on c1_1.course_id=c1_0.course_id where c1_0.stud_id=?
Student{id=4, name='Bob', age=22, courses=[]}
Hibernate: select c1_0.stud_id,c1_1.course_id,c1_1.course_name from stud_course c1_0 join course c1_1 on c1_1.course_id=c1_0.course_id where c1_0.stud_id=?
Student{id=5, name='Narsing', age=24, courses=[]}
Hibernate: select c1_0.stud_id,c1_1.course_id,c1_1.course_name from stud_course c1_0 join course c1_1 on c1_1.course_id=c1_0.course_id where c1_0.stud_id=?
Student{id=6, name='Patil', age=25, courses=[]}
Hibernate: select c1_0.stud_id,c1_1.course_id,c1_1.course_name from stud_course c1_0 join course c1_1 on c1_1.course_id=c1_0.course_id where c1_0.stud_id=?
Student{id=7, name='Dinesh', age=23, courses=[]}
Hibernate: select c1_0.stud_id,c1_1.course_id,c1_1.course_name from stud_course c1_0 join course c1_1 on c1_1.course_id=c1_0.course_id where c1_0.stud_id=?
Student{id=8, name='Ajay', age=24, courses=[]}

--- Simple Console CRUD ---
1. Add Student
2. View Students
3. Update Student
4. Delete Student
5. Add Course
6. View Courses
7. Update Course
8. Delete Course
0. Exit
Choose option: 4
Enter student ID to delete: 1
Hibernate: select s1_0.stud_id,s1_0.stud_age,s1_0.stud_name from student s1_0 where s1_0.stud_id=?
Hibernate: select c1_0.stud_id,c1_1.course_id,c1_1.course_name from stud_course c1_0 join course c1_1 on c1_1.course_id=c1_0.course_id where c1_0.stud_id=?
Hibernate: delete from student where stud_id=?
Student deleted!
Hibernate: select s1_0.stud_id,s1_0.stud_age,s1_0.stud_name from student s1_0 order by s1_0.stud_id
Students:
Hibernate: select c1_0.stud_id,c1_1.course_id,c1_1.course_name from stud_course c1_0 join course c1_1 on c1_1.course_id=c1_0.course_id where c1_0.stud_id=?
Student{id=2, name='Bob', age=22, courses=[]}
Hibernate: select c1_0.stud_id,c1_1.course_id,c1_1.course_name from stud_course c1_0 join course c1_1 on c1_1.course_id=c1_0.course_id where c1_0.stud_id=?
Student{id=3, name='Alice', age=20, courses=[]}
Hibernate: select c1_0.stud_id,c1_1.course_id,c1_1.course_name from stud_course c1_0 join course c1_1 on c1_1.course_id=c1_0.course_id where c1_0.stud_id=?
Student{id=4, name='Bob', age=22, courses=[]}
Hibernate: select c1_0.stud_id,c1_1.course_id,c1_1.course_name from stud_course c1_0 join course c1_1 on c1_1.course_id=c1_0.course_id where c1_0.stud_id=?
Student{id=5, name='Narsing', age=24, courses=[]}
Hibernate: select c1_0.stud_id,c1_1.course_id,c1_1.course_name from stud_course c1_0 join course c1_1 on c1_1.course_id=c1_0.course_id where c1_0.stud_id=?
Student{id=6, name='Patil', age=25, courses=[]}
Hibernate: select c1_0.stud_id,c1_1.course_id,c1_1.course_name from stud_course c1_0 join course c1_1 on c1_1.course_id=c1_0.course_id where c1_0.stud_id=?
Student{id=7, name='Dinesh', age=23, courses=[]}
Hibernate: select c1_0.stud_id,c1_1.course_id,c1_1.course_name from stud_course c1_0 join course c1_1 on c1_1.course_id=c1_0.course_id where c1_0.stud_id=?
Student{id=8, name='Ajay', age=24, courses=[]}

--- Simple Console CRUD ---
1. Add Student
2. View Students
3. Update Student
4. Delete Student
5. Add Course
6. View Courses
7. Update Course
8. Delete Course
0. Exit
Choose option: 8
Enter course ID to delete: 1
Hibernate: select c1_0.course_id,c1_0.course_name from course c1_0 where c1_0.course_id=?
Hibernate: delete from course where course_id=?
Course deleted!
Hibernate: select c1_0.course_id,c1_0.course_name from course c1_0 order by c1_0.course_id
Courses:
Hibernate: select s1_0.course_id,s1_1.stud_id,s1_1.stud_age,s1_1.stud_name from stud_course s1_0 join student s1_1 on s1_1.stud_id=s1_0.stud_id where s1_0.course_id=?
Course{id=2, name='Physics', students=[]}
Hibernate: select s1_0.course_id,s1_1.stud_id,s1_1.stud_age,s1_1.stud_name from stud_course s1_0 join student s1_1 on s1_1.stud_id=s1_0.stud_id where s1_0.course_id=?
Course{id=3, name='Advanced Mathematics', students=[]}
Hibernate: select s1_0.course_id,s1_1.stud_id,s1_1.stud_age,s1_1.stud_name from stud_course s1_0 join student s1_1 on s1_1.stud_id=s1_0.stud_id where s1_0.course_id=?
Course{id=5, name='Mathematics', students=[]}
Hibernate: select s1_0.course_id,s1_1.stud_id,s1_1.stud_age,s1_1.stud_name from stud_course s1_0 join student s1_1 on s1_1.stud_id=s1_0.stud_id where s1_0.course_id=?
Course{id=6, name='Physics', students=[]}
Hibernate: select s1_0.course_id,s1_1.stud_id,s1_1.stud_age,s1_1.stud_name from stud_course s1_0 join student s1_1 on s1_1.stud_id=s1_0.stud_id where s1_0.course_id=?
Course{id=7, name='BE', students=[]}

--- Simple Console CRUD ---
1. Add Student
2. View Students
3. Update Student
4. Delete Student
5. Add Course
6. View Courses
7. Update Course
8. Delete Course
0. Exit
Choose option:
==================================================================================================================================================================
Q2.Use Pom.xml Dependencies for Hibernate 6.x, H2 Database, and any other required libraries.
 use 6.4.4.Final for Hibernate version.
 -------------------
 <?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 http://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <groupId>org.example</groupId>
    <artifactId>MaveanCrud</artifactId>
    <version>1.0-SNAPSHOT</version>

    <properties>
        <maven.compiler.source>23</maven.compiler.source>
        <maven.compiler.target>23</maven.compiler.target>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>
    <dependencies>
        <!-- Hibernate Core -->
        <dependency>
            <groupId>org.hibernate.orm</groupId>
            <artifactId>hibernate-core</artifactId>
            <version>6.4.4.Final</version>
        </dependency>

        <!-- Jakarta Persistence API -->
        <dependency>
            <groupId>jakarta.persistence</groupId>
            <artifactId>jakarta.persistence-api</artifactId>
            <version>3.1.0</version>
        </dependency>

        <!-- PostgreSQL JDBC Driver -->
        <dependency>
            <groupId>org.postgresql</groupId>
            <artifactId>postgresql</artifactId>
            <version>42.7.2</version>
        </dependency>

        <!-- JAXB Runtime (REQUIRED for Hibernate XML config) -->
        <dependency>
            <groupId>org.glassfish.jaxb</groupId>
            <artifactId>jaxb-runtime</artifactId>
            <version>4.0.4</version>
        </dependency>

        <!-- SLF4J API and Simple Binding -->
        <dependency>
            <groupId>org.slf4j</groupId>
            <artifactId>slf4j-api</artifactId>
            <version>2.0.7</version>
        </dependency>

        <dependency>
            <groupId>org.slf4j</groupId>
            <artifactId>slf4j-simple</artifactId>
            <version>2.0.7</version>
        </dependency>

        <!-- JCache API -->
        <dependency>
            <groupId>javax.cache</groupId>
            <artifactId>cache-api</artifactId>
            <version>1.1.1</version>
        </dependency>
    </dependencies>
</project>
=========================================================================================================================================
Q3.hibernate.cfg.xml file for PostgreSQL database connection and Hibernate settings.
-------
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE hibernate-configuration PUBLIC
        "-//Hibernate/Hibernate Configuration DTD 3.0//EN"
        "http://www.hibernate.org/dtd/hibernate-configuration-3.0.dtd">

<hibernate-configuration>
    <session-factory>
        <!-- JDBC Database connection settings -->
        <property name="hibernate.connection.driver_class">org.postgresql.Driver</property>
        <property name="hibernate.connection.url">jdbc:postgresql://localhost:5432/mydb</property>
        <property name="hibernate.connection.username">postgres</property>
        <property name="hibernate.connection.password">root</property>

        <!-- SQL dialect -->
        <property name="hibernate.dialect">org.hibernate.dialect.PostgreSQLDialect</property>

        <!-- HBM2DDL -->
        <property name="hibernate.hbm2ddl.auto">update</property>

        <!-- Show SQL -->
        <property name="hibernate.show_sql">true</property>
        <property name="hibernate.format_sql">false</property>

        <!-- Correct Mappings -->
        <mapping class="org.example.entity.Student"/>
        <mapping class="org.example.entity.Course"/>

    </session-factory>
</hibernate-configuration>
==================================================================================================
1.Query to fetch all courses sorted by course name.final output should be like below.
"course_id"	   "course_name"
2	           "Physics"
3	           "Advanced Mathematics"
5	           "Mathematics"
6	           "Physics"
7	            "BE"
----------------------------------------------------------------------------------
2.Query to fetch all students having age greater than 20.final output should be like below.
"stud_id"	"stud_age"	"stud_name"
2	         22	         "Bob"
3	         20	         "Alice"
4	         22	         "Bob"
5	         24	         "Narsing"
6	         25	         "Patil"
7	         23	         "Dinesh"
8	         24	         "Ajay"


 */

