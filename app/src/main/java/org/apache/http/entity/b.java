package org.apache.http.entity;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.http.impl.io.m;

/* JADX INFO: loaded from: classes7.dex */
public class b extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InputStream f34506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f34507b = -1;

    @Override // org.apache.http.entity.a, org.apache.http.k
    public InputStream getContent() throws IllegalStateException {
        jf.b.check(this.f34506a != null, "Content has not been provided");
        return this.f34506a;
    }

    @Override // org.apache.http.entity.a, org.apache.http.k
    public long getContentLength() {
        return this.f34507b;
    }

    @Override // org.apache.http.entity.a, org.apache.http.k
    public boolean isRepeatable() {
        return false;
    }

    @Override // org.apache.http.entity.a, org.apache.http.k
    public boolean isStreaming() {
        InputStream inputStream = this.f34506a;
        return (inputStream == null || inputStream == m.INSTANCE) ? false : true;
    }

    public void setContent(InputStream inputStream) {
        this.f34506a = inputStream;
    }

    public void setContentLength(long j10) {
        this.f34507b = j10;
    }

    @Override // org.apache.http.entity.a, org.apache.http.k
    public void writeTo(OutputStream outputStream) throws IOException {
        jf.a.notNull(outputStream, "Output stream");
        InputStream content = getContent();
        try {
            byte[] bArr = new byte[4096];
            while (true) {
                int i10 = content.read(bArr);
                if (i10 == -1) {
                    return;
                } else {
                    outputStream.write(bArr, 0, i10);
                }
            }
        } finally {
            content.close();
        }
    }
}
