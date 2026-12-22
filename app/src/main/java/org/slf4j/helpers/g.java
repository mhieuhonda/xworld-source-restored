package org.slf4j.helpers;

/* JADX INFO: loaded from: classes7.dex */
public class g implements org.slf4j.spi.f {
    public static String REQUESTED_API_VERSION = "2.0.99";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final hk.a f36557a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final hk.b f36558b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final org.slf4j.spi.d f36559c = new f();

    @Override // org.slf4j.spi.f
    public hk.a getLoggerFactory() {
        return this.f36557a;
    }

    @Override // org.slf4j.spi.f
    public org.slf4j.spi.d getMDCAdapter() {
        return this.f36559c;
    }

    @Override // org.slf4j.spi.f
    public hk.b getMarkerFactory() {
        return this.f36558b;
    }

    @Override // org.slf4j.spi.f
    public String getRequestedApiVersion() {
        return REQUESTED_API_VERSION;
    }

    @Override // org.slf4j.spi.f
    public void initialize() {
    }
}
