package androidx.compose.material3;

import androidx.compose.foundation.interaction.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class b1 {

    @NotNull
    public static final b1 INSTANCE = new b1();

    public final androidx.compose.animation.core.f incomingAnimationSpecForInteraction(@NotNull androidx.compose.foundation.interaction.f fVar) {
        if ((fVar instanceof androidx.compose.foundation.interaction.l) || (fVar instanceof a.b) || (fVar instanceof androidx.compose.foundation.interaction.d) || (fVar instanceof androidx.compose.foundation.interaction.b)) {
            return c1.f7352b;
        }
        return null;
    }

    public final androidx.compose.animation.core.f outgoingAnimationSpecForInteraction(@NotNull androidx.compose.foundation.interaction.f fVar) {
        if (!(fVar instanceof androidx.compose.foundation.interaction.l) && !(fVar instanceof a.b)) {
            if (fVar instanceof androidx.compose.foundation.interaction.d) {
                return c1.f7354d;
            }
            if (fVar instanceof androidx.compose.foundation.interaction.b) {
                return c1.f7353c;
            }
            return null;
        }
        return c1.f7353c;
    }
}
