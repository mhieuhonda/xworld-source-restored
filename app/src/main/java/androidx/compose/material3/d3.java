package androidx.compose.material3;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class d3 {
    public static final int $stable = 0;

    @NotNull
    public static final d3 INSTANCE = new d3();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m3.a f7402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m3.a f7403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m3.a f7404c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final m3.a f7405d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final m3.a f7406e;

    static {
        r3.y0 y0Var = r3.y0.INSTANCE;
        f7402a = y0Var.getCornerExtraSmall();
        f7403b = y0Var.getCornerSmall();
        f7404c = y0Var.getCornerMedium();
        f7405d = y0Var.getCornerLarge();
        f7406e = y0Var.getCornerExtraLarge();
    }

    @NotNull
    public final m3.a getExtraLarge() {
        return f7406e;
    }

    @NotNull
    public final m3.a getExtraSmall() {
        return f7402a;
    }

    @NotNull
    public final m3.a getLarge() {
        return f7405d;
    }

    @NotNull
    public final m3.a getMedium() {
        return f7404c;
    }

    @NotNull
    public final m3.a getSmall() {
        return f7403b;
    }
}
