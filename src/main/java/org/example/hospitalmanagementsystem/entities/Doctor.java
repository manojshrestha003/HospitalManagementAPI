package org.example.hospitalmanagementsystem.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name= "doctors")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Doctor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id ;

    private String firstName;
    private String LastName;

    @Column(unique = true)
    private String Email;

    private String phone;
    private String specialization;
    private Integer yearOfExperience;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private  Department department;

}
