package org.bouncycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes7.dex */
public class t2 implements Enumeration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public o f35073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f35074b = a();

    public t2(byte[] bArr) {
        this.f35073a = new o(bArr, true);
    }

    public final Object a() {
        try {
            return this.f35073a.readObject();
        } catch (IOException e10) {
            throw new ASN1ParsingException("malformed ASN.1: " + e10, e10);
        }
    }

    @Override // java.util.Enumeration
    public boolean hasMoreElements() {
        return this.f35074b != null;
    }

    @Override // java.util.Enumeration
    public Object nextElement() {
        Object obj = this.f35074b;
        if (obj == null) {
            throw new NoSuchElementException();
        }
        this.f35074b = a();
        return obj;
    }
}
