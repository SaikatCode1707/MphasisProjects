package demo.spring.core.java_cfg;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JavaConfiguration {

	@Bean
	Certificate getCertificate() {
		Certificate c1 = new Certificate();
		c1.setId(111);
		c1.setTitle("AWS Master");
		c1.setFees(35000);
		return c1;
	}
	
	@Bean
	Student getStudent() {
		Student s1 = new Student();
		s1.setId(222);
		s1.setName("Saikat");
		s1.setSubjects(new String[]{"Math","Computer Application","Chemistry"});
		s1.setActivities(List.of("Carrom","Chess"));
		
		HashMap<String, Double> scores = new HashMap<String, Double>();
		scores.put("Cricket", 90.0);
		scores.put("Swimming", 80.0);
		scores.put("Badminton", 75.0);
		
		s1.setScores(scores);
		
		s1.setCertificate(getCertificate());
		return s1;
	}
		
}
