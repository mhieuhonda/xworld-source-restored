package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.animation.core.z f7351a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final androidx.compose.animation.core.c1 f7352b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final androidx.compose.animation.core.c1 f7353c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final androidx.compose.animation.core.c1 f7354d;

    static {
        androidx.compose.animation.core.t tVar = new androidx.compose.animation.core.t(0.4f, 0.0f, 0.6f, 1.0f);
        f7351a = tVar;
        f7352b = new androidx.compose.animation.core.c1(120, 0, androidx.compose.animation.core.b0.getFastOutSlowInEasing(), 2, null);
        int i10 = 2;
        DefaultConstructorMarker defaultConstructorMarker = null;
        int i11 = 0;
        f7353c = new androidx.compose.animation.core.c1(150, i11, tVar, i10, defaultConstructorMarker);
        f7354d = new androidx.compose.animation.core.c1(120, i11, tVar, i10, defaultConstructorMarker);
    }

    /* JADX INFO: renamed from: animateElevation-rAjV9yQ, reason: not valid java name */
    public static final Object m1575animateElevationrAjV9yQ(@NotNull Animatable animatable, float f10, androidx.compose.foundation.interaction.f fVar, androidx.compose.foundation.interaction.f fVar2, @NotNull kotlin.coroutines.e<? super Unit> eVar) {
        androidx.compose.animation.core.f fVarIncomingAnimationSpecForInteraction = fVar2 != null ? b1.INSTANCE.incomingAnimationSpecForInteraction(fVar2) : fVar != null ? b1.INSTANCE.outgoingAnimationSpecForInteraction(fVar) : null;
        if (fVarIncomingAnimationSpecForInteraction != null) {
            Object objAnimateTo$default = Animatable.animateTo$default(animatable, o4.i.m5600boximpl(f10), fVarIncomingAnimationSpecForInteraction, null, null, eVar, 12, null);
            return objAnimateTo$default == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objAnimateTo$default : Unit.INSTANCE;
        }
        Object objSnapTo = animatable.snapTo(o4.i.m5600boximpl(f10), eVar);
        return objSnapTo == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objSnapTo : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: animateElevation-rAjV9yQ$default, reason: not valid java name */
    public static /* synthetic */ Object m1576animateElevationrAjV9yQ$default(Animatable animatable, float f10, androidx.compose.foundation.interaction.f fVar, androidx.compose.foundation.interaction.f fVar2, kotlin.coroutines.e eVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            fVar = null;
        }
        if ((i10 & 4) != 0) {
            fVar2 = null;
        }
        return m1575animateElevationrAjV9yQ(animatable, f10, fVar, fVar2, eVar);
    }
}
