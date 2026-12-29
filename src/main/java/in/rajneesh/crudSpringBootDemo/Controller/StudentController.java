package in.rajneesh.crudSpringBootDemo.Controller;

import in.rajneesh.crudSpringBootDemo.Entity.Student;
import in.rajneesh.crudSpringBootDemo.Service.StudentService;
import jakarta.annotation.PostConstruct;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    private StudentService studentService;
    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }
    @PostMapping("/create")
    public ResponseEntity<Student> createStudent(@RequestBody Student student){
        System.out.println("Inside Student Controller");
       Student createdStudent = studentService.createStudent(student);
        System.out.println("Exiting Student Controller");

       return ResponseEntity
               .status(HttpStatus.CREATED)
               .body(createdStudent);

    }
//    @GetMapping("/get/{id}")
//    public ResponseEntity<Student> getStudent(@PathVariable Long id){
//        Student studentResp = studentService.getStudent(id);
//        if(studentResp == null){
//            return ResponseEntity.notFound().build();
//        }
//        return ResponseEntity.ok(studentResp);
//    }
    @GetMapping("/getAll")
    public ResponseEntity<List<Student>> getAllStudent(){
        List<Student> studentlist = studentService.getAllStudent();
        if(studentlist.isEmpty()){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(studentlist);
    }
    //update method
        @PutMapping("/update/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id,
                                                 @RequestBody Student studentReq){
        Student studentResp = studentService.updateStudent(id,studentReq);
        if(studentResp == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(studentResp);
    }
    @DeleteMapping("/delete/{id}")
        public ResponseEntity<String> deleteStudent(@PathVariable Long id){
        Boolean isDeleted = studentService.deleteStudent(id);
        if(!isDeleted){
            return ResponseEntity.notFound().build();

        }
        return ResponseEntity.ok("Record Deleted");

    }


}
