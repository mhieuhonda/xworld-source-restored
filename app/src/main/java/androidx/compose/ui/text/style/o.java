package androidx.compose.ui.text.style;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class o {
    @NotNull
    public static final n lerp(@NotNull n nVar, @NotNull n nVar2, float f10) {
        return new n(q4.b.lerp(nVar.getScaleX(), nVar2.getScaleX(), f10), q4.b.lerp(nVar.getSkewX(), nVar2.getSkewX(), f10));
    }
}
