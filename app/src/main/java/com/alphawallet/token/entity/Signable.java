package com.alphawallet.token.entity;

/* JADX INFO: loaded from: classes3.dex */
public interface Signable {
    long getCallbackId();

    long getChainId();

    String getMessage();

    SignMessageType getMessageType();

    String getOrigin();

    byte[] getPrehash();

    CharSequence getUserMessage();
}
