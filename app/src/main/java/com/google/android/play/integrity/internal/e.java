package com.google.android.play.integrity.internal;

/* JADX INFO: loaded from: classes4.dex */
final class e extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f18740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f18741b;

    public e(int i10, long j10) {
        this.f18740a = i10;
        this.f18741b = j10;
    }

    @Override // com.google.android.play.integrity.internal.f
    public final int a() {
        return this.f18740a;
    }

    @Override // com.google.android.play.integrity.internal.f
    public final long b() {
        return this.f18741b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f18740a == fVar.a() && this.f18741b == fVar.b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j10 = this.f18741b;
        return ((int) (j10 ^ (j10 >>> 32))) ^ ((this.f18740a ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "EventRecord{eventType=" + this.f18740a + ", eventTimestamp=" + this.f18741b + "}";
    }
}
