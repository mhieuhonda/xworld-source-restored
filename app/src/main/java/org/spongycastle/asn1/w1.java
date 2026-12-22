package org.spongycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes7.dex */
public class w1 implements Enumeration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j f36668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f36669b = a();

    public w1(byte[] bArr) {
        this.f36668a = new j(bArr, true);
    }

    public final Object a() {
        try {
            return this.f36668a.readObject();
        } catch (IOException e10) {
            throw new ASN1ParsingException("malformed DER construction: " + e10, e10);
        }
    }

    @Override // java.util.Enumeration
    public boolean hasMoreElements() {
        return this.f36669b != null;
    }

    @Override // java.util.Enumeration
    public Object nextElement() {
        Object obj = this.f36669b;
        this.f36669b = a();
        return obj;
    }
}
