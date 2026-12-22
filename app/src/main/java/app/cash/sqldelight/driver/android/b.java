package app.cash.sqldelight.driver.android;

import f6.i;
import java.io.IOException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f15992a;

    public b(@NotNull i statement) {
        Intrinsics.checkNotNullParameter(statement, "statement");
        this.f15992a = statement;
    }

    @Override // app.cash.sqldelight.driver.android.c, v6.e
    public void bindBoolean(int i10, Boolean bool) {
        if (bool == null) {
            this.f15992a.bindNull(i10 + 1);
        } else {
            this.f15992a.bindLong(i10 + 1, bool.booleanValue() ? 1L : 0L);
        }
    }

    @Override // app.cash.sqldelight.driver.android.c, v6.e
    public void bindBytes(int i10, byte[] bArr) {
        if (bArr == null) {
            this.f15992a.bindNull(i10 + 1);
        } else {
            this.f15992a.bindBlob(i10 + 1, bArr);
        }
    }

    @Override // app.cash.sqldelight.driver.android.c, v6.e
    public void bindDouble(int i10, Double d10) {
        if (d10 == null) {
            this.f15992a.bindNull(i10 + 1);
        } else {
            this.f15992a.bindDouble(i10 + 1, d10.doubleValue());
        }
    }

    @Override // app.cash.sqldelight.driver.android.c, v6.e
    public void bindLong(int i10, Long l10) {
        if (l10 == null) {
            this.f15992a.bindNull(i10 + 1);
        } else {
            this.f15992a.bindLong(i10 + 1, l10.longValue());
        }
    }

    @Override // app.cash.sqldelight.driver.android.c, v6.e
    public void bindString(int i10, String str) {
        if (str == null) {
            this.f15992a.bindNull(i10 + 1);
        } else {
            this.f15992a.bindString(i10 + 1, str);
        }
    }

    @Override // app.cash.sqldelight.driver.android.c
    public void close() throws IOException {
        this.f15992a.close();
    }

    @Override // app.cash.sqldelight.driver.android.c
    public long execute() {
        return this.f15992a.executeUpdateDelete();
    }

    @Override // app.cash.sqldelight.driver.android.c
    public <R> R executeQuery(@NotNull Function1<? super v6.c, ? extends v6.b> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        throw new UnsupportedOperationException();
    }
}
