package androidx.window.layout;

import androidx.window.layout.WindowMetricsCalculator;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class c0 {
    static {
        WindowMetricsCalculator.Companion companion = WindowMetricsCalculator.Companion;
    }

    public static WindowMetricsCalculator a() {
        return WindowMetricsCalculator.Companion.getOrCreate();
    }

    public static void b(g0 g0Var) {
        WindowMetricsCalculator.Companion.overrideDecorator(g0Var);
    }

    public static void c() {
        WindowMetricsCalculator.Companion.reset();
    }
}
