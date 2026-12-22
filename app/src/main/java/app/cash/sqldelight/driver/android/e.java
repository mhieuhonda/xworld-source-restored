package app.cash.sqldelight.driver.android;

import android.database.AbstractWindowedCursor;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    @NotNull
    public static final e INSTANCE = new e();

    public static final void setWindowSize(@NotNull AbstractWindowedCursor abstractWindowedCursor, long j10) {
        Intrinsics.checkNotNullParameter(abstractWindowedCursor, "<this>");
        abstractWindowedCursor.setWindow(d.a(null, j10));
    }
}
