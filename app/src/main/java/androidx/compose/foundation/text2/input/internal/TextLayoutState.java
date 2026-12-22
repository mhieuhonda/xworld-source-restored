package androidx.compose.foundation.text2.input.internal;

import androidx.compose.runtime.g3;
import androidx.compose.runtime.j3;
import androidx.compose.runtime.s1;
import androidx.compose.ui.text.f0;
import androidx.compose.ui.text.font.m;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class TextLayoutState {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public w f6506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Function2 f6507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w f6508c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s1 f6509d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final s1 f6510e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final s1 f6511f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final s1 f6512g;

    public TextLayoutState() {
        w wVar = new w();
        this.f6506a = wVar;
        this.f6508c = wVar;
        this.f6509d = g3.mutableStateOf(null, g3.neverEqualPolicy());
        this.f6510e = g3.mutableStateOf(null, g3.neverEqualPolicy());
        this.f6511f = g3.mutableStateOf(null, g3.neverEqualPolicy());
        this.f6512g = j3.mutableStateOf$default(o4.i.m5600boximpl(o4.i.m5602constructorimpl(0)), null, 2, null);
    }

    /* JADX INFO: renamed from: getOffsetForPosition-3MmeM6k$default, reason: not valid java name */
    public static /* synthetic */ int m1030getOffsetForPosition3MmeM6k$default(TextLayoutState textLayoutState, long j10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return textLayoutState.m1032getOffsetForPosition3MmeM6k(j10, z10);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long a(long r6) {
        /*
            r5 = this;
            androidx.compose.ui.layout.s r0 = r5.getTextLayoutNodeCoordinates()
            if (r0 == 0) goto L22
            boolean r1 = r0.isAttached()
            if (r1 == 0) goto L1a
            androidx.compose.ui.layout.s r1 = r5.getDecoratorNodeCoordinates()
            r2 = 0
            if (r1 == 0) goto L20
            r3 = 0
            r4 = 2
            z3.h r2 = androidx.compose.ui.layout.r.c(r1, r0, r3, r4, r2)
            goto L20
        L1a:
            z3.h$a r0 = z3.h.Companion
            z3.h r2 = r0.getZero()
        L20:
            if (r2 != 0) goto L28
        L22:
            z3.h$a r0 = z3.h.Companion
            z3.h r2 = r0.getZero()
        L28:
            long r6 = androidx.compose.foundation.text2.input.internal.a0.m1045coerceIn3MmeM6k(r6, r2)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text2.input.internal.TextLayoutState.a(long):long");
    }

    public final androidx.compose.ui.layout.s getCoreNodeCoordinates() {
        return (androidx.compose.ui.layout.s) this.f6510e.getValue();
    }

    public final androidx.compose.ui.layout.s getDecoratorNodeCoordinates() {
        return (androidx.compose.ui.layout.s) this.f6511f.getValue();
    }

    public final androidx.compose.ui.text.b0 getLayoutResult() {
        return (androidx.compose.ui.text.b0) this.f6508c.getValue();
    }

    /* JADX INFO: renamed from: getMinHeightForSingleLineField-D9Ej5fM, reason: not valid java name */
    public final float m1031getMinHeightForSingleLineFieldD9Ej5fM() {
        return ((o4.i) this.f6512g.getValue()).m5616unboximpl();
    }

    /* JADX INFO: renamed from: getOffsetForPosition-3MmeM6k, reason: not valid java name */
    public final int m1032getOffsetForPosition3MmeM6k(long j10, boolean z10) {
        androidx.compose.ui.text.b0 layoutResult = getLayoutResult();
        if (layoutResult == null) {
            return -1;
        }
        if (z10) {
            j10 = a(j10);
        }
        return layoutResult.m3312getOffsetForPositionk4lQ0M(a0.m1046fromDecorationToTextLayoutUv8p0NA(this, j10));
    }

    public final Function2<o4.e, Function0<androidx.compose.ui.text.b0>, Unit> getOnTextLayout() {
        return this.f6507b;
    }

    public final androidx.compose.ui.layout.s getTextLayoutNodeCoordinates() {
        return (androidx.compose.ui.layout.s) this.f6509d.getValue();
    }

    /* JADX INFO: renamed from: isPositionOnText-k-4lQ0M, reason: not valid java name */
    public final boolean m1033isPositionOnTextk4lQ0M(long j10) {
        androidx.compose.ui.text.b0 layoutResult = getLayoutResult();
        if (layoutResult == null) {
            return false;
        }
        long jM1046fromDecorationToTextLayoutUv8p0NA = a0.m1046fromDecorationToTextLayoutUv8p0NA(this, a(j10));
        int lineForVerticalPosition = layoutResult.getLineForVerticalPosition(z3.f.m6848getYimpl(jM1046fromDecorationToTextLayoutUv8p0NA));
        return z3.f.m6847getXimpl(jM1046fromDecorationToTextLayoutUv8p0NA) >= layoutResult.getLineLeft(lineForVerticalPosition) && z3.f.m6847getXimpl(jM1046fromDecorationToTextLayoutUv8p0NA) <= layoutResult.getLineRight(lineForVerticalPosition);
    }

    @NotNull
    /* JADX INFO: renamed from: layoutWithNewMeasureInputs--hBUhpc, reason: not valid java name */
    public final androidx.compose.ui.text.b0 m1034layoutWithNewMeasureInputshBUhpc(@NotNull o4.e eVar, @NotNull LayoutDirection layoutDirection, @NotNull m.b bVar, long j10) {
        androidx.compose.ui.text.b0 b0VarM1090layoutWithNewMeasureInputshBUhpc = this.f6506a.m1090layoutWithNewMeasureInputshBUhpc(eVar, layoutDirection, bVar, j10);
        Function2 function2 = this.f6507b;
        if (function2 != null) {
            function2.invoke(eVar, new Function0<androidx.compose.ui.text.b0>() { // from class: androidx.compose.foundation.text2.input.internal.TextLayoutState$layoutWithNewMeasureInputs$1$textLayoutProvider$1
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final androidx.compose.ui.text.b0 invoke() {
                    return this.this$0.f6506a.getValue();
                }
            });
        }
        return b0VarM1090layoutWithNewMeasureInputshBUhpc;
    }

    public final void setCoreNodeCoordinates(androidx.compose.ui.layout.s sVar) {
        this.f6510e.setValue(sVar);
    }

    public final void setDecoratorNodeCoordinates(androidx.compose.ui.layout.s sVar) {
        this.f6511f.setValue(sVar);
    }

    /* JADX INFO: renamed from: setMinHeightForSingleLineField-0680j_4, reason: not valid java name */
    public final void m1035setMinHeightForSingleLineField0680j_4(float f10) {
        this.f6512g.setValue(o4.i.m5600boximpl(f10));
    }

    public final void setOnTextLayout(Function2<? super o4.e, ? super Function0<androidx.compose.ui.text.b0>, Unit> function2) {
        this.f6507b = function2;
    }

    public final void setTextLayoutNodeCoordinates(androidx.compose.ui.layout.s sVar) {
        this.f6509d.setValue(sVar);
    }

    public final void updateNonMeasureInputs(@NotNull TransformedTextFieldState transformedTextFieldState, @NotNull f0 f0Var, boolean z10, boolean z11) {
        this.f6506a.updateNonMeasureInputs(transformedTextFieldState, f0Var, z10, z11);
    }
}
