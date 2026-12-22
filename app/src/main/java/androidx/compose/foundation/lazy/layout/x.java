package androidx.compose.foundation.lazy.layout;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class x {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f5650a;

    public interface a {
        void cancel();
    }

    public interface b {
        @NotNull
        /* JADX INFO: renamed from: schedulePrefetch-0kLqBqw, reason: not valid java name */
        a mo745schedulePrefetch0kLqBqw(int i10, long j10);
    }

    public final b getPrefetcher$foundation_release() {
        return this.f5650a;
    }

    @NotNull
    /* JADX INFO: renamed from: schedulePrefetch-0kLqBqw, reason: not valid java name */
    public final a m744schedulePrefetch0kLqBqw(int i10, long j10) {
        a aVarMo745schedulePrefetch0kLqBqw;
        b bVar = this.f5650a;
        return (bVar == null || (aVarMo745schedulePrefetch0kLqBqw = bVar.mo745schedulePrefetch0kLqBqw(i10, j10)) == null) ? androidx.compose.foundation.lazy.layout.a.INSTANCE : aVarMo745schedulePrefetch0kLqBqw;
    }

    public final void setPrefetcher$foundation_release(b bVar) {
        this.f5650a = bVar;
    }
}
