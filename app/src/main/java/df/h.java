package df;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.SocketException;
import org.apache.http.conn.j;
import org.apache.http.k;
import org.apache.http.q;

/* JADX INFO: loaded from: classes7.dex */
public class h extends org.apache.http.entity.e implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f24198a;

    public h(k kVar, b bVar) {
        super(kVar);
        this.f24198a = bVar;
    }

    private void abortConnection() {
        b bVar = this.f24198a;
        if (bVar != null) {
            bVar.abortConnection();
        }
    }

    public static void enchance(q qVar, b bVar) {
        k entity = qVar.getEntity();
        if (entity == null || !entity.isStreaming() || bVar == null) {
            return;
        }
        qVar.setEntity(new h(entity, bVar));
    }

    public final void a() throws IOException {
        b bVar = this.f24198a;
        if (bVar != null) {
            bVar.close();
        }
    }

    @Override // org.apache.http.entity.e, org.apache.http.k
    public void consumeContent() throws IOException {
        releaseConnection();
    }

    @Override // org.apache.http.conn.j
    public boolean eofDetected(InputStream inputStream) throws IOException {
        try {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e10) {
                    abortConnection();
                    throw e10;
                } catch (RuntimeException e11) {
                    abortConnection();
                    throw e11;
                }
            }
            releaseConnection();
            a();
            return false;
        } catch (Throwable th2) {
            a();
            throw th2;
        }
    }

    @Override // org.apache.http.entity.e, org.apache.http.k
    public InputStream getContent() throws IOException {
        return new org.apache.http.conn.i(this.wrappedEntity.getContent(), this);
    }

    @Override // org.apache.http.entity.e, org.apache.http.k
    public boolean isRepeatable() {
        return false;
    }

    public void releaseConnection() {
        b bVar = this.f24198a;
        if (bVar != null) {
            bVar.releaseConnection();
        }
    }

    @Override // org.apache.http.conn.j
    public boolean streamAbort(InputStream inputStream) throws IOException {
        a();
        return false;
    }

    @Override // org.apache.http.conn.j
    public boolean streamClosed(InputStream inputStream) throws IOException {
        try {
            try {
                b bVar = this.f24198a;
                boolean z10 = (bVar == null || bVar.isReleased()) ? false : true;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (SocketException e10) {
                        if (z10) {
                            throw e10;
                        }
                    }
                }
                releaseConnection();
                return false;
            } catch (IOException e11) {
                abortConnection();
                throw e11;
            } catch (RuntimeException e12) {
                abortConnection();
                throw e12;
            }
        } finally {
            a();
        }
    }

    public String toString() {
        return "ResponseEntityProxy{" + this.wrappedEntity + kotlinx.serialization.json.internal.b.END_OBJ;
    }

    @Override // org.apache.http.entity.e, org.apache.http.k
    public void writeTo(OutputStream outputStream) throws IOException {
        try {
            if (outputStream != null) {
                try {
                    try {
                        this.wrappedEntity.writeTo(outputStream);
                    } catch (RuntimeException e10) {
                        abortConnection();
                        throw e10;
                    }
                } catch (IOException e11) {
                    abortConnection();
                    throw e11;
                }
            }
            releaseConnection();
            a();
        } catch (Throwable th2) {
            a();
            throw th2;
        }
    }
}
