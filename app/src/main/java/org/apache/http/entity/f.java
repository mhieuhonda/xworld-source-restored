package org.apache.http.entity;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;

/* JADX INFO: loaded from: classes7.dex */
public class f extends a implements Cloneable {
    protected final byte[] content;

    public f(String str, ContentType contentType) throws UnsupportedCharsetException {
        jf.a.notNull(str, "Source string");
        Charset charset = contentType != null ? contentType.getCharset() : null;
        this.content = str.getBytes(charset == null ? org.apache.http.protocol.e.DEF_CONTENT_CHARSET : charset);
        if (contentType != null) {
            setContentType(contentType.toString());
        }
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override // org.apache.http.entity.a, org.apache.http.k
    public InputStream getContent() throws IOException {
        return new ByteArrayInputStream(this.content);
    }

    @Override // org.apache.http.entity.a, org.apache.http.k
    public long getContentLength() {
        return this.content.length;
    }

    @Override // org.apache.http.entity.a, org.apache.http.k
    public boolean isRepeatable() {
        return true;
    }

    @Override // org.apache.http.entity.a, org.apache.http.k
    public boolean isStreaming() {
        return false;
    }

    @Override // org.apache.http.entity.a, org.apache.http.k
    public void writeTo(OutputStream outputStream) throws IOException {
        jf.a.notNull(outputStream, "Output stream");
        outputStream.write(this.content);
        outputStream.flush();
    }

    @Deprecated
    public f(String str, String str2, String str3) throws UnsupportedEncodingException {
        jf.a.notNull(str, "Source string");
        str2 = str2 == null ? org.apache.http.protocol.e.PLAIN_TEXT_TYPE : str2;
        str3 = str3 == null ? "ISO-8859-1" : str3;
        this.content = str.getBytes(str3);
        setContentType(str2 + org.apache.http.protocol.e.CHARSET_PARAM + str3);
    }

    public f(String str, String str2) throws UnsupportedCharsetException {
        this(str, ContentType.create(ContentType.TEXT_PLAIN.getMimeType(), str2));
    }

    public f(String str, Charset charset) {
        this(str, ContentType.create(ContentType.TEXT_PLAIN.getMimeType(), charset));
    }

    public f(String str) throws UnsupportedEncodingException {
        this(str, ContentType.DEFAULT_TEXT);
    }
}
