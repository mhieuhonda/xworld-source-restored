package androidx.compose.runtime;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface v {

    @NotNull
    public static final a Companion = a.f8340a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f8340a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final v f8341b = androidx.compose.runtime.internal.f.persistentCompositionLocalHashMapOf();

        @NotNull
        public final v getEmpty() {
            return f8341b;
        }
    }

    <T> T get(@NotNull s sVar);
}
