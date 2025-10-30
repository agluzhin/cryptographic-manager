package org.example.interfaces;

import java.util.HashMap;

public interface Encryptor {
    String encrypt(String itemToEncrypt);
    String decrypt(String itemToDecrypt);
}
