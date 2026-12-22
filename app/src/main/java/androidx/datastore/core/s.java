package androidx.datastore.core;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class s extends w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Throwable f13206b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(@NotNull Throwable readException, int i10) {
        super(i10, null);
        Intrinsics.checkNotNullParameter(readException, "readException");
        this.f13206b = readException;
    }

    @NotNull
    public final Throwable getReadException() {
        return this.f13206b;
    }
}
