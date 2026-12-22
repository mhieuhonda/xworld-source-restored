package org.apache.http.entity;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.http.k;
import org.apache.http.message.BasicHeader;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a implements k {
    protected static final int OUTPUT_BUFFER_SIZE = 4096;
    protected boolean chunked;
    protected org.apache.http.d contentEncoding;
    protected org.apache.http.d contentType;

    @Override // org.apache.http.k
    @Deprecated
    public void consumeContent() throws IOException {
    }

    @Override // org.apache.http.k
    public abstract /* synthetic */ InputStream getContent() throws UnsupportedOperationException, IOException;

    @Override // org.apache.http.k
    public org.apache.http.d getContentEncoding() {
        return this.contentEncoding;
    }

    @Override // org.apache.http.k
    public abstract /* synthetic */ long getContentLength();

    @Override // org.apache.http.k
    public org.apache.http.d getContentType() {
        return this.contentType;
    }

    @Override // org.apache.http.k
    public boolean isChunked() {
        return this.chunked;
    }

    @Override // org.apache.http.k
    public abstract /* synthetic */ boolean isRepeatable();

    @Override // org.apache.http.k
    public abstract /* synthetic */ boolean isStreaming();

    public void setChunked(boolean z10) {
        this.chunked = z10;
    }

    public void setContentEncoding(org.apache.http.d dVar) {
        this.contentEncoding = dVar;
    }

    public void setContentType(org.apache.http.d dVar) {
        this.contentType = dVar;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(kotlinx.serialization.json.internal.b.BEGIN_LIST);
        if (this.contentType != null) {
            sb2.append("Content-Type: ");
            sb2.append(this.contentType.getValue());
            sb2.append(kotlinx.serialization.json.internal.b.COMMA);
        }
        if (this.contentEncoding != null) {
            sb2.append("Content-Encoding: ");
            sb2.append(this.contentEncoding.getValue());
            sb2.append(kotlinx.serialization.json.internal.b.COMMA);
        }
        long contentLength = getContentLength();
        if (contentLength >= 0) {
            sb2.append("Content-Length: ");
            sb2.append(contentLength);
            sb2.append(kotlinx.serialization.json.internal.b.COMMA);
        }
        sb2.append("Chunked: ");
        sb2.append(this.chunked);
        sb2.append(kotlinx.serialization.json.internal.b.END_LIST);
        return sb2.toString();
    }

    @Override // org.apache.http.k
    public abstract /* synthetic */ void writeTo(OutputStream outputStream) throws IOException;

    public void setContentEncoding(String str) {
        setContentEncoding(str != null ? new BasicHeader("Content-Encoding", str) : null);
    }

    public void setContentType(String str) {
        setContentType(str != null ? new BasicHeader("Content-Type", str) : null);
    }
}
