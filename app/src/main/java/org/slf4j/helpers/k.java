package org.slf4j.helpers;

/* JADX INFO: loaded from: classes7.dex */
public class k implements org.slf4j.spi.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f36572a = new j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final hk.b f36573b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final org.slf4j.spi.d f36574c = new a();

    @Override // org.slf4j.spi.f
    public hk.a getLoggerFactory() {
        return this.f36572a;
    }

    @Override // org.slf4j.spi.f
    public org.slf4j.spi.d getMDCAdapter() {
        return this.f36574c;
    }

    @Override // org.slf4j.spi.f
    public hk.b getMarkerFactory() {
        return this.f36573b;
    }

    @Override // org.slf4j.spi.f
    public String getRequestedApiVersion() {
        throw new UnsupportedOperationException();
    }

    public j getSubstituteLoggerFactory() {
        return this.f36572a;
    }

    @Override // org.slf4j.spi.f
    public void initialize() {
    }
}
