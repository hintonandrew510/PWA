/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.youtube.service;

import jakarta.mail.MessagingException;
import org.youtube.customexception.EmailException;
import org.youtube.entity.ContactForm;

/**
 *
 * @author andrewhinton
 */
public interface EmailService {
    public void sendMail(ContactForm emailEntity) throws EmailException;
    
}
