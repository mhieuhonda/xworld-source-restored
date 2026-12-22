package jf;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;
import org.apache.http.ParseException;
import org.apache.http.entity.ContentType;
import org.apache.http.k;
import org.apache.http.q;
import org.apache.http.t;
import org.apache.http.util.ByteArrayBuffer;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
public abstract class e {
    public static String a(k kVar, ContentType contentType) throws IOException {
        InputStream content = kVar.getContent();
        Charset charset = null;
        if (content == null) {
            return null;
        }
        try {
            a.check(kVar.getContentLength() <= 2147483647L, "HTTP entity too large to be buffered in memory");
            int contentLength = (int) kVar.getContentLength();
            if (contentLength < 0) {
                contentLength = 4096;
            }
            if (contentType != null) {
                Charset charset2 = contentType.getCharset();
                if (charset2 == null) {
                    ContentType byMimeType = ContentType.getByMimeType(contentType.getMimeType());
                    if (byMimeType != null) {
                        charset = byMimeType.getCharset();
                    }
                } else {
                    charset = charset2;
                }
            }
            if (charset == null) {
                charset = org.apache.http.protocol.e.DEF_CONTENT_CHARSET;
            }
            InputStreamReader inputStreamReader = new InputStreamReader(content, charset);
            CharArrayBuffer charArrayBuffer = new CharArrayBuffer(contentLength);
            char[] cArr = new char[1024];
            while (true) {
                int i10 = inputStreamReader.read(cArr);
                if (i10 == -1) {
                    String string = charArrayBuffer.toString();
                    content.close();
                    return string;
                }
                charArrayBuffer.append(cArr, 0, i10);
            }
        } catch (Throwable th2) {
            content.close();
            throw th2;
        }
    }

    public static void consume(k kVar) throws IOException {
        InputStream content;
        if (kVar == null || !kVar.isStreaming() || (content = kVar.getContent()) == null) {
            return;
        }
        content.close();
    }

    public static void consumeQuietly(k kVar) {
        try {
            consume(kVar);
        } catch (IOException unused) {
        }
    }

    @Deprecated
    public static String getContentCharSet(k kVar) throws ParseException {
        t parameterByName;
        a.notNull(kVar, "Entity");
        if (kVar.getContentType() == null) {
            return null;
        }
        org.apache.http.e[] elements = kVar.getContentType().getElements();
        if (elements.length <= 0 || (parameterByName = elements[0].getParameterByName("charset")) == null) {
            return null;
        }
        return parameterByName.getValue();
    }

    @Deprecated
    public static String getContentMimeType(k kVar) throws ParseException {
        a.notNull(kVar, "Entity");
        if (kVar.getContentType() == null) {
            return null;
        }
        org.apache.http.e[] elements = kVar.getContentType().getElements();
        if (elements.length > 0) {
            return elements[0].getName();
        }
        return null;
    }

    public static byte[] toByteArray(k kVar) throws IOException {
        a.notNull(kVar, "Entity");
        InputStream content = kVar.getContent();
        if (content == null) {
            return null;
        }
        try {
            a.check(kVar.getContentLength() <= 2147483647L, "HTTP entity too large to be buffered in memory");
            int contentLength = (int) kVar.getContentLength();
            if (contentLength < 0) {
                contentLength = 4096;
            }
            ByteArrayBuffer byteArrayBuffer = new ByteArrayBuffer(contentLength);
            byte[] bArr = new byte[4096];
            while (true) {
                int i10 = content.read(bArr);
                if (i10 == -1) {
                    byte[] byteArray = byteArrayBuffer.toByteArray();
                    content.close();
                    return byteArray;
                }
                byteArrayBuffer.append(bArr, 0, i10);
            }
        } catch (Throwable th2) {
            content.close();
            throw th2;
        }
    }

    public static String toString(k kVar, Charset charset) throws ParseException, IOException {
        ContentType contentTypeWithCharset;
        a.notNull(kVar, "Entity");
        try {
            contentTypeWithCharset = ContentType.get(kVar);
        } catch (UnsupportedCharsetException e10) {
            if (charset == null) {
                throw new UnsupportedEncodingException(e10.getMessage());
            }
            contentTypeWithCharset = null;
        }
        if (contentTypeWithCharset == null) {
            contentTypeWithCharset = ContentType.DEFAULT_TEXT.withCharset(charset);
        } else if (contentTypeWithCharset.getCharset() == null) {
            contentTypeWithCharset = contentTypeWithCharset.withCharset(charset);
        }
        return a(kVar, contentTypeWithCharset);
    }

    public static void updateEntity(q qVar, k kVar) throws IOException {
        a.notNull(qVar, "Response");
        consume(qVar.getEntity());
        qVar.setEntity(kVar);
    }

    public static String toString(k kVar, String str) throws ParseException, IOException {
        return toString(kVar, str != null ? Charset.forName(str) : null);
    }

    public static String toString(k kVar) throws ParseException, IOException {
        a.notNull(kVar, "Entity");
        return a(kVar, ContentType.get(kVar));
    }
}
