package net.zetetic.database.sqlcipher;

import java.io.Closeable;

/* JADX INFO: loaded from: classes7.dex */
public abstract class SQLiteClosable implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33810a = 1;

    public void acquireReference() {
        synchronized (this) {
            try {
                int i10 = this.f33810a;
                if (i10 <= 0) {
                    throw new IllegalStateException("attempt to re-open an already-closed object: " + this);
                }
                this.f33810a = i10 + 1;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        releaseReference();
    }

    public abstract void onAllReferencesReleased();

    @Deprecated
    public void onAllReferencesReleasedFromContainer() {
        onAllReferencesReleased();
    }

    public void releaseReference() {
        boolean z10;
        synchronized (this) {
            z10 = true;
            int i10 = this.f33810a - 1;
            this.f33810a = i10;
            if (i10 != 0) {
                z10 = false;
            }
        }
        if (z10) {
            onAllReferencesReleased();
        }
    }

    @Deprecated
    public void releaseReferenceFromContainer() {
        boolean z10;
        synchronized (this) {
            z10 = true;
            int i10 = this.f33810a - 1;
            this.f33810a = i10;
            if (i10 != 0) {
                z10 = false;
            }
        }
        if (z10) {
            onAllReferencesReleasedFromContainer();
        }
    }
}
