package io.adjoe.core.net;

/* JADX INFO: loaded from: classes6.dex */
public final class h0 extends i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f26153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f26154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f26155c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f26156d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h0.class != obj.getClass()) {
            return false;
        }
        h0 h0Var = (h0) obj;
        if (this.f26154b != h0Var.f26154b) {
            return false;
        }
        return this.f26153a.equals(h0Var.f26153a);
    }

    public final int hashCode() {
        int iHashCode = this.f26153a.hashCode() * 31;
        long j10 = this.f26154b;
        return iHashCode + ((int) (j10 ^ (j10 >>> 32)));
    }
}
