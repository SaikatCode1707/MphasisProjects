package demo.spring.core.auto_java_cfg;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;

public class Student {
	private int id;
	private String name;
	private String[] subjects;
	private List<String> activities;
	private Map<String, Double> scores;
	
	@Autowired
	private Certificate certificate;
	public Student() {
		super();
	}
	public Student(int id, String name, String[] subjects, List<String> activities, Map<String, Double> scores,
			Certificate certificate) {
		super();
		this.id = id;
		this.name = name;
		this.subjects = subjects;
		this.activities = activities;
		this.scores = scores;
		this.certificate = certificate;
	}
	public int getId() {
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
	public String[] getSubjects() {
		return subjects;
	}
	public void setSubjects(String[] subjects) {
		this.subjects = subjects;
	}
	public List<String> getActivities() {
		return activities;
	}
	public void setActivities(List<String> activities) {
		this.activities = activities;
	}
	public Map<String, Double> getScores() {
		return scores;
	}
	public void setScores(Map<String, Double> scores) {
		this.scores = scores;
	}
	public Certificate getCertificate() {
		return certificate;
	}
	public void setCertificate(Certificate certificate) {
		this.certificate = certificate;
	}
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", subjects=" + Arrays.toString(subjects) + ", activities="
				+ activities + ", scores=" + scores + ", certificate=" + certificate + "]";
	}
	
	
	
}
