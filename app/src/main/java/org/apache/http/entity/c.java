package org.apache.http.entity;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.http.k;

/* JADX INFO: loaded from: classes7.dex */
public class c extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f34508a;

    public c(k kVar) throws IOException {
        super(kVar);
        if (kVar.isRepeatable() && kVar.getContentLength() >= 0) {
            this.f34508a = null;
            return;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        kVar.writeTo(byteArrayOutputStream);
        byteArrayOutputStream.flush();
        this.f34508a = byteArrayOutputStream.toByteArray();
    }

    @Override // org.apache.http.entity.e, org.apache.http.k
    public InputStream getContent() throws IOException {
        return this.f34508a != null ? new ByteArrayInputStream(this.f34508a) : super.getContent();
    }

    @Override // org.apache.http.entity.e, org.apache.http.k
    public long getContentLength() {
        return this.f34508a != null ? r0.length : super.getContentLength();
    }

    @Override // org.apache.http.entity.e, org.apache.http.k
    public boolean isChunked() {
        return this.f34508a == null && super.isChunked();
    }

    @Override // org.apache.http.entity.e, org.apache.http.k
    public boolean isRepeatable() {
        return true;
    }

    @Override // org.apache.http.entity.e, org.apache.http.k
    public boolean isStreaming() {
        return this.f34508a == null && super.isStreaming();
    }

    @Override // org.apache.http.entity.e, org.apache.http.k
    public void writeTo(OutputStream outputStream) throws IOException {
        jf.a.notNull(outputStream, "Output stream");
        byte[] bArr = this.f34508a;
        if (bArr != null) {
            outputStream.write(bArr);
        } else {
            super.writeTo(outputStream);
        }
    }
}
