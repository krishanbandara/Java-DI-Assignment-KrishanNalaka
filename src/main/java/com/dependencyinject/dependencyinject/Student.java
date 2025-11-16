package com.dependencyinject.dependencyinject;

public class Student {
    Course course;

    public Student(Course course) {
        this.course = course;
    }
    public void startLearning() {
        course.displayCourse();
        System.out.println("Student has started learning");
    }


}
