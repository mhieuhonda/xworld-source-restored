package com.sensorsdata.analytics.android.sdk.encrypt.encryptor;

import com.reown.android.internal.common.crypto.kmr.BouncyCastleKeyManagementRepository;

/* JADX INFO: loaded from: classes3.dex */
public enum SymmetricEncryptMode {
    AES(BouncyCastleKeyManagementRepository.AES, "AES/CBC/PKCS5Padding"),
    SM4("SM4", "SM4/CBC/PKCS5Padding");

    public String algorithm;
    public String transformation;

    SymmetricEncryptMode(String str, String str2) {
        this.algorithm = str;
        this.transformation = str2;
    }
}
