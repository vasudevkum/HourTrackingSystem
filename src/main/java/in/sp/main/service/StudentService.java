package in.sp.main.service;

import org.springframework.stereotype.Service;

import in.sp.main.entity.Student;

@Service
public interface StudentService {
	
	
	public Student createStudent(Student request);
	

}
