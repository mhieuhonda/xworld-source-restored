package androidx.sqlite.db.framework;

import android.database.sqlite.SQLiteProgram;
import f6.g;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public class e implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SQLiteProgram f15176a;

    public e(@NotNull SQLiteProgram delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f15176a = delegate;
    }

    @Override // f6.g
    public void bindBlob(int i10, @NotNull byte[] value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f15176a.bindBlob(i10, value);
    }

    @Override // f6.g
    public void bindDouble(int i10, double d10) {
        this.f15176a.bindDouble(i10, d10);
    }

    @Override // f6.g
    public void bindLong(int i10, long j10) {
        this.f15176a.bindLong(i10, j10);
    }

    @Override // f6.g
    public void bindNull(int i10) {
        this.f15176a.bindNull(i10);
    }

    @Override // f6.g
    public void bindString(int i10, @NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f15176a.bindString(i10, value);
    }

    @Override // f6.g
    public void clearBindings() {
        this.f15176a.clearBindings();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f15176a.close();
    }
}
