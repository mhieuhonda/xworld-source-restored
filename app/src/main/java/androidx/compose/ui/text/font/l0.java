package androidx.compose.ui.text.font;

import android.content.Context;
import android.graphics.Typeface;
import androidx.compose.ui.text.font.a0;
import androidx.compose.ui.text.font.m;
import androidx.compose.ui.text.font.x;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class l0 implements j0 {
    public final Typeface a(String str, b0 b0Var, int i10) {
        x.a aVar = x.Companion;
        if (x.m3437equalsimpl0(i10, aVar.m3444getNormal_LCdwA()) && Intrinsics.areEqual(b0Var, b0.Companion.getNormal()) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        return Typeface.create(str == null ? Typeface.DEFAULT : Typeface.create(str, 0), b0Var.getWeight(), x.m3437equalsimpl0(i10, aVar.m3443getItalic_LCdwA()));
    }

    public final Typeface b(String str, b0 b0Var, int i10) {
        if (str.length() == 0) {
            return null;
        }
        Typeface typefaceA = a(str, b0Var, i10);
        if (Intrinsics.areEqual(typefaceA, s0.INSTANCE.create(Typeface.DEFAULT, b0Var.getWeight(), x.m3437equalsimpl0(i10, x.Companion.m3443getItalic_LCdwA()))) || Intrinsics.areEqual(typefaceA, a(null, b0Var, i10))) {
            return null;
        }
        return typefaceA;
    }

    @Override // androidx.compose.ui.text.font.j0
    @NotNull
    /* JADX INFO: renamed from: createDefault-FO1MlWM */
    public Typeface mo3400createDefaultFO1MlWM(@NotNull b0 b0Var, int i10) {
        return a(null, b0Var, i10);
    }

    @Override // androidx.compose.ui.text.font.j0
    @NotNull
    /* JADX INFO: renamed from: createNamed-RetOiIg */
    public Typeface mo3401createNamedRetOiIg(@NotNull d0 d0Var, @NotNull b0 b0Var, int i10) {
        return a(d0Var.getName(), b0Var, i10);
    }

    @Override // androidx.compose.ui.text.font.j0
    /* JADX INFO: renamed from: optionalOnDeviceFontFamilyByName-78DK7lM */
    public Typeface mo3402optionalOnDeviceFontFamilyByName78DK7lM(@NotNull String str, @NotNull b0 b0Var, int i10, @NotNull a0.e eVar, @NotNull Context context) {
        m.a aVar = m.Companion;
        return n0.setFontVariationSettings(Intrinsics.areEqual(str, aVar.getSansSerif().getName()) ? mo3401createNamedRetOiIg(aVar.getSansSerif(), b0Var, i10) : Intrinsics.areEqual(str, aVar.getSerif().getName()) ? mo3401createNamedRetOiIg(aVar.getSerif(), b0Var, i10) : Intrinsics.areEqual(str, aVar.getMonospace().getName()) ? mo3401createNamedRetOiIg(aVar.getMonospace(), b0Var, i10) : Intrinsics.areEqual(str, aVar.getCursive().getName()) ? mo3401createNamedRetOiIg(aVar.getCursive(), b0Var, i10) : b(str, b0Var, i10), eVar, context);
    }
}
