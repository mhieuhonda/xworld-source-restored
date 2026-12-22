package com.google.android.play.core.integrity;

import com.google.android.play.core.integrity.StandardIntegrityManager;

/* JADX INFO: loaded from: classes4.dex */
final class i extends StandardIntegrityManager.PrepareIntegrityTokenRequest.Builder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f18672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte f18673b;

    public final StandardIntegrityManager.PrepareIntegrityTokenRequest.Builder a(int i10) {
        this.f18673b = (byte) (this.f18673b | 2);
        return this;
    }

    @Override // com.google.android.play.core.integrity.StandardIntegrityManager.PrepareIntegrityTokenRequest.Builder
    public final StandardIntegrityManager.PrepareIntegrityTokenRequest build() {
        if (this.f18673b == 3) {
            return new k(this.f18672a, 0, null, null);
        }
        StringBuilder sb2 = new StringBuilder();
        if ((this.f18673b & 1) == 0) {
            sb2.append(" cloudProjectNumber");
        }
        if ((this.f18673b & 2) == 0) {
            sb2.append(" webViewRequestMode");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }

    @Override // com.google.android.play.core.integrity.StandardIntegrityManager.PrepareIntegrityTokenRequest.Builder
    public final StandardIntegrityManager.PrepareIntegrityTokenRequest.Builder setCloudProjectNumber(long j10) {
        this.f18672a = j10;
        this.f18673b = (byte) (this.f18673b | 1);
        return this;
    }
}
