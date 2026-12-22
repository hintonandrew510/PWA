/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.youtube.service;

import static org.youtube.helper.SpecificKeyAesHelper.decrypt;
import static org.youtube.helper.SpecificKeyAesHelper.encrypt;

/**
 *
 * @author andrewhinton
 */
public interface CryptoService {

    public String encrypt(String plainText)throws Exception;

    public String decrypt(String encryptedBase64) throws Exception;
}
