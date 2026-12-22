package androidx.datastore.core;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f13180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f13181c;

    public f(Object obj, int i10, int i11) {
        super(i11, null);
        this.f13180b = obj;
        this.f13181c = i10;
    }

    public final void checkHashCode() {
        Object obj = this.f13180b;
        if ((obj != null ? obj.hashCode() : 0) != this.f13181c) {
            throw new IllegalStateException("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
        }
    }

    public final int getHashCode() {
        return this.f13181c;
    }

    public final Object getValue() {
        return this.f13180b;
    }
}
