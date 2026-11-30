package org.project.wallet.service;

public interface PinEncryptionService {

    String encryptPin(String pin);

    String decryptPin(String encryptedPinBase64);
}
