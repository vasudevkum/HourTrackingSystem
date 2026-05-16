package in.sp.main.repository;

import java.time.LocalDate;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.sp.main.entity.Hour;
import in.sp.main.entity.Student;

@Repository
public interface HourRepository extends JpaRepository<Hour,Integer> {
	
 Optional<Hour>  findByStudentAndDate(Student std,LocalDate date);
}
