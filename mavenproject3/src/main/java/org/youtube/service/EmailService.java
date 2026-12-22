/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.youtube.service;

import org.youtube.entity.EmailEntity;

/**
 *
 * @author andrewhinton
 */
public interface EmailService {
    public void sendMail(EmailEntity emailEntity);
    
}
