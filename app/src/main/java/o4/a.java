package o4;

import android.content.Context;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    @NotNull
    public static final e Density(@NotNull Context context) {
        p4.a aVarForScale;
        float f10 = context.getResources().getConfiguration().fontScale;
        if (p.getDisableNonLinearFontScalingInCompose() || (aVarForScale = p4.b.INSTANCE.forScale(f10)) == null) {
            aVarForScale = new w(f10);
        }
        return new h(context.getResources().getDisplayMetrics().density, f10, aVarForScale);
    }
}
