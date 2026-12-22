package com.google.android.play.core.integrity;

/* JADX INFO: loaded from: classes4.dex */
final class a extends au {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f18545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f18546b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ag f18547c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte f18548d;

    @Override // com.google.android.play.core.integrity.au
    public final au a(ag agVar) {
        this.f18547c = agVar;
        return this;
    }

    @Override // com.google.android.play.core.integrity.au
    public final au b(long j10) {
        this.f18546b = j10;
        this.f18548d = (byte) 1;
        return this;
    }

    @Override // com.google.android.play.core.integrity.au
    public final au c(String str) {
        this.f18545a = str;
        return this;
    }

    @Override // com.google.android.play.core.integrity.au
    public final av d() {
        String str;
        ag agVar;
        if (this.f18548d == 1 && (str = this.f18545a) != null && (agVar = this.f18547c) != null) {
            return new av(str, this.f18546b, agVar);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f18545a == null) {
            sb2.append(" token");
        }
        if (this.f18548d == 0) {
            sb2.append(" requestTokenSessionId");
        }
        if (this.f18547c == null) {
            sb2.append(" integrityDialogWrapper");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }
}
