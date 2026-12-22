package org.web3j.abi.datatypes;

/* JADX INFO: loaded from: classes7.dex */
public interface s {
    public static final int MAX_BIT_LENGTH = 256;
    public static final int MAX_BYTE_LENGTH = 32;

    int bytes32PaddedLength();

    String getTypeAsString();

    Object getValue();
}
