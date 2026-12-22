package com.alphawallet.token.entity;

import com.alphawallet.token.tools.Numeric;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes3.dex */
public class EthereumMessage implements Signable {
    public static final String MESSAGE_PREFIX = "\u0019Ethereum Signed Message:\n";
    public final String displayOrigin;
    public final long leafPosition;
    private final SignMessageType messageType;
    public final byte[] prehash;
    private final CharSequence userMessage;

    public EthereumMessage(String str, String str2, long j10, SignMessageType signMessageType) {
        this.displayOrigin = str2;
        this.leafPosition = j10;
        this.messageType = signMessageType;
        str = str == null ? "" : str;
        this.prehash = getEthereumMessage(str);
        this.userMessage = str;
    }

    private byte[] getEthereumMessage(String str) {
        byte[] bArrHexStringToByteArray = isHex(str) ? Numeric.hexStringToByteArray(str) : str.getBytes();
        SignMessageType signMessageType = this.messageType;
        if (signMessageType != SignMessageType.SIGN_PERSONAL_MESSAGE && signMessageType != SignMessageType.SIGN_MESSAGE) {
            return bArrHexStringToByteArray;
        }
        byte[] ethereumMessagePrefix = getEthereumMessagePrefix(bArrHexStringToByteArray.length);
        byte[] bArr = new byte[ethereumMessagePrefix.length + bArrHexStringToByteArray.length];
        System.arraycopy(ethereumMessagePrefix, 0, bArr, 0, ethereumMessagePrefix.length);
        System.arraycopy(bArrHexStringToByteArray, 0, bArr, ethereumMessagePrefix.length, bArrHexStringToByteArray.length);
        return bArr;
    }

    private byte[] getEthereumMessagePrefix(int i10) {
        return MESSAGE_PREFIX.concat(String.valueOf(i10)).getBytes();
    }

    private String hexToUtf8(CharSequence charSequence) {
        String strCleanHexPrefix = Numeric.cleanHexPrefix(charSequence.toString());
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i10 = 0;
        while (i10 < strCleanHexPrefix.length()) {
            int i11 = i10 + 2;
            byteArrayOutputStream.write((byte) Integer.parseInt(strCleanHexPrefix.substring(i10, i11), 16));
            i10 = i11;
        }
        return StandardCharsets.UTF_8.decode(ByteBuffer.wrap(byteArrayOutputStream.toByteArray())).toString();
    }

    private boolean isHex(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        String strCleanHexPrefix = Numeric.cleanHexPrefix(str);
        for (int i10 = 0; i10 < strCleanHexPrefix.length(); i10++) {
            if (Character.digit(strCleanHexPrefix.charAt(i10), 16) == -1) {
                return false;
            }
        }
        return true;
    }

    @Override // com.alphawallet.token.entity.Signable
    public long getCallbackId() {
        return this.leafPosition;
    }

    @Override // com.alphawallet.token.entity.Signable
    public /* synthetic */ long getChainId() {
        return a.a(this);
    }

    @Override // com.alphawallet.token.entity.Signable
    public String getMessage() {
        return this.userMessage.toString();
    }

    @Override // com.alphawallet.token.entity.Signable
    public SignMessageType getMessageType() {
        return this.messageType;
    }

    @Override // com.alphawallet.token.entity.Signable
    public String getOrigin() {
        return this.displayOrigin;
    }

    @Override // com.alphawallet.token.entity.Signable
    public byte[] getPrehash() {
        return this.prehash;
    }

    @Override // com.alphawallet.token.entity.Signable
    public CharSequence getUserMessage() {
        if (!StandardCharsets.UTF_8.newEncoder().canEncode(this.userMessage)) {
            return this.userMessage;
        }
        try {
            return hexToUtf8(this.userMessage);
        } catch (Exception unused) {
            return this.userMessage;
        }
    }
}
