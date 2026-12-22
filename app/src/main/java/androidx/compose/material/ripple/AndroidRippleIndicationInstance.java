package androidx.compose.material.ripple;

import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.interaction.l;
import androidx.compose.runtime.j3;
import androidx.compose.runtime.o2;
import androidx.compose.runtime.r3;
import androidx.compose.runtime.s1;
import androidx.compose.ui.graphics.b2;
import androidx.compose.ui.graphics.h0;
import androidx.compose.ui.graphics.t1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class AndroidRippleIndicationInstance extends g implements o2 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f6664b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f6665c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r3 f6666d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final r3 f6667e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ViewGroup f6668f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public RippleContainer f6669g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final s1 f6670h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final s1 f6671i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f6672j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f6673k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Function0 f6674l;

    public /* synthetic */ AndroidRippleIndicationInstance(boolean z10, float f10, r3 r3Var, r3 r3Var2, ViewGroup viewGroup, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, f10, r3Var, r3Var2, viewGroup);
    }

    public final void a() {
        RippleContainer rippleContainer = this.f6669g;
        if (rippleContainer != null) {
            rippleContainer.disposeRippleIfNeeded(this);
        }
    }

    @Override // androidx.compose.material.ripple.g
    public void addRipple(@NotNull l lVar, @NotNull CoroutineScope coroutineScope) {
        RippleHostView rippleHostView = c().getRippleHostView(this);
        rippleHostView.m1120addRippleKOepWvA(lVar, this.f6664b, this.f6672j, this.f6673k, ((b2) this.f6666d.getValue()).m2323unboximpl(), ((c) this.f6667e.getValue()).getPressedAlpha(), this.f6674l);
        f(rippleHostView);
    }

    public final boolean b() {
        return ((Boolean) this.f6671i.getValue()).booleanValue();
    }

    public final RippleContainer c() {
        RippleContainer rippleContainer = this.f6669g;
        if (rippleContainer != null) {
            Intrinsics.checkNotNull(rippleContainer);
            return rippleContainer;
        }
        int childCount = this.f6668f.getChildCount();
        int i10 = 0;
        while (true) {
            if (i10 >= childCount) {
                break;
            }
            View childAt = this.f6668f.getChildAt(i10);
            if (childAt instanceof RippleContainer) {
                this.f6669g = (RippleContainer) childAt;
                break;
            }
            i10++;
        }
        if (this.f6669g == null) {
            RippleContainer rippleContainer2 = new RippleContainer(this.f6668f.getContext());
            this.f6668f.addView(rippleContainer2);
            this.f6669g = rippleContainer2;
        }
        RippleContainer rippleContainer3 = this.f6669g;
        Intrinsics.checkNotNull(rippleContainer3);
        return rippleContainer3;
    }

    public final RippleHostView d() {
        return (RippleHostView) this.f6670h.getValue();
    }

    @Override // androidx.compose.material.ripple.g, androidx.compose.foundation.d0
    public void drawIndication(@NotNull a4.d dVar) {
        this.f6672j = dVar.mo21getSizeNHjbRc();
        this.f6673k = Float.isNaN(this.f6665c) ? vb.d.roundToInt(d.m1124getRippleEndRadiuscSwnlzA(dVar, this.f6664b, dVar.mo21getSizeNHjbRc())) : dVar.mo23roundToPx0680j_4(this.f6665c);
        long jM2323unboximpl = ((b2) this.f6666d.getValue()).m2323unboximpl();
        float pressedAlpha = ((c) this.f6667e.getValue()).getPressedAlpha();
        dVar.drawContent();
        m1126drawStateLayerH2RKhps(dVar, this.f6665c, jM2323unboximpl);
        t1 canvas = dVar.getDrawContext().getCanvas();
        b();
        RippleHostView rippleHostViewD = d();
        if (rippleHostViewD != null) {
            rippleHostViewD.m1121updateRipplePropertiesbiQXAtU(dVar.mo21getSizeNHjbRc(), this.f6673k, jM2323unboximpl, pressedAlpha);
            rippleHostViewD.draw(h0.getNativeCanvas(canvas));
        }
    }

    public final void e(boolean z10) {
        this.f6671i.setValue(Boolean.valueOf(z10));
    }

    public final void f(RippleHostView rippleHostView) {
        this.f6670h.setValue(rippleHostView);
    }

    @Override // androidx.compose.runtime.o2
    public void onAbandoned() {
        a();
    }

    @Override // androidx.compose.runtime.o2
    public void onForgotten() {
        a();
    }

    @Override // androidx.compose.runtime.o2
    public void onRemembered() {
    }

    @Override // androidx.compose.material.ripple.g
    public void removeRipple(@NotNull l lVar) {
        RippleHostView rippleHostViewD = d();
        if (rippleHostViewD != null) {
            rippleHostViewD.removeRipple();
        }
    }

    public final void resetHostView() {
        f(null);
    }

    public AndroidRippleIndicationInstance(boolean z10, float f10, r3 r3Var, r3 r3Var2, ViewGroup viewGroup) {
        super(z10, r3Var2);
        this.f6664b = z10;
        this.f6665c = f10;
        this.f6666d = r3Var;
        this.f6667e = r3Var2;
        this.f6668f = viewGroup;
        this.f6670h = j3.mutableStateOf$default(null, null, 2, null);
        this.f6671i = j3.mutableStateOf$default(Boolean.TRUE, null, 2, null);
        this.f6672j = z3.l.Companion.m6925getZeroNHjbRc();
        this.f6673k = -1;
        this.f6674l = new Function0<Unit>() { // from class: androidx.compose.material.ripple.AndroidRippleIndicationInstance$onInvalidateRipple$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.this$0.e(!r0.b());
            }
        };
    }
}
