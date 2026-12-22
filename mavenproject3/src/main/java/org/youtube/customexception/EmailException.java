/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.youtube.customexception;

/**
 *
 * @author andrewhinton
 */
public class EmailException extends RuntimeException {

    private static final long serialVersionUID = 1L;
    public EmailException(String message) {
        super(message);
    }
}