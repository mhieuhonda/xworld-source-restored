package androidx.compose.foundation.layout;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class x {
    public static final int $stable = androidx.compose.runtime.collection.b.$stable;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.runtime.collection.b f5322c;

    public x(int i10, int i11, @NotNull androidx.compose.runtime.collection.b bVar) {
        this.f5320a = i10;
        this.f5321b = i11;
        this.f5322c = bVar;
    }

    public final int getCrossAxisTotalSize() {
        return this.f5321b;
    }

    @NotNull
    public final androidx.compose.runtime.collection.b getItems() {
        return this.f5322c;
    }

    public final int getMainAxisTotalSize() {
        return this.f5320a;
    }
}
