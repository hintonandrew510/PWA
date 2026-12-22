/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.youtube.service;

import org.springframework.stereotype.Service;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.Base64;
import static org.youtube.helper.SpecificKeyAesHelper.getKeyFromString;

/**
 *
 * @author andrewhinton
 */
@Service
public class CryptoServiceImpl implements CryptoService {

    private final String ALGORITHM = "AES/GCM/NoPadding";
    private final int GCM_IV_LENGTH = 12; // 96 bits
    private final int GCM_TAG_LENGTH = 128; // 128 bits
    private final String mySpecificKey = "12345678901234567890123456789012";

    // Create a SecretKey from a specific 16, 24, or 32-byte string
    private SecretKey getKeyFromString(String keyString) {
        byte[] keyBytes = keyString.getBytes(StandardCharsets.UTF_8);
        if (keyBytes.length != 16 && keyBytes.length != 24 && keyBytes.length != 32) {
            throw new IllegalArgumentException("Key must be 16, 24, or 32 bytes long.");
        }
        return new SecretKeySpec(keyBytes, "AES");
    }

    // Create a SecretKey from a specific Base64-encoded key
   
    @Override
    public String encrypt(String plainText) throws Exception{
        SecretKey secretKey = getKeyFromString(mySpecificKey);
        byte[] iv = new byte[GCM_IV_LENGTH];
        new SecureRandom().nextBytes(iv);

        Cipher cipher = Cipher.getInstance(ALGORITHM);
        cipher.init(Cipher.ENCRYPT_MODE, secretKey, new GCMParameterSpec(GCM_TAG_LENGTH, iv));

        byte[] cipherText = cipher.doFinal(plainText.getBytes(StandardCharsets.UTF_8));

        // Combine IV + Ciphertext so the same IV is available for decryption
        ByteBuffer byteBuffer = ByteBuffer.allocate(iv.length + cipherText.length);
        byteBuffer.put(iv);
        byteBuffer.put(cipherText);

        return Base64.getEncoder().encodeToString(byteBuffer.array());
    }
        @Override
        public String decrypt(String encryptedBase64) throws Exception {
         SecretKey secretKey = getKeyFromString(mySpecificKey);
          byte[] decoded = Base64.getDecoder().decode(encryptedBase64);

        ByteBuffer byteBuffer = ByteBuffer.wrap(decoded);
        byte[] iv = new byte[GCM_IV_LENGTH];
        byteBuffer.get(iv);
        byte[] cipherText = new byte[byteBuffer.remaining()];
        byteBuffer.get(cipherText);

        Cipher cipher = Cipher.getInstance(ALGORITHM);
        cipher.init(Cipher.DECRYPT_MODE, secretKey, new GCMParameterSpec(GCM_TAG_LENGTH, iv));

        byte[] plainText = cipher.doFinal(cipherText);
        return new String(plainText, StandardCharsets.UTF_8);
        }

    }
