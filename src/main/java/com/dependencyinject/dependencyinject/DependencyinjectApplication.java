package com.dependencyinject.dependencyinject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DependencyinjectApplication {

	public static void main(String[] args) {
		SpringApplication.run(DependencyinjectApplication.class, args);

		Course course = new Course();
		Student student=new Student(course);
		student.startLearning();


		Notifier email = new EmailNotifier();
		AlertService emailAlert = new AlertService(email);
		emailAlert.alertUser("Sending Email: System update available!");

		Notifier sms = new SmsNotifier();
		AlertService smsAlert = new AlertService(sms);
		smsAlert.alertUser("Sending SMS: System update available!");


	}

}
