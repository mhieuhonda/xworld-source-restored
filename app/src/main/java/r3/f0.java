package r3;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class f0 {
    public static final int $stable = 0;
    public static final double DurationExtraLong1 = 700.0d;
    public static final double DurationExtraLong2 = 800.0d;
    public static final double DurationExtraLong3 = 900.0d;
    public static final double DurationExtraLong4 = 1000.0d;
    public static final double DurationLong1 = 450.0d;
    public static final double DurationLong2 = 500.0d;
    public static final double DurationLong3 = 550.0d;
    public static final double DurationLong4 = 600.0d;
    public static final double DurationMedium1 = 250.0d;
    public static final double DurationMedium2 = 300.0d;
    public static final double DurationMedium3 = 350.0d;
    public static final double DurationMedium4 = 400.0d;
    public static final double DurationShort1 = 50.0d;
    public static final double DurationShort2 = 100.0d;
    public static final double DurationShort3 = 150.0d;
    public static final double DurationShort4 = 200.0d;

    @NotNull
    public static final f0 INSTANCE = new f0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.animation.core.t f43925a = new androidx.compose.animation.core.t(0.2f, 0.0f, 0.0f, 1.0f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final androidx.compose.animation.core.t f43926b = new androidx.compose.animation.core.t(0.3f, 0.0f, 0.8f, 0.15f);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final androidx.compose.animation.core.t f43927c = new androidx.compose.animation.core.t(0.05f, 0.7f, 0.1f, 1.0f);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final androidx.compose.animation.core.t f43928d = new androidx.compose.animation.core.t(0.4f, 0.0f, 0.2f, 1.0f);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final androidx.compose.animation.core.t f43929e = new androidx.compose.animation.core.t(0.4f, 0.0f, 1.0f, 1.0f);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final androidx.compose.animation.core.t f43930f = new androidx.compose.animation.core.t(0.0f, 0.0f, 0.2f, 1.0f);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final androidx.compose.animation.core.t f43931g = new androidx.compose.animation.core.t(0.0f, 0.0f, 1.0f, 1.0f);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final androidx.compose.animation.core.t f43932h = new androidx.compose.animation.core.t(0.2f, 0.0f, 0.0f, 1.0f);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final androidx.compose.animation.core.t f43933i = new androidx.compose.animation.core.t(0.3f, 0.0f, 1.0f, 1.0f);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final androidx.compose.animation.core.t f43934j = new androidx.compose.animation.core.t(0.0f, 0.0f, 0.0f, 1.0f);

    @NotNull
    public final androidx.compose.animation.core.t getEasingEmphasizedAccelerateCubicBezier() {
        return f43926b;
    }

    @NotNull
    public final androidx.compose.animation.core.t getEasingEmphasizedCubicBezier() {
        return f43925a;
    }

    @NotNull
    public final androidx.compose.animation.core.t getEasingEmphasizedDecelerateCubicBezier() {
        return f43927c;
    }

    @NotNull
    public final androidx.compose.animation.core.t getEasingLegacyAccelerateCubicBezier() {
        return f43929e;
    }

    @NotNull
    public final androidx.compose.animation.core.t getEasingLegacyCubicBezier() {
        return f43928d;
    }

    @NotNull
    public final androidx.compose.animation.core.t getEasingLegacyDecelerateCubicBezier() {
        return f43930f;
    }

    @NotNull
    public final androidx.compose.animation.core.t getEasingLinearCubicBezier() {
        return f43931g;
    }

    @NotNull
    public final androidx.compose.animation.core.t getEasingStandardAccelerateCubicBezier() {
        return f43933i;
    }

    @NotNull
    public final androidx.compose.animation.core.t getEasingStandardCubicBezier() {
        return f43932h;
    }

    @NotNull
    public final androidx.compose.animation.core.t getEasingStandardDecelerateCubicBezier() {
        return f43934j;
    }
}
