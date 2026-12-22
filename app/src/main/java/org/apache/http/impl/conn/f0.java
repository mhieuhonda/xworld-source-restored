package org.apache.http.impl.conn;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.apache.commons.logging.a f34695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f34696b;

    public f0(org.apache.commons.logging.a aVar, String str) {
        this.f34695a = aVar;
        this.f34696b = str;
    }

    public final void a(String str, InputStream inputStream) throws IOException {
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            int i10 = inputStream.read();
            if (i10 == -1) {
                break;
            }
            if (i10 == 13) {
                sb2.append("[\\r]");
            } else if (i10 == 10) {
                sb2.append("[\\n]\"");
                sb2.insert(0, "\"");
                sb2.insert(0, str);
                this.f34695a.debug(this.f34696b + " " + sb2.toString());
                sb2.setLength(0);
            } else if (i10 < 32 || i10 > 127) {
                sb2.append("[0x");
                sb2.append(Integer.toHexString(i10));
                sb2.append("]");
            } else {
                sb2.append((char) i10);
            }
        }
        if (sb2.length() > 0) {
            sb2.append('\"');
            sb2.insert(0, '\"');
            sb2.insert(0, str);
            this.f34695a.debug(this.f34696b + " " + sb2.toString());
        }
    }

    public boolean enabled() {
        return this.f34695a.isDebugEnabled();
    }

    public void input(InputStream inputStream) throws IOException {
        jf.a.notNull(inputStream, "Input");
        a("<< ", inputStream);
    }

    public void output(InputStream inputStream) throws IOException {
        jf.a.notNull(inputStream, "Output");
        a(">> ", inputStream);
    }

    public void input(byte[] bArr, int i10, int i11) throws IOException {
        jf.a.notNull(bArr, "Input");
        a("<< ", new ByteArrayInputStream(bArr, i10, i11));
    }

    public void output(byte[] bArr, int i10, int i11) throws IOException {
        jf.a.notNull(bArr, "Output");
        a(">> ", new ByteArrayInputStream(bArr, i10, i11));
    }

    public f0(org.apache.commons.logging.a aVar) {
        this(aVar, "");
    }

    public void input(byte[] bArr) throws IOException {
        jf.a.notNull(bArr, "Input");
        a("<< ", new ByteArrayInputStream(bArr));
    }

    public void output(byte[] bArr) throws IOException {
        jf.a.notNull(bArr, "Output");
        a(">> ", new ByteArrayInputStream(bArr));
    }

    public void input(int i10) throws IOException {
        input(new byte[]{(byte) i10});
    }

    public void output(int i10) throws IOException {
        output(new byte[]{(byte) i10});
    }

    public void input(String str) throws IOException {
        jf.a.notNull(str, "Input");
        input(str.getBytes());
    }

    public void output(String str) throws IOException {
        jf.a.notNull(str, "Output");
        output(str.getBytes());
    }
}
