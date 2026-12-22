package com.google.android.play.core.integrity;

/* JADX INFO: loaded from: classes4.dex */
final class h extends IntegrityTokenRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f18670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Long f18671b;

    public /* synthetic */ h(String str, Long l10, g gVar) {
        this.f18670a = str;
        this.f18671b = l10;
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenRequest
    public final Long cloudProjectNumber() {
        return this.f18671b;
    }

    public final boolean equals(Object obj) {
        Long l10;
        if (obj == this) {
            return true;
        }
        if (obj instanceof IntegrityTokenRequest) {
            IntegrityTokenRequest integrityTokenRequest = (IntegrityTokenRequest) obj;
            if (this.f18670a.equals(integrityTokenRequest.nonce()) && ((l10 = this.f18671b) != null ? l10.equals(integrityTokenRequest.cloudProjectNumber()) : integrityTokenRequest.cloudProjectNumber() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f18670a.hashCode() ^ 1000003;
        Long l10 = this.f18671b;
        return (iHashCode * 1000003) ^ (l10 == null ? 0 : l10.hashCode());
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenRequest
    public final String nonce() {
        return this.f18670a;
    }

    public final String toString() {
        return "IntegrityTokenRequest{nonce=" + this.f18670a + ", cloudProjectNumber=" + this.f18671b + "}";
    }
}
