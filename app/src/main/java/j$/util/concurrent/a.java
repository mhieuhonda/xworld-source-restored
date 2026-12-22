package j$.util.concurrent;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a extends o {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ConcurrentHashMap f29079i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public k f29080j;

    public a(k[] kVarArr, int i10, int i11, ConcurrentHashMap concurrentHashMap) {
        super(kVarArr, i10, 0, i11);
        this.f29079i = concurrentHashMap;
        a();
    }

    public final boolean hasNext() {
        return this.f29100b != null;
    }

    public final boolean hasMoreElements() {
        return this.f29100b != null;
    }

    public final void remove() {
        k kVar = this.f29080j;
        if (kVar == null) {
            throw new IllegalStateException();
        }
        this.f29080j = null;
        this.f29079i.g(kVar.f29092b, null, null);
    }
}
