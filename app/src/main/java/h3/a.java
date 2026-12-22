package h3;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    @NotNull
    public static final C0386a Companion = new C0386a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f25401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f25402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f25403c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f25404d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f25405e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f25406f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f25407g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f25408h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f25409i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f25410j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f25411k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f25412l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f25413m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f25414n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f25415o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f25416p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f25417q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f25418r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f25419s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f25420t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f25421u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public GestureDetector f25422v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f25423w;

    /* JADX INFO: renamed from: h3.a$a, reason: collision with other inner class name */
    public static final class C0386a {
        public /* synthetic */ C0386a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C0386a() {
        }
    }

    public interface b {
        boolean onZoomEvent(@NotNull c cVar);
    }

    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f25424a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f25425b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f25426c;

        /* JADX INFO: renamed from: h3.a$c$a, reason: collision with other inner class name */
        public static final class C0387a extends c {
            public C0387a(long j10, int i10, int i11) {
                super(j10, i10, i11, null);
            }
        }

        public static final class b extends c {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final float f25427d;

            public b(long j10, int i10, int i11, float f10) {
                super(j10, i10, i11, null);
                this.f25427d = f10;
            }

            public final float getIncrementalScaleFactor() {
                return this.f25427d;
            }
        }

        /* JADX INFO: renamed from: h3.a$c$c, reason: collision with other inner class name */
        public static final class C0388c extends c {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final float f25428d;

            public C0388c(long j10, int i10, int i11, float f10) {
                super(j10, i10, i11, null);
                this.f25428d = f10;
            }

            public final float getIncrementalScaleFactor() {
                return this.f25428d;
            }
        }

        public /* synthetic */ c(long j10, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(j10, i10, i11);
        }

        public final long getEventTime() {
            return this.f25424a;
        }

        public final int getFocusX() {
            return this.f25425b;
        }

        public final int getFocusY() {
            return this.f25426c;
        }

        public c(long j10, int i10, int i11) {
            this.f25424a = j10;
            this.f25425b = i10;
            this.f25426c = i11;
        }
    }

    public static final class d extends GestureDetector.SimpleOnGestureListener {
        public d() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent e10) {
            Intrinsics.checkNotNullParameter(e10, "e");
            a.this.f25419s = e10.getX();
            a.this.f25420t = e10.getY();
            a.this.f25421u = 1;
            return true;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @SuppressLint({"ExecutorRegistration"})
    public a(@NotNull Context context, int i10, @NotNull b listener) {
        this(context, i10, 0, listener, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    public final float a() {
        if (!b()) {
            float f10 = this.f25410j;
            if (f10 > 0.0f) {
                return this.f25409i / f10;
            }
            return 1.0f;
        }
        boolean z10 = this.f25423w;
        boolean z11 = (z10 && this.f25409i < this.f25410j) || (!z10 && this.f25409i > this.f25410j);
        float fAbs = Math.abs(1 - (this.f25409i / this.f25410j)) * 0.5f;
        if (this.f25410j <= this.f25402b) {
            return 1.0f;
        }
        return z11 ? fAbs + 1.0f : 1.0f - fAbs;
    }

    public final boolean b() {
        return this.f25421u != 0;
    }

    public final long getTimeDelta() {
        return this.f25415o - this.f25418r;
    }

    public final boolean isQuickZoomEnabled() {
        return this.f25407g;
    }

    public final boolean isStylusZoomEnabled() {
        return this.f25408h;
    }

    public final boolean onTouchEvent(@NotNull MotionEvent event) {
        boolean z10;
        float f10;
        float f11;
        Intrinsics.checkNotNullParameter(event, "event");
        this.f25415o = event.getEventTime();
        int actionMasked = event.getActionMasked();
        if (this.f25407g) {
            this.f25422v.onTouchEvent(event);
        }
        int pointerCount = event.getPointerCount();
        boolean z11 = (event.getButtonState() & 32) != 0;
        boolean z12 = this.f25421u == 2 && !z11;
        boolean z13 = actionMasked == 1 || actionMasked == 3 || z12;
        float fAbs = 0.0f;
        if (actionMasked == 0 || z13) {
            if (this.f25416p) {
                z10 = true;
                this.f25404d.onZoomEvent(new c.b(this.f25415o, this.f25405e, this.f25406f, a()));
                this.f25416p = false;
                this.f25417q = 0.0f;
                this.f25421u = 0;
            } else {
                z10 = true;
                if (b() && z13) {
                    this.f25416p = false;
                    this.f25417q = 0.0f;
                    this.f25421u = 0;
                }
            }
            if (z13) {
                return z10;
            }
        } else {
            z10 = true;
        }
        if (!this.f25416p && this.f25408h && !b() && !z13 && z11) {
            this.f25419s = event.getX();
            this.f25420t = event.getY();
            this.f25421u = 2;
            this.f25417q = 0.0f;
        }
        boolean z14 = (actionMasked == 0 || actionMasked == 6 || actionMasked == 5 || z12) ? z10 : false;
        boolean z15 = actionMasked == 6 ? z10 : false;
        int actionIndex = z15 ? event.getActionIndex() : -1;
        int i10 = z15 ? pointerCount - 1 : pointerCount;
        if (b()) {
            f11 = this.f25419s;
            f10 = this.f25420t;
            this.f25423w = event.getY() < f10 ? z10 : false;
        } else {
            float x10 = 0.0f;
            float y10 = 0.0f;
            for (int i11 = 0; i11 < pointerCount; i11++) {
                if (actionIndex != i11) {
                    x10 += event.getX(i11);
                    y10 += event.getY(i11);
                }
            }
            float f12 = i10;
            float f13 = x10 / f12;
            f10 = y10 / f12;
            f11 = f13;
        }
        float fAbs2 = 0.0f;
        for (int i12 = 0; i12 < pointerCount; i12++) {
            if (actionIndex != i12) {
                fAbs += Math.abs(event.getX(i12) - f11);
                fAbs2 += Math.abs(event.getY(i12) - f10);
            }
        }
        float f14 = i10;
        float f15 = fAbs / f14;
        float f16 = fAbs2 / f14;
        float f17 = 2;
        float f18 = f15 * f17;
        float f19 = f16 * f17;
        float fHypot = b() ? f19 : (float) Math.hypot(f18, f19);
        boolean z16 = this.f25416p;
        this.f25405e = vb.d.roundToInt(f11);
        this.f25406f = vb.d.roundToInt(f10);
        if (!b() && this.f25416p && (fHypot < this.f25403c || z14)) {
            this.f25404d.onZoomEvent(new c.b(this.f25415o, this.f25405e, this.f25406f, a()));
            this.f25416p = false;
            this.f25417q = fHypot;
        }
        if (z14) {
            this.f25411k = f18;
            this.f25413m = f18;
            this.f25412l = f19;
            this.f25414n = f19;
            this.f25409i = fHypot;
            this.f25410j = fHypot;
            this.f25417q = fHypot;
        }
        int i13 = b() ? this.f25402b : this.f25403c;
        if (!this.f25416p && fHypot >= i13 && (z16 || Math.abs(fHypot - this.f25417q) > this.f25402b)) {
            this.f25411k = f18;
            this.f25413m = f18;
            this.f25412l = f19;
            this.f25414n = f19;
            this.f25409i = fHypot;
            this.f25410j = fHypot;
            long j10 = this.f25415o;
            this.f25418r = j10;
            this.f25416p = this.f25404d.onZoomEvent(new c.C0387a(j10, this.f25405e, this.f25406f));
        }
        if (actionMasked == 2) {
            this.f25411k = f18;
            this.f25412l = f19;
            this.f25409i = fHypot;
            if (this.f25416p ? this.f25404d.onZoomEvent(new c.C0388c(this.f25415o, this.f25405e, this.f25406f, a())) : z10) {
                this.f25413m = this.f25411k;
                this.f25414n = this.f25412l;
                this.f25410j = this.f25409i;
                this.f25418r = this.f25415o;
            }
        }
        return z10;
    }

    public final void setQuickZoomEnabled(boolean z10) {
        this.f25407g = z10;
    }

    public final void setStylusZoomEnabled(boolean z10) {
        this.f25408h = z10;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @SuppressLint({"ExecutorRegistration"})
    public a(@NotNull Context context, @NotNull b listener) {
        this(context, 0, 0, listener, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @SuppressLint({"ExecutorRegistration"})
    public a(@NotNull Context context, int i10, int i11, @NotNull b listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f25401a = context;
        this.f25402b = i10;
        this.f25403c = i11;
        this.f25404d = listener;
        this.f25407g = true;
        this.f25408h = true;
        this.f25422v = new GestureDetector(context, new d());
    }

    public /* synthetic */ a(Context context, int i10, int i11, b bVar, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? ViewConfiguration.get(context).getScaledTouchSlop() * 2 : i10, (i12 & 4) != 0 ? 0 : i11, bVar);
    }
}
