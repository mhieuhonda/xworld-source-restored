package androidx.compose.ui.text.android;

import android.os.Build;
import android.text.StaticLayout;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class s implements f0 {
    @Override // androidx.compose.ui.text.android.f0
    @NotNull
    public StaticLayout create(@NotNull g0 g0Var) {
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(g0Var.getText(), g0Var.getStart(), g0Var.getEnd(), g0Var.getPaint(), g0Var.getWidth());
        builderObtain.setTextDirection(g0Var.getTextDir());
        builderObtain.setAlignment(g0Var.getAlignment());
        builderObtain.setMaxLines(g0Var.getMaxLines());
        builderObtain.setEllipsize(g0Var.getEllipsize());
        builderObtain.setEllipsizedWidth(g0Var.getEllipsizedWidth());
        builderObtain.setLineSpacing(g0Var.getLineSpacingExtra(), g0Var.getLineSpacingMultiplier());
        builderObtain.setIncludePad(g0Var.getIncludePadding());
        builderObtain.setBreakStrategy(g0Var.getBreakStrategy());
        builderObtain.setHyphenationFrequency(g0Var.getHyphenationFrequency());
        builderObtain.setIndents(g0Var.getLeftIndents(), g0Var.getRightIndents());
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 26) {
            u.setJustificationMode(builderObtain, g0Var.getJustificationMode());
        }
        if (i10 >= 28) {
            w.setUseLineSpacingFromFallbacks(builderObtain, g0Var.getUseFallbackLineSpacing());
        }
        if (i10 >= 33) {
            d0.setLineBreakConfig(builderObtain, g0Var.getLineBreakStyle(), g0Var.getLineBreakWordStyle());
        }
        return builderObtain.build();
    }

    @Override // androidx.compose.ui.text.android.f0
    public boolean isFallbackLineSpacingEnabled(@NotNull StaticLayout staticLayout, boolean z10) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            return d0.isFallbackLineSpacingEnabled(staticLayout);
        }
        if (i10 >= 28) {
            return z10;
        }
        return false;
    }
}
