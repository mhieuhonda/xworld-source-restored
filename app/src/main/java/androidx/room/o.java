package androidx.room;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f15084a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RoomDatabase f15085b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile f6.i f15086c;

    public o(RoomDatabase roomDatabase) {
        this.f15085b = roomDatabase;
    }

    public final f6.i a() {
        return this.f15085b.compileStatement(createQuery());
    }

    public f6.i acquire() {
        assertNotMainThread();
        return b(this.f15084a.compareAndSet(false, true));
    }

    public void assertNotMainThread() {
        this.f15085b.assertNotMainThread();
    }

    public final f6.i b(boolean z10) {
        if (!z10) {
            return a();
        }
        if (this.f15086c == null) {
            this.f15086c = a();
        }
        return this.f15086c;
    }

    public abstract String createQuery();

    public void release(f6.i iVar) {
        if (iVar == this.f15086c) {
            this.f15084a.set(false);
        }
    }
}
