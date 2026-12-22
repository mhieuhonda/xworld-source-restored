package app.cash.sqldelight.driver.android;

import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface c extends v6.e {
    @Override // v6.e
    /* synthetic */ void bindBoolean(int i10, Boolean bool);

    @Override // v6.e
    /* synthetic */ void bindBytes(int i10, byte[] bArr);

    @Override // v6.e
    /* synthetic */ void bindDouble(int i10, Double d10);

    @Override // v6.e
    /* synthetic */ void bindLong(int i10, Long l10);

    @Override // v6.e
    /* synthetic */ void bindString(int i10, String str);

    void close();

    long execute();

    <R> R executeQuery(@NotNull Function1<? super v6.c, ? extends v6.b> function1);
}
