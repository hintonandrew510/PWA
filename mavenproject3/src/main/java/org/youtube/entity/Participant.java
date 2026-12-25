/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.youtube.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.CreationTimestamp;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 *
 * @author andrewhinton
 */
@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "participants")
public class Participant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Username is required")
    @Size(max = 50, message = "Username must be under 50 characters")
    @Column(nullable = false, unique = true, length = 50)
    private String username;

    @NotBlank(message = "Email is required")
    @Email(message = "Please enter a valid email")
    @Size(max = 100, message = "Email must be under 100 characters")
    @Column(nullable = false, length = 100)
    private String email;

    @Size(max = 2000, message = "note must be under 2000 characters")
    @Column(nullable = true, length = 2000)
    private String note;

    //note
    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @NotBlank(message = "status is required")
    @Size(max = 200, message = "status 50 characters")
    @Column(nullable = false, unique = true, length = 200)
    private String status;

    @NotBlank(message = "university is required")
    @Size(max = 200, message = "university 50 characters")
    @Column(nullable = false, unique = true, length = 200)
    private String university;

    @NotBlank(message = "researcharea is required")
    @Size(max = 200, message = "researcharea 50 characters")
    @Column(nullable = false, unique = true, length = 200)
    private String researcharea;

    @NotBlank(message = "howtoparticipate is required")
    @Size(max = 200, message = "howtoparticipate 200 characters")
    @Column(nullable = false, unique = true, length = 200)
    private String howtoparticipate;

    
}
