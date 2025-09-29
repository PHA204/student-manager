package com.student.studentManager.entity;

import jakarta.persistence.*;
import java.util.Set;

@Entity
@Table(name = "class_entity")
public class ClassEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String className;

    @ManyToOne
    @JoinColumn(name = "teacher_id", nullable = false)
    private Teacher teacher;

    @Column(nullable = false)
    private String academicYear; // Ví dụ: K11, K12
   

    @ManyToMany
    @JoinTable(
        name = "class_major",
        joinColumns = @JoinColumn(name = "class_id"),
        inverseJoinColumns = @JoinColumn(name = "major_id")
    )
    private Set<Major> major;

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getClassName() { return className; }
    public void setClassName(String className) { this.className = className; }
    public Teacher getTeacher() { return teacher; }
    public void setTeacher(Teacher teacher) { this.teacher = teacher; }
    public String getAcademicYear() { return academicYear; }
    public void setAcademicYear(String academicYear) { this.academicYear = academicYear; }
	public Set<Major> getMajor() {
		return major;
	}
	public void setMajor(Set<Major> major) {
		this.major = major;
	}
	
}