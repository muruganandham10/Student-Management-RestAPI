package controller;



import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import model.Students;

@RestController
@RequestMapping("/students")
public class StudentController {
	
	
	
	private List<Students> studentList = new ArrayList<>();
	
	@PostMapping
	public String addStudent(@RequestBody Students student ) {
		studentList.add(student);
		return "Student Inserted Successfully!..";
	}
	
	
	@GetMapping
	public List<Students> getAllStudents() {
		return studentList;
	}
	
	@GetMapping("/{id}")
	public Students getStudentsById(@PathVariable int id) {
		for(Students s: studentList) {
			if(s.getId() == id) {
				return s;
			}
		}
		return null;
	}
	
	@PutMapping("/{id}")
	public String updateStudent(@PathVariable int id,@RequestBody Students update) {
		for(Students s: studentList) {
			if(s.getId() == id) {
				s.setName(update.getName());
				s.setCourse(update.getCourse());
				s.setCollege(update.getCollege());
				s.setAge(update.getAge());
				s.setPhone_no(update.getPhone_no());
				s.setEmail(update.getEmail());
				s.setCity(update.getCity());
				return "Student Updated Successfully!..";
			}
		}
		return "Student Id Not Founded!..";
	}
	
	@DeleteMapping("/{id}")
	public String deleteStudent(@PathVariable int id) {
		boolean removed = studentList.removeIf(s -> s.getId() == id);
		if(removed) {
			return "Student Deleted Successfully!..";
		}
		else {
			return "Student Id Not Found!..";
		}
	}
	
    

       

}
