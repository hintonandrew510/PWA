/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.youtube.entity;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 *
 * @author andrewhinton
 */
@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
//@Data // Generates getters, setters, toString, equals, hashCode, and a required-args constructor
public class ContactForm {

    @NotBlank(message = "Name is required")
    private String name;
    @NotBlank(message = "Email is required")
    @Email(message = "Please enter a valid email address")
    private String email;
  

    @NotBlank(message = "Message is required")
    @Size(min = 10, message = "Message must be at least 10 characters")
    private String message;

    @NotBlank(message = "status is required")
    @Size(max = 200, message = "status 50 characters")

    private String status;

    @NotBlank(message = "university is required")
    @Size(max = 200, message = "university 50 characters")

    private String university;

    @NotBlank(message = "researcharea is required")
    @Size(max = 200, message = "researcharea 50 characters")

    private String researcharea;

    @NotBlank(message = "howtoparticipate is required")
    @Size(max = 200, message = "howtoparticipate 200 characters")

    private String howtoparticipate;

}
