package androidx.compose.foundation.text2.input.internal;

import androidx.compose.ui.text.input.c0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class u {
    @NotNull
    public static final androidx.compose.foundation.text.k withDefaultsFrom(@NotNull androidx.compose.foundation.text.k kVar, androidx.compose.foundation.text.k kVar2) {
        if (kVar2 == null) {
            return kVar;
        }
        return new androidx.compose.foundation.text.k(!androidx.compose.ui.text.input.b0.m3475equalsimpl0(kVar.m874getCapitalizationIUNYP9k(), androidx.compose.ui.text.input.b0.Companion.m3484getNoneIUNYP9k()) ? kVar.m874getCapitalizationIUNYP9k() : kVar2.m874getCapitalizationIUNYP9k(), kVar.getAutoCorrect() && kVar2.getAutoCorrect(), !c0.m3490equalsimpl0(kVar.m876getKeyboardTypePjHm6EE(), c0.Companion.m3510getTextPjHm6EE()) ? kVar.m876getKeyboardTypePjHm6EE() : kVar2.m876getKeyboardTypePjHm6EE(), !androidx.compose.ui.text.input.w.m3518equalsimpl0(kVar.m875getImeActioneUduSuo(), androidx.compose.ui.text.input.w.Companion.m3530getDefaulteUduSuo()) ? kVar.m875getImeActioneUduSuo() : kVar2.m875getImeActioneUduSuo(), null, 16, null);
    }
}
