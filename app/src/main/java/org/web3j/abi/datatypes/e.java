package org.web3j.abi.datatypes;

/* JADX INFO: loaded from: classes7.dex */
public class e extends f {
    public static final String TYPE_NAME = "bytes";

    public e(int i10, byte[] bArr) {
        super(bArr, "bytes" + bArr.length);
        if (!a(i10)) {
            throw new UnsupportedOperationException("Input byte array must be in range 0 < M <= 32 and length must match type");
        }
    }

    public final boolean a(int i10) {
        int length = getValue().length;
        return length > 0 && length <= 32 && length == i10;
    }
}
