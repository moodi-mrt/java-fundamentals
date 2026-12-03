package org.example.Controller;

import org.example.Model.Instructor;
import org.example.Service.InstructorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/Instructor")
public class InstructorController {

    private InstructorService instructorService;

    public InstructorController(InstructorService instructorService){
        this.instructorService = instructorService;
    }

    @PostMapping
    public ResponseEntity<String> CreatInstructor(@RequestBody Instructor instructor){
        instructorService.CreateInstructor(instructor);

        return ResponseEntity.ok("Instructor is Created");
    }

    @GetMapping("{id}")
    public Instructor GetInstructorById(@RequestParam Long id){
        return instructorService.findById(id).orElseThrow(() -> new RuntimeException("Instructor not found"));


    }

    @GetMapping
    public ResponseEntity<List<Instructor>> GetAllInstructors(){
        List<Instructor>  instructorList = instructorService.findAll();
        return ResponseEntity.ok(instructorList);

    }

    @DeleteMapping("{id}")
    public Instructor DeleteInstructorbyId(@RequestParam Long id){
       return instructorService.findById(id).orElseThrow(() -> new RuntimeException("Instructor not found"));
    }
}
