package org.apache.http.impl.client;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.http.ProtocolException;

/* JADX INFO: loaded from: classes7.dex */
public class v extends d0 implements org.apache.http.l {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public org.apache.http.k f34600f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f34601g;

    public class a extends org.apache.http.entity.e {
        public a(org.apache.http.k kVar) {
            super(kVar);
        }

        @Override // org.apache.http.entity.e, org.apache.http.k
        public void consumeContent() throws IOException {
            v.this.f34601g = true;
            super.consumeContent();
        }

        @Override // org.apache.http.entity.e, org.apache.http.k
        public InputStream getContent() throws IOException {
            v.this.f34601g = true;
            return super.getContent();
        }

        @Override // org.apache.http.entity.e, org.apache.http.k
        public void writeTo(OutputStream outputStream) throws IOException {
            v.this.f34601g = true;
            super.writeTo(outputStream);
        }
    }

    public v(org.apache.http.l lVar) throws ProtocolException {
        super(lVar);
        setEntity(lVar.getEntity());
    }

    @Override // org.apache.http.l
    public boolean expectContinue() {
        org.apache.http.d firstHeader = getFirstHeader("Expect");
        return firstHeader != null && org.apache.http.protocol.e.EXPECT_CONTINUE.equalsIgnoreCase(firstHeader.getValue());
    }

    @Override // org.apache.http.l
    public org.apache.http.k getEntity() {
        return this.f34600f;
    }

    @Override // org.apache.http.impl.client.d0
    public boolean isRepeatable() {
        org.apache.http.k kVar = this.f34600f;
        return kVar == null || kVar.isRepeatable() || !this.f34601g;
    }

    @Override // org.apache.http.l
    public void setEntity(org.apache.http.k kVar) {
        this.f34600f = kVar != null ? new a(kVar) : null;
        this.f34601g = false;
    }
}
