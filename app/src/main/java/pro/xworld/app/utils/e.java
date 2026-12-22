package pro.xworld.app.utils;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f41440a = "04F433D2A41D07C2AE4E306F91567AA94660E29936";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f41441b = "0C80F0C2280682BF630BFE28CB714B4A2052047452";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f41442c = "25FEAE2182E97777902007331E4E03AC6F5A51CF2A";

    @NotNull
    public static final String getS() {
        return f41440a;
    }

    @NotNull
    public static final String getS1() {
        return f41441b;
    }

    @NotNull
    public static final String getS2() {
        return f41442c;
    }

    public static final void setS(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        f41440a = str;
    }

    public static final void setS1(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        f41441b = str;
    }

    public static final void setS2(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        f41442c = str;
    }
}
