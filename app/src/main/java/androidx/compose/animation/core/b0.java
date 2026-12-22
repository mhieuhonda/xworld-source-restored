package androidx.compose.animation.core;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f4391a = new t(0.4f, 0.0f, 0.2f, 1.0f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final z f4392b = new t(0.0f, 0.0f, 0.2f, 1.0f);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final z f4393c = new t(0.4f, 0.0f, 1.0f, 1.0f);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final z f4394d = new z() { // from class: androidx.compose.animation.core.a0
        @Override // androidx.compose.animation.core.z
        public final float transform(float f10) {
            return b0.b(f10);
        }
    };

    public static final float b(float f10) {
        return f10;
    }

    @NotNull
    public static final z getFastOutLinearInEasing() {
        return f4393c;
    }

    @NotNull
    public static final z getFastOutSlowInEasing() {
        return f4391a;
    }

    @NotNull
    public static final z getLinearEasing() {
        return f4394d;
    }

    @NotNull
    public static final z getLinearOutSlowInEasing() {
        return f4392b;
    }
}
