package okio.internal;

/* JADX INFO: loaded from: classes7.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f34299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f34300b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f34301c;

    public h(long j10, long j11, int i10) {
        this.f34299a = j10;
        this.f34300b = j11;
        this.f34301c = i10;
    }

    public final long getCentralDirectoryOffset() {
        return this.f34300b;
    }

    public final int getCommentByteCount() {
        return this.f34301c;
    }

    public final long getEntryCount() {
        return this.f34299a;
    }
}
