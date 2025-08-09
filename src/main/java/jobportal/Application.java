package jobportal;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
@Entity
public class Application {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private int userid;
	private String status;
	private String date;
	private String designation;
	private double salary;
	private int experience;
	private String location;
	private String skills;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	
	public int getUserid() {
		return userid;
	}
	public void setUserid(int userid) {
		this.userid = userid;
	}
	public String getStatus() {
		return status;
	}
	
	public void setStatus(String status) {
		this.status = status;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	public String getDesignation() {
		return designation;
	}
	public void setDesignation(String designation) {
		this.designation = designation;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public int getExperience() {
		return experience;
	}
	public void setExperience(int experience) {
		this.experience = experience;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public String getSkills() {
		return skills;
	}
	public void setSkills(String skills) {
		this.skills = skills;
	}
	public Application(int id, int userid, String status, String date, String designation, double salary,
			int experience, String location, String skills) {
		super();
		this.id = id;
		this.userid = userid;
		this.status = status;
		this.date = date;
		this.designation = designation;
		this.salary = salary;
		this.experience = experience;
		this.location = location;
		this.skills = skills;
	}
	public Application() {
		super();
	}
	@Override
	public String toString() {
		return "Application [id=" + id + ", userid=" + userid + ", status=" + status + ", date=" + date
				+ ", designation=" + designation + ", salary=" + salary + ", experience=" + experience + ", location="
				+ location + ", skills=" + skills + "]";
	}
	

}
