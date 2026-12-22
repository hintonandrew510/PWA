/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package org.youtube.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;


/**
 *
 * @author andrewhinton
 */
@ExtendWith(MockitoExtension.class) // Enables Mockito annotations without loading Spring
public class CryptoServiceTest {
    
     @InjectMocks
    private CryptoServiceImpl cryptoService; // Injects the mock into the class under test


    /**
     * Test of encrypt method, of class CryptoService.
     */
    @Test
    public void testEncrypt() throws Exception {
        System.out.println(" test encrypt");
        String plainText = "";
        String test = cryptoService.encrypt("hintonandrew510@gmail.com");
        System.out.println(test);
    }

    /**
     * Test of decrypt method, of class CryptoService.
     */
     @Test
    public void testDecrypt() throws Exception {
        System.out.println("decrypt method");
       String test = cryptoService.decrypt("wvJVtr3YCY2+ZdiaPjMuermEAfaf4r1rkceS1hW6JIryDMdxUU6dYD+Wa4JHG5o=");
        System.out.println(test);
        
    }

   
    
}
