package com.jecrc.EventManagement;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties("college")
public class College {

    private String collegeName;
    private String collegeLocation;
    private String department;
    private String academicYear;
    private String coordinator;

    public String getCollegeName() {
        return collegeName;
    }

    public void setCollegeName(String collegeName) {
        this.collegeName = collegeName;
    }

    public String getCollegeLocation() {
        return collegeLocation;
    }

    public void setCollegeLocation(String collegeLocation) {
        this.collegeLocation = collegeLocation;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getAcademicYear() {
        return academicYear;
    }

    public void setAcademicYear(String academicYear) {
        this.academicYear = academicYear;
    }

    public String getCoordinator() {
        return coordinator;
    }

    public void setCoordinator(String coordinator) {
        this.coordinator = coordinator;
    }

    public void displayCollege() {
        System.out.println("College Name     : " + collegeName);
        System.out.println("College Location : " + collegeLocation);
        System.out.println("Department       : " + department);
        System.out.println("Academic Year    : " + academicYear);
        System.out.println("Coordinator      : " + coordinator);
    }
}
