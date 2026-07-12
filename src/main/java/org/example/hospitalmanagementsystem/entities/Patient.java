package org.example.hospitalmanagementsystem.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "patients")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

   private String firstName;
   private String lastName;

   @Column(unique = true)
   private String  email;

   private String phone;

   private LocalDate dateOfBirth;

   private String gender;

   private String bloodGroup;
   private String address;

}
