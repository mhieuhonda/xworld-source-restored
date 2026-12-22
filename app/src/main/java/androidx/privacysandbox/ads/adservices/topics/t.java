package androidx.privacysandbox.ads.adservices.topics;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f14573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f14574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f14575c;

    public t(long j10, long j11, int i10) {
        this.f14573a = j10;
        this.f14574b = j11;
        this.f14575c = i10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.f14573a == tVar.f14573a && this.f14574b == tVar.f14574b && this.f14575c == tVar.f14575c;
    }

    public final long getModelVersion() {
        return this.f14574b;
    }

    public final long getTaxonomyVersion() {
        return this.f14573a;
    }

    public final int getTopicId() {
        return this.f14575c;
    }

    public int hashCode() {
        return (((a2.k.a(this.f14573a) * 31) + a2.k.a(this.f14574b)) * 31) + this.f14575c;
    }

    @NotNull
    public String toString() {
        return "Topic { " + ("TaxonomyVersion=" + this.f14573a + ", ModelVersion=" + this.f14574b + ", TopicCode=" + this.f14575c + " }");
    }
}
