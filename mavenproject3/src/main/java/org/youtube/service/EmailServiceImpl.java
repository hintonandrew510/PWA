/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.youtube.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.youtube.entity.EmailEntity;

/**
 *
 * @author andrewhinton
 */
@Service
public class EmailServiceImpl implements EmailService {

    @Value("${spring.mail.host}")
    String mailHost;
    @Value("${spring.mail.port}")
    int port;
    @Value("${spring.mail.username}")
    String userName;
    @Value("${spring.mail.password}")
    String password;

    @Override
    public void sendMail(EmailEntity emailEntity) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
