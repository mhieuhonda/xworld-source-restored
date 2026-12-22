package com.google.api.client.http.apache.v2;

import com.google.api.client.util.Preconditions;
import com.google.api.client.util.StreamingContent;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.http.entity.a;

/* JADX INFO: loaded from: classes4.dex */
final class ContentEntity extends a {
    private final long contentLength;
    private final StreamingContent streamingContent;

    public ContentEntity(long j10, StreamingContent streamingContent) {
        this.contentLength = j10;
        this.streamingContent = (StreamingContent) Preconditions.checkNotNull(streamingContent);
    }

    @Override // org.apache.http.entity.a, org.apache.http.k
    public InputStream getContent() {
        throw new UnsupportedOperationException();
    }

    @Override // org.apache.http.entity.a, org.apache.http.k
    public long getContentLength() {
        return this.contentLength;
    }

    @Override // org.apache.http.entity.a, org.apache.http.k
    public boolean isRepeatable() {
        return false;
    }

    @Override // org.apache.http.entity.a, org.apache.http.k
    public boolean isStreaming() {
        return true;
    }

    @Override // org.apache.http.entity.a, org.apache.http.k
    public void writeTo(OutputStream outputStream) throws IOException {
        if (this.contentLength != 0) {
            this.streamingContent.writeTo(outputStream);
        }
    }
}
