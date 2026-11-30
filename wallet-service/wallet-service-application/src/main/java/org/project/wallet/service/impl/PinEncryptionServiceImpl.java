package org.project.wallet.service.impl;

import lombok.RequiredArgsConstructor;
import org.project.wallet.service.PinEncryptionService;

import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.util.Arrays;
import java.util.Base64;

@RequiredArgsConstructor
public class PinEncryptionServiceImpl implements PinEncryptionService {

    private static final int IV_LENGTH = 12;
    private static final int TAG_SIZE = 128;
    private final SecretKeySpec secretKey;

    public PinEncryptionServiceImpl(byte[] aesKey) {
        this.secretKey = new SecretKeySpec(aesKey, "AES");
    }

    @Override
    public String encryptPin(String pin) {
        try {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(Cipher.ENCRYPT_MODE, secretKey);

            byte[] cipherText = cipher.doFinal(pin.getBytes());

            GCMParameterSpec gcmParams = cipher.getParameters().getParameterSpec(GCMParameterSpec.class);

            byte[] iv = gcmParams.getIV();

            byte[] result = new byte[iv.length + cipherText.length];

            System.arraycopy(iv, 0, result, 0, iv.length);
            System.arraycopy(cipherText, 0, result, iv.length, cipherText.length);

            return Base64.getEncoder().encodeToString(result);
        } catch (Exception e) {
            throw new RuntimeException("Failed to encrypt PIN", e);
        }
    }

    @Override
    public String decryptPin(String encryptedPinBase64) {
        try {
            byte[] data = Base64.getDecoder().decode(encryptedPinBase64);
            byte[] iv = Arrays.copyOfRange(data, 0, IV_LENGTH);
            byte[] cipherText = Arrays.copyOfRange(data, IV_LENGTH, data.length);

            GCMParameterSpec gcmParams = new GCMParameterSpec(TAG_SIZE, iv);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(Cipher.DECRYPT_MODE, secretKey, gcmParams);

            byte[] openText = cipher.doFinal(cipherText);
            return new String(openText);
        } catch (Exception e) {
            throw new RuntimeException("Failed to decrypt PIN", e);
        }
    }
}