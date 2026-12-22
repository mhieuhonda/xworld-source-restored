package pe;

import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.List;
import org.apache.http.entity.ContentType;
import org.apache.http.t;

/* JADX INFO: loaded from: classes7.dex */
public class g extends org.apache.http.entity.f {
    public g(List<? extends t> list, String str) throws UnsupportedEncodingException {
        super(te.d.format(list, str != null ? str : org.apache.http.protocol.e.DEF_CONTENT_CHARSET.name()), ContentType.create("application/x-www-form-urlencoded", str));
    }

    public g(Iterable<? extends t> iterable, Charset charset) {
        super(te.d.format(iterable, charset != null ? charset : org.apache.http.protocol.e.DEF_CONTENT_CHARSET), ContentType.create("application/x-www-form-urlencoded", charset));
    }

    public g(List<? extends t> list) throws UnsupportedEncodingException {
        this(list, (Charset) null);
    }

    public g(Iterable<? extends t> iterable) {
        this(iterable, (Charset) null);
    }
}
