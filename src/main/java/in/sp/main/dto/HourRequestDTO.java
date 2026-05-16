package in.sp.main.dto;

import java.time.LocalDate;

public class HourRequestDTO {
	
	private Integer studentID;
	private LocalDate date;
	private Integer hours;
	public Integer getStudentID() {
		return studentID;
	}
	public void setStudentID(Integer studentID) {
		this.studentID = studentID;
	}
	public LocalDate getDate() {
		return date;
	}
	public void setDate(LocalDate date) {
		this.date = date;
	}
	public Integer getHours() {
		return hours;
	}
	public void setHours(Integer hours) {
		this.hours = hours;
	}
	@Override
	public String toString() {
		return "HourRequestDTO [studentID=" + studentID + ", date=" + date + ", hours=" + hours + "]";
	}
	public HourRequestDTO(Integer studentID, LocalDate date, Integer hours) {
		super();
		this.studentID = studentID;
		this.date = date;
		this.hours = hours;
	}
	public HourRequestDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	

}

