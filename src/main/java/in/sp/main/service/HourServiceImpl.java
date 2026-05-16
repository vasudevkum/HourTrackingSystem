Hpackage in.sp.main.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.sp.main.dto.HourRequestDTO;
import in.sp.main.entity.Hour;
import in.sp.main.repository.HourRepository;
import in.sp.main.repository.StudentRepository;
import in.sp.main.entity.Student;

@Service
public class HourServiceImpl implements HourService {
	
	@Autowired
	private HourRepository rep;
	@Autowired
	private StudentRepository repo;

	@Override
	public Hour createandUpdateHour(HourRequestDTO request) {
		// TODO Auto-generated method stub
		  Student student = repo.findById(request.getStudentID())
		            .orElseThrow(() -> new RuntimeException("Student not found"));
		
		 Optional<Hour> existing=rep.findByStudentAndDate(student,request.getDate());
		 Hour hour;
		 
		 if(existing.isPresent())
			 
			 
		 {
			 hour=existing.get();
             int newHour=hour.getHours()+request.getHours();
			 hour.setHours(newHour);
		 }
		 else
		 {
			 hour=new Hour();
			 hour.setStudent(student);
			 hour.setDate(request.getDate());
			 hour.setHours(request.getHours());
		 }
		 
		 rep.save(hour);
		 
		 
		 student.setTotalHours(student.getTotalHours()+request.getHours());
		 repo.save(student);
		 
		 
		 
		
		
		return  hour;
		
	}
	

}
