package org.example.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

@Entity
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    private String name;
    private String email;
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "profile_id")
    private StudentProfile profile;

    @ManyToMany
            @JoinTable(
            name = "Student_courses",
                    joinColumns = @JoinColumn(name = "Student_id"),
                    inverseJoinColumns  = @JoinColumn(name = "course_id")
    )
    private List<Course> courses = new ArrayList<>();
}

