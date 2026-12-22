package com.google.android.play.core.integrity;

/* JADX INFO: loaded from: classes4.dex */
final class b extends bv {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f18605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f18606b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ag f18607c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte f18608d;

    @Override // com.google.android.play.core.integrity.bv
    public final bv a(ag agVar) {
        this.f18607c = agVar;
        return this;
    }

    @Override // com.google.android.play.core.integrity.bv
    public final bv b(long j10) {
        this.f18606b = j10;
        this.f18608d = (byte) 1;
        return this;
    }

    @Override // com.google.android.play.core.integrity.bv
    public final bv c(String str) {
        if (str == null) {
            throw new NullPointerException("Null token");
        }
        this.f18605a = str;
        return this;
    }

    @Override // com.google.android.play.core.integrity.bv
    public final bw d() {
        String str;
        ag agVar;
        if (this.f18608d == 1 && (str = this.f18605a) != null && (agVar = this.f18607c) != null) {
            return new bw(str, this.f18606b, agVar);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f18605a == null) {
            sb2.append(" token");
        }
        if (this.f18608d == 0) {
            sb2.append(" requestTokenSessionId");
        }
        if (this.f18607c == null) {
            sb2.append(" integrityDialogWrapper");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }
}
