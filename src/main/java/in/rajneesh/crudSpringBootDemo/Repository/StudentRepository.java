package in.rajneesh.crudSpringBootDemo.Repository;

import in.rajneesh.crudSpringBootDemo.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;


public interface StudentRepository extends JpaRepository<Student, Long> {


//    public Student saveStudent(Student studentReq){
//        System.out.println("Inside Student Repository");
//        System.out.println("Exiting Student Repository");
//        Student s1 = new Student();
//        s1.setName("Rajneesh");
//        s1.setAge(30);
//        s1.setEmail("rajneesh06784raj@gmail.com");
//        s1.setRollno(101);
//        s1.setSubject("Spring Framework");
//        return s1;

    }


