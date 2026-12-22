package app.cash.sqldelight.driver.android;

import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.os.Build;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import v6.b;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements v6.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Cursor f15991a;

    public a(@NotNull Cursor cursor, Long l10) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        this.f15991a = cursor;
        if (Build.VERSION.SDK_INT < 28 || l10 == null || !(cursor instanceof AbstractWindowedCursor)) {
            return;
        }
        e.setWindowSize((AbstractWindowedCursor) cursor, l10.longValue());
    }

    @Override // v6.c
    public Boolean getBoolean(int i10) {
        if (this.f15991a.isNull(i10)) {
            return null;
        }
        return Boolean.valueOf(this.f15991a.getLong(i10) == 1);
    }

    @Override // v6.c
    public byte[] getBytes(int i10) {
        if (this.f15991a.isNull(i10)) {
            return null;
        }
        return this.f15991a.getBlob(i10);
    }

    @Override // v6.c
    public Double getDouble(int i10) {
        if (this.f15991a.isNull(i10)) {
            return null;
        }
        return Double.valueOf(this.f15991a.getDouble(i10));
    }

    @Override // v6.c
    public Long getLong(int i10) {
        if (this.f15991a.isNull(i10)) {
            return null;
        }
        return Long.valueOf(this.f15991a.getLong(i10));
    }

    @Override // v6.c
    public String getString(int i10) {
        if (this.f15991a.isNull(i10)) {
            return null;
        }
        return this.f15991a.getString(i10);
    }

    @Override // v6.c
    public /* bridge */ /* synthetic */ v6.b next() {
        return b.d.m6796boximpl(m3815nextmlRZEE());
    }

    @NotNull
    /* JADX INFO: renamed from: next-mlR-ZEE, reason: not valid java name */
    public Object m3815nextmlRZEE() {
        return b.d.m6797constructorimpl(Boolean.valueOf(this.f15991a.moveToNext()));
    }
}
