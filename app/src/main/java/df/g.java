package df;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.http.k;
import org.apache.http.l;
import org.apache.http.o;

/* JADX INFO: loaded from: classes7.dex */
public class g implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f24196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f24197b = false;

    public g(k kVar) {
        this.f24196a = kVar;
    }

    public static void a(l lVar) {
        k entity = lVar.getEntity();
        if (entity == null || entity.isRepeatable() || b(entity)) {
            return;
        }
        lVar.setEntity(new g(entity));
    }

    public static boolean b(k kVar) {
        return kVar instanceof g;
    }

    public static boolean c(o oVar) {
        k entity;
        if (!(oVar instanceof l) || (entity = ((l) oVar).getEntity()) == null) {
            return true;
        }
        if (!b(entity) || ((g) entity).isConsumed()) {
            return entity.isRepeatable();
        }
        return true;
    }

    @Override // org.apache.http.k
    public void consumeContent() throws IOException {
        this.f24197b = true;
        this.f24196a.consumeContent();
    }

    @Override // org.apache.http.k
    public InputStream getContent() throws IllegalStateException, IOException {
        return this.f24196a.getContent();
    }

    @Override // org.apache.http.k
    public org.apache.http.d getContentEncoding() {
        return this.f24196a.getContentEncoding();
    }

    @Override // org.apache.http.k
    public long getContentLength() {
        return this.f24196a.getContentLength();
    }

    @Override // org.apache.http.k
    public org.apache.http.d getContentType() {
        return this.f24196a.getContentType();
    }

    public k getOriginal() {
        return this.f24196a;
    }

    @Override // org.apache.http.k
    public boolean isChunked() {
        return this.f24196a.isChunked();
    }

    public boolean isConsumed() {
        return this.f24197b;
    }

    @Override // org.apache.http.k
    public boolean isRepeatable() {
        return this.f24196a.isRepeatable();
    }

    @Override // org.apache.http.k
    public boolean isStreaming() {
        return this.f24196a.isStreaming();
    }

    public String toString() {
        return "RequestEntityProxy{" + this.f24196a + kotlinx.serialization.json.internal.b.END_OBJ;
    }

    @Override // org.apache.http.k
    public void writeTo(OutputStream outputStream) throws IOException {
        this.f24197b = true;
        this.f24196a.writeTo(outputStream);
    }
}
