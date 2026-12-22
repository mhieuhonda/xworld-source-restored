package androidx.compose.ui.graphics;

import android.graphics.Shader;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class w5 {
    @NotNull
    /* JADX INFO: renamed from: ImageShader-F49vj9s, reason: not valid java name */
    public static final Shader m2796ImageShaderF49vj9s(@NotNull p4 p4Var, int i10, int i11) {
        return b1.m2299ActualImageShaderF49vj9s(p4Var, i10, i11);
    }

    /* JADX INFO: renamed from: ImageShader-F49vj9s$default, reason: not valid java name */
    public static /* synthetic */ Shader m2797ImageShaderF49vj9s$default(p4 p4Var, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = f6.Companion.m2480getClamp3opZhB0();
        }
        if ((i12 & 4) != 0) {
            i11 = f6.Companion.m2480getClamp3opZhB0();
        }
        return m2796ImageShaderF49vj9s(p4Var, i10, i11);
    }

    @NotNull
    /* JADX INFO: renamed from: LinearGradientShader-VjE6UOU, reason: not valid java name */
    public static final Shader m2798LinearGradientShaderVjE6UOU(long j10, long j11, @NotNull List<b2> list, List<Float> list2, int i10) {
        return b1.m2300ActualLinearGradientShaderVjE6UOU(j10, j11, list, list2, i10);
    }

    /* JADX INFO: renamed from: LinearGradientShader-VjE6UOU$default, reason: not valid java name */
    public static /* synthetic */ Shader m2799LinearGradientShaderVjE6UOU$default(long j10, long j11, List list, List list2, int i10, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            list2 = null;
        }
        List list3 = list2;
        if ((i11 & 16) != 0) {
            i10 = f6.Companion.m2480getClamp3opZhB0();
        }
        return m2798LinearGradientShaderVjE6UOU(j10, j11, list, list3, i10);
    }

    @NotNull
    /* JADX INFO: renamed from: RadialGradientShader-8uybcMk, reason: not valid java name */
    public static final Shader m2800RadialGradientShader8uybcMk(long j10, float f10, @NotNull List<b2> list, List<Float> list2, int i10) {
        return b1.m2301ActualRadialGradientShader8uybcMk(j10, f10, list, list2, i10);
    }

    /* JADX INFO: renamed from: RadialGradientShader-8uybcMk$default, reason: not valid java name */
    public static /* synthetic */ Shader m2801RadialGradientShader8uybcMk$default(long j10, float f10, List list, List list2, int i10, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            list2 = null;
        }
        List list3 = list2;
        if ((i11 & 16) != 0) {
            i10 = f6.Companion.m2480getClamp3opZhB0();
        }
        return m2800RadialGradientShader8uybcMk(j10, f10, list, list3, i10);
    }

    @NotNull
    /* JADX INFO: renamed from: SweepGradientShader-9KIMszo, reason: not valid java name */
    public static final Shader m2802SweepGradientShader9KIMszo(long j10, @NotNull List<b2> list, List<Float> list2) {
        return b1.m2302ActualSweepGradientShader9KIMszo(j10, list, list2);
    }

    /* JADX INFO: renamed from: SweepGradientShader-9KIMszo$default, reason: not valid java name */
    public static /* synthetic */ Shader m2803SweepGradientShader9KIMszo$default(long j10, List list, List list2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            list2 = null;
        }
        return m2802SweepGradientShader9KIMszo(j10, list, list2);
    }
}
