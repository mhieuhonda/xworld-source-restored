package androidx.compose.ui.text.style;

import androidx.compose.ui.text.SpanStyleKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class q {
    @NotNull
    public static final p lerp(@NotNull p pVar, @NotNull p pVar2, float f10) {
        return new p(SpanStyleKt.m3291lerpTextUnitInheritableC3pnCVY(pVar.m3737getFirstLineXSAIIZE(), pVar2.m3737getFirstLineXSAIIZE(), f10), SpanStyleKt.m3291lerpTextUnitInheritableC3pnCVY(pVar.m3738getRestLineXSAIIZE(), pVar2.m3738getRestLineXSAIIZE(), f10), null);
    }
}
