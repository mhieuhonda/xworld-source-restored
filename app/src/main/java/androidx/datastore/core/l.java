package androidx.datastore.core;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class l extends w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Throwable f13183b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(@NotNull Throwable finalException) {
        super(Integer.MAX_VALUE, null);
        Intrinsics.checkNotNullParameter(finalException, "finalException");
        this.f13183b = finalException;
    }

    @NotNull
    public final Throwable getFinalException() {
        return this.f13183b;
    }
}
