package jobportal;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
@Entity
public class Recruiter {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String organizationName;
	private String organizationpassword;
	private String organizationAbout;
	private String organizationWebsite;
	private int organizationEmployeeCount;
	@OneToMany(cascade = CascadeType.ALL)
	List<Job>jobs;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getOrganizationName() {
		return organizationName;
	}

	public void setOrganizationName(String organizationName) {
		this.organizationName = organizationName;
	}
	

	public String getOrganizationpassword() {
		return organizationpassword;
	}

	public void setOrganizationpassword(String organizationpassword) {
		this.organizationpassword = organizationpassword;
	}

	public String getOrganizationAbout() {
		return organizationAbout;
	}

	public void setOrganizationAbout(String organizationAbout) {
		this.organizationAbout = organizationAbout;
	}

	public String getOrganizationWebsite() {
		return organizationWebsite;
	}

	public void setOrganizationWebsite(String organizationWebsite) {
		this.organizationWebsite = organizationWebsite;
	}

	public int getOrganizationEmployeeCount() {
		return organizationEmployeeCount;
	}

	public void setOrganizationEmployeeCount(int organizationEmployeeCount) {
		this.organizationEmployeeCount = organizationEmployeeCount;
	}

	public List<Job> getJobs() {
		return jobs;
	}

	public void setJobs(List<Job> jobs) {
		this.jobs = jobs;
	}

	
	public Recruiter(int id, String organizationName, String organizationpassword, String organizationAbout,
			String organizationWebsite, int organizationEmployeeCount, List<Job> jobs) {
		super();
		this.id = id;
		this.organizationName = organizationName;
		this.organizationpassword = organizationpassword;
		this.organizationAbout = organizationAbout;
		this.organizationWebsite = organizationWebsite;
		this.organizationEmployeeCount = organizationEmployeeCount;
		this.jobs = jobs;
	}

	public Recruiter() {
		super();
	}

	@Override
	public String toString() {
		return "recruiter [id=" + id + ", organizationName=" + organizationName + ", organizationpassword="
				+ organizationpassword + ", organizationAbout=" + organizationAbout + ", organizationWebsite="
				+ organizationWebsite + ", organizationEmployeeCount=" + organizationEmployeeCount + ", jobs=" + jobs
				+ "]";
	}

	
	


}
