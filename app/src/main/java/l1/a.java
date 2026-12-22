package l1;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    @NotNull
    public final StackTraceElement coroutineBoundary() {
        return b.a(new Exception(), c.class.getSimpleName());
    }

    @NotNull
    public final StackTraceElement coroutineCreation() {
        return b.a(new Exception(), d.class.getSimpleName());
    }
}
