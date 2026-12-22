package androidx.compose.animation;

import android.view.ViewConfiguration;
import androidx.compose.ui.platform.CompositionLocalsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f4550a = ViewConfiguration.getScrollFriction();

    public static final float getPlatformFlingScrollFriction() {
        return f4550a;
    }

    @NotNull
    public static final <T> androidx.compose.animation.core.v rememberSplineBasedDecay(androidx.compose.runtime.k kVar, int i10) {
        kVar.startReplaceableGroup(904445851);
        if (androidx.compose.runtime.m.isTraceInProgress()) {
            androidx.compose.runtime.m.traceEventStart(904445851, i10, -1, "androidx.compose.animation.rememberSplineBasedDecay (SplineBasedFloatDecayAnimationSpec.android.kt:40)");
        }
        o4.e eVar = (o4.e) kVar.consume(CompositionLocalsKt.getLocalDensity());
        Float fValueOf = Float.valueOf(eVar.getDensity());
        kVar.startReplaceableGroup(1157296644);
        boolean zChanged = kVar.changed(fValueOf);
        Object objRememberedValue = kVar.rememberedValue();
        if (zChanged || objRememberedValue == androidx.compose.runtime.k.Companion.getEmpty()) {
            objRememberedValue = androidx.compose.animation.core.x.generateDecayAnimationSpec(new c0(eVar));
            kVar.updateRememberedValue(objRememberedValue);
        }
        kVar.endReplaceableGroup();
        androidx.compose.animation.core.v vVar = (androidx.compose.animation.core.v) objRememberedValue;
        if (androidx.compose.runtime.m.isTraceInProgress()) {
            androidx.compose.runtime.m.traceEventEnd();
        }
        kVar.endReplaceableGroup();
        return vVar;
    }
}
