package in.sp.main.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Student {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer id;
	private String  name;
	private Integer totalHours;
	
	
	
	public Integer getTotalHours() {
		return totalHours;
	}


	public void setTotalHours(Integer totalHours) {
		this.totalHours = totalHours;
	}


	private int age;


	public Integer getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public int getAge() {
		return age;
	}


	public void setAge(Integer age) {
		this.age = age;
	}


	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}


	public Student(Integer id, String name, Integer totalHours, int age) {
		super();
		this.id = id;
		this.name = name;
		this.totalHours = totalHours;
		this.age = age;
	}


	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", totalHours=" + totalHours + ", age=" + age + "]";
	}
	
	


//	public Student(Integer id, String name, int age) {
//		super();
//		this.id = id;
//		this.name = name;
//		this.age = age;
//	}
//
//
//	@Override
//	public String toString() {
//		return "Student [id=" + id + ", name=" + name + ", age=" + age + "]";
//	}
	
	
	
	

}
