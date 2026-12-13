package com.hospital.patient;

public package com.hospital.patient;

public class Patient {

    private int patientId;
    private String name;
    private int age;
    private TreatmentType treatmentType;

    public Patient(int patientId, String name, int age,
                   TreatmentType treatmentType) {

        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.treatmentType = treatmentType;
    }

    public void displayPatient() {

        System.out.println("Patient ID: " + patientId);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Treatment: " + treatmentType);
    }
} {
    
}
