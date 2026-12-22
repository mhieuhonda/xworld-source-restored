package androidx.compose.foundation.layout;

import android.os.Build;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.y1;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class WindowInsetsConnection_androidKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f5163a = ViewConfiguration.getScrollFriction();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final double f5164b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final double f5165c;

    static {
        double dLog = Math.log(0.78d) / Math.log(0.9d);
        f5164b = dLog;
        f5165c = dLog - 1.0d;
    }

    @NotNull
    public static final androidx.compose.ui.m imeNestedScroll(@NotNull androidx.compose.ui.m mVar) {
        if (Build.VERSION.SDK_INT < 30) {
            return mVar;
        }
        return ComposedModifierKt.composed(mVar, InspectableValueKt.isDebugInspectorInfoEnabled() ? new Function1<y1, Unit>() { // from class: androidx.compose.foundation.layout.WindowInsetsConnection_androidKt$imeNestedScroll$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(y1 y1Var) {
                invoke2(y1Var);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull y1 y1Var) {
                y1Var.setName("imeNestedScroll");
            }
        } : InspectableValueKt.getNoInspectorInfo(), new ub.n() { // from class: androidx.compose.foundation.layout.WindowInsetsConnection_androidKt.imeNestedScroll.2
            @Override // ub.n
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((androidx.compose.ui.m) obj, (androidx.compose.runtime.k) obj2, ((Number) obj3).intValue());
            }

            @NotNull
            public final androidx.compose.ui.m invoke(@NotNull androidx.compose.ui.m mVar2, androidx.compose.runtime.k kVar, int i10) {
                kVar.startReplaceableGroup(-369978792);
                if (androidx.compose.runtime.m.isTraceInProgress()) {
                    androidx.compose.runtime.m.traceEventStart(-369978792, i10, -1, "androidx.compose.foundation.layout.imeNestedScroll.<anonymous> (WindowInsetsConnection.android.kt:80)");
                }
                androidx.compose.ui.m mVarNestedScroll$default = androidx.compose.ui.input.nestedscroll.c.nestedScroll$default(mVar2, WindowInsetsConnection_androidKt.m592rememberWindowInsetsConnectionVRgvIgI(WindowInsetsHolder.Companion.current(kVar, 8).getIme(), p1.Companion.m671getBottomJoeWqyM(), kVar, 48), null, 2, null);
                if (androidx.compose.runtime.m.isTraceInProgress()) {
                    androidx.compose.runtime.m.traceEventEnd();
                }
                kVar.endReplaceableGroup();
                return mVarNestedScroll$default;
            }
        });
    }

    @NotNull
    /* JADX INFO: renamed from: rememberWindowInsetsConnection-VRgvIgI, reason: not valid java name */
    public static final androidx.compose.ui.input.nestedscroll.b m592rememberWindowInsetsConnectionVRgvIgI(@NotNull f fVar, int i10, androidx.compose.runtime.k kVar, int i11) {
        kVar.startReplaceableGroup(-1011341039);
        if (androidx.compose.runtime.m.isTraceInProgress()) {
            androidx.compose.runtime.m.traceEventStart(-1011341039, i11, -1, "androidx.compose.foundation.layout.rememberWindowInsetsConnection (WindowInsetsConnection.android.kt:108)");
        }
        if (Build.VERSION.SDK_INT < 30) {
            t tVar = t.INSTANCE;
            if (androidx.compose.runtime.m.isTraceInProgress()) {
                androidx.compose.runtime.m.traceEventEnd();
            }
            kVar.endReplaceableGroup();
            return tVar;
        }
        x0 x0VarM681chooseCalculatorni1skBw = x0.Companion.m681chooseCalculatorni1skBw(i10, (LayoutDirection) kVar.consume(CompositionLocalsKt.getLocalLayoutDirection()));
        View view = (View) kVar.consume(AndroidCompositionLocals_androidKt.getLocalView());
        o4.e eVar = (o4.e) kVar.consume(CompositionLocalsKt.getLocalDensity());
        Object[] objArr = {fVar, view, x0VarM681chooseCalculatorni1skBw, eVar};
        kVar.startReplaceableGroup(-568225417);
        boolean zChanged = false;
        for (int i12 = 0; i12 < 4; i12++) {
            zChanged |= kVar.changed(objArr[i12]);
        }
        Object objRememberedValue = kVar.rememberedValue();
        if (zChanged || objRememberedValue == androidx.compose.runtime.k.Companion.getEmpty()) {
            objRememberedValue = new WindowInsetsNestedScrollConnection(fVar, view, x0VarM681chooseCalculatorni1skBw, eVar);
            kVar.updateRememberedValue(objRememberedValue);
        }
        kVar.endReplaceableGroup();
        final WindowInsetsNestedScrollConnection windowInsetsNestedScrollConnection = (WindowInsetsNestedScrollConnection) objRememberedValue;
        EffectsKt.DisposableEffect(windowInsetsNestedScrollConnection, new Function1<androidx.compose.runtime.j0, androidx.compose.runtime.i0>() { // from class: androidx.compose.foundation.layout.WindowInsetsConnection_androidKt$rememberWindowInsetsConnection$1

            public static final class a implements androidx.compose.runtime.i0 {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ WindowInsetsNestedScrollConnection f5166a;

                public a(WindowInsetsNestedScrollConnection windowInsetsNestedScrollConnection) {
                    this.f5166a = windowInsetsNestedScrollConnection;
                }

                @Override // androidx.compose.runtime.i0
                public void dispose() {
                    this.f5166a.dispose();
                }
            }

            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final androidx.compose.runtime.i0 invoke(@NotNull androidx.compose.runtime.j0 j0Var) {
                return new a(windowInsetsNestedScrollConnection);
            }
        }, kVar, 8);
        if (androidx.compose.runtime.m.isTraceInProgress()) {
            androidx.compose.runtime.m.traceEventEnd();
        }
        kVar.endReplaceableGroup();
        return windowInsetsNestedScrollConnection;
    }
}
