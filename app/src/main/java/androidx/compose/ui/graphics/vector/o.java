package androidx.compose.ui.graphics.vector;

import androidx.compose.ui.graphics.b2;
import androidx.compose.ui.graphics.c2;
import androidx.compose.ui.graphics.c6;
import androidx.compose.ui.graphics.d6;
import androidx.compose.ui.graphics.e5;
import androidx.compose.ui.graphics.i1;
import androidx.compose.ui.graphics.j1;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.f0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class o {

    @NotNull
    public static final String DefaultGroupName = "";

    @NotNull
    public static final String DefaultPathName = "";
    public static final float DefaultPivotX = 0.0f;
    public static final float DefaultPivotY = 0.0f;
    public static final float DefaultRotation = 0.0f;
    public static final float DefaultScaleX = 1.0f;
    public static final float DefaultScaleY = 1.0f;
    public static final float DefaultStrokeLineMiter = 4.0f;
    public static final float DefaultStrokeLineWidth = 0.0f;
    public static final float DefaultTranslationX = 0.0f;
    public static final float DefaultTranslationY = 0.0f;
    public static final float DefaultTrimPathEnd = 1.0f;
    public static final float DefaultTrimPathOffset = 0.0f;
    public static final float DefaultTrimPathStart = 0.0f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f9068a = f0.emptyList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f9069b = c6.Companion.m2382getButtKaPHkGw();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f9070c = d6.Companion.m2435getMiterLxFBmk8();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f9071d = i1.Companion.m2558getSrcIn0nO6VwU();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f9072e = b2.Companion.m2348getTransparent0d7_KjU();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f9073f = e5.Companion.m2466getNonZeroRgk1Os();

    @NotNull
    public static final List<f> PathData(@NotNull Function1<? super e, Unit> function1) {
        e eVar = new e();
        function1.invoke(eVar);
        return eVar.getNodes();
    }

    @NotNull
    public static final List<f> addPathNodes(String str) {
        return str == null ? f9068a : new h().parsePathString(str).toNodes();
    }

    public static final int getDefaultFillType() {
        return f9073f;
    }

    public static final int getDefaultStrokeLineCap() {
        return f9069b;
    }

    public static final int getDefaultStrokeLineJoin() {
        return f9070c;
    }

    public static final int getDefaultTintBlendMode() {
        return f9071d;
    }

    public static final long getDefaultTintColor() {
        return f9072e;
    }

    @NotNull
    public static final List<f> getEmptyPath() {
        return f9068a;
    }

    /* JADX INFO: renamed from: rgbEqual--OWjLjI, reason: not valid java name */
    public static final boolean m2792rgbEqualOWjLjI(long j10, long j11) {
        return b2.m2319getRedimpl(j10) == b2.m2319getRedimpl(j11) && b2.m2318getGreenimpl(j10) == b2.m2318getGreenimpl(j11) && b2.m2316getBlueimpl(j10) == b2.m2316getBlueimpl(j11);
    }

    public static final boolean tintableWithAlphaMask(c2 c2Var) {
        if (!(c2Var instanceof j1)) {
            return c2Var == null;
        }
        j1 j1Var = (j1) c2Var;
        int iM2574getBlendMode0nO6VwU = j1Var.m2574getBlendMode0nO6VwU();
        i1.a aVar = i1.Companion;
        return i1.m2529equalsimpl0(iM2574getBlendMode0nO6VwU, aVar.m2558getSrcIn0nO6VwU()) || i1.m2529equalsimpl0(j1Var.m2574getBlendMode0nO6VwU(), aVar.m2560getSrcOver0nO6VwU());
    }
}
