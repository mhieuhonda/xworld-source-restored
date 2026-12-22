package pe;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.http.k;

/* JADX INFO: loaded from: classes7.dex */
public class a extends org.apache.http.entity.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f37524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public InputStream f37525b;

    public a(k kVar, e eVar) {
        super(kVar);
        this.f37524a = eVar;
    }

    public final InputStream a() {
        return new f(this.wrappedEntity.getContent(), this.f37524a);
    }

    @Override // org.apache.http.entity.e, org.apache.http.k
    public InputStream getContent() throws IOException {
        if (!this.wrappedEntity.isStreaming()) {
            return a();
        }
        if (this.f37525b == null) {
            this.f37525b = a();
        }
        return this.f37525b;
    }

    @Override // org.apache.http.entity.e, org.apache.http.k
    public org.apache.http.d getContentEncoding() {
        return null;
    }

    @Override // org.apache.http.entity.e, org.apache.http.k
    public long getContentLength() {
        return -1L;
    }

    @Override // org.apache.http.entity.e, org.apache.http.k
    public void writeTo(OutputStream outputStream) throws IOException {
        jf.a.notNull(outputStream, "Output stream");
        InputStream content = getContent();
        try {
            byte[] bArr = new byte[2048];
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
