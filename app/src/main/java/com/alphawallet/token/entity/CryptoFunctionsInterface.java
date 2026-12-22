package com.alphawallet.token.entity;

import java.math.BigInteger;
import java.security.SignatureException;

/* JADX INFO: loaded from: classes3.dex */
public interface CryptoFunctionsInterface {
    byte[] Base64Decode(String str);

    byte[] Base64Encode(byte[] bArr);

    CharSequence formatEIP721Message(String str);

    CharSequence formatTypedMessage(ProviderTypedData[] providerTypedDataArr);

    String getAddressFromKey(BigInteger bigInteger);

    long getChainId(String str);

    byte[] getStructuredData(String str);

    byte[] keccak256(byte[] bArr);

    BigInteger signedMessageToKey(byte[] bArr, byte[] bArr2) throws SignatureException;
}
