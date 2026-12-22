package androidx.compose.ui.text.font;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface l {

    @NotNull
    public static final a Companion = a.f10450a;
    public static final long MaximumAsyncTimeoutMillis = 15000;

    public static final class a {
        public static final long MaximumAsyncTimeoutMillis = 15000;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f10450a = new a();
    }

    public interface b {
        @NotNull
        Object load(@NotNull l lVar);
    }

    /* JADX INFO: renamed from: getLoadingStrategy-PKNRLFQ */
    int mo3392getLoadingStrategyPKNRLFQ();

    /* JADX INFO: renamed from: getStyle-_-LCdwA */
    int mo3393getStyle_LCdwA();

    @NotNull
    b0 getWeight();
}
