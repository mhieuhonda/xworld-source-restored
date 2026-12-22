package androidx.compose.material.ripple;

import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.e2;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class RippleThemeKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e2 f6709a = CompositionLocalKt.staticCompositionLocalOf(new Function0<i>() { // from class: androidx.compose.material.ripple.RippleThemeKt$LocalRippleTheme$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final i invoke() {
            return a.INSTANCE;
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f6710b = new c(0.16f, 0.24f, 0.08f, 0.24f);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f6711c = new c(0.08f, 0.12f, 0.04f, 0.12f);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f6712d = new c(0.08f, 0.12f, 0.04f, 0.1f);

    @NotNull
    public static final e2 getLocalRippleTheme() {
        return f6709a;
    }
}
