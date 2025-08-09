package Dao;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import jobportal.Applicant;
import jobportal.Application;
import jobportal.Job;
import jobportal.Recruiter;

public class MyDao {
	
	static EntityManagerFactory emf=Persistence.createEntityManagerFactory("szami");
	static EntityManager em=emf.createEntityManager();
	static EntityTransaction et=em.getTransaction();
	
	public static void recruiterSignup(Recruiter recruiter) {
		
		et.begin();
		em.persist(recruiter);
		et.commit();
	}
	
	public static Recruiter recruiterLogin(String organizationName,String organizationPassword) {
		Query query=em.createQuery("select re from Recruiter re where re.organizationName=?");
		query.setParameter(1,organizationName);
		Recruiter dbRecruiter=(Recruiter) query.getSingleResult();
		if(dbRecruiter==null && dbRecruiter.getOrganizationpassword().equals(organizationPassword)) {
			return dbRecruiter;
		}
		return null;	
	}
	
	public static void createJob(int recruiterId,Job job) {
		Recruiter recruiter=em.find(Recruiter.class,recruiterId);
		if(recruiter.getJobs()==null) {
			List<Job>jobs=new ArrayList<Job>();
			jobs.add(job);
			
		}else {
			recruiter.getJobs().add(job);
		}
		et.begin();
		em.merge(recruiter);
		et.commit();
	}
	
	public List<Job>findJobsByRecruiterId(int recruiterId){
		List<Job>jobs=em.find(Recruiter.class, recruiterId).getJobs();
		return jobs;
	}
	
	public Job findJobByJobId(int jobid) {
		return em.find(Job.class,jobid );
	}
	
	public void updateJob(Job job)
	{
		et.begin();
		em.merge(job);
		et.commit();
	}
	
	public static void Applicantsignup(Applicant applicant) {
		et.begin();
		em.persist(applicant);
		et.commit();
	}
	
	public static Applicant applicantLogin(String email,String password) {
		Query query=em.createQuery("select ap from Applicant ap.email=?");
		query.setParameter(1,email);
		Applicant applicant=(Applicant)query.getSingleResult();
		if(applicant!=null && applicant.getPassword().equals(password)) {
			return applicant;
		}return null;
	}
	
	public static void applicantJobApply(int applicantid,int jobid) {
		Applicant ap=em.find(Applicant.class,applicantid);
		Job job=em.find(Job.class, jobid);
		LocalDate date=LocalDate.now();
		String stringdate=String.valueOf(date);
		Application application=new Application(applicantid, applicantid, "pending",stringdate,job.getDesignation(),job.getSalary(),job.getExperience(),job.getLocation(),job.getSkill());
		ap.getApplication().add(application);
		job.getApplication().add(application);
		
		et.begin();
		em.merge(ap);
		em.merge(job);
		et.commit();	
	}
	
	public static List<Application> viewapplicationByApplicantId(int applicantid){
		return em.find(Applicant.class, applicantid).getApplication();
		
	}
	
	public static List<Application> viewapplicationByJobId(int jobId){
		return em.find(Job.class,jobId).getApplication();
	}

}
