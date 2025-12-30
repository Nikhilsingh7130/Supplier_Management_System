
package com.kiet.stapi;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/students")
public class StudentController {

    private List<Student> students = new ArrayList<>();

    // GET
    @GetMapping
    public List<Student> getAll() {
        return students;
    }

    // POST
    @PostMapping
    public Student add(@RequestBody Student std) {
        students.add(std);
        return std;
    }

    // PUT (UPDATE)
    @PutMapping("/{roll}")
    public String update(@PathVariable int roll,
                         @RequestBody Map<String, String> body) {

        for (Student s : students) {
            if (s.getRoll() == roll) {
                s.setName(body.get("name"));
                s.setBranch(body.get("branch"));
                return "Supplier updated";
            }
        }
        return "Supplier not found";
    }


    // DELETE
    @DeleteMapping("/{roll}")
    public String delete(@PathVariable int roll) {
        Iterator<Student> it = students.iterator();
        while (it.hasNext()) {
            if (it.next().getRoll() == roll) {
                it.remove();
                return "Supplier deleted";
            }
        }
        return "Supplier not found";
    }
}
