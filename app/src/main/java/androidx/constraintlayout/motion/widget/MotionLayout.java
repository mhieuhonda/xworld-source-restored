package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.view.Display;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.motion.widget.r;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Constraints;
import androidx.constraintlayout.widget.R$id;
import androidx.constraintlayout.widget.R$styleable;
import androidx.core.view.t0;
import com.reown.android.pulse.model.ConnectionMethod;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class MotionLayout extends ConstraintLayout implements t0 {
    public static final int DEBUG_SHOW_NONE = 0;
    public static final int DEBUG_SHOW_PATH = 2;
    public static final int DEBUG_SHOW_PROGRESS = 1;
    public static boolean IS_IN_EDIT_MODE = false;
    public static final int TOUCH_UP_COMPLETE = 0;
    public static final int TOUCH_UP_COMPLETE_TO_END = 2;
    public static final int TOUCH_UP_COMPLETE_TO_START = 1;
    public static final int TOUCH_UP_DECELERATE = 4;
    public static final int TOUCH_UP_DECELERATE_AND_COMPLETE = 5;
    public static final int TOUCH_UP_NEVER_TO_END = 7;
    public static final int TOUCH_UP_NEVER_TO_START = 6;
    public static final int TOUCH_UP_STOP = 3;
    public static final int VELOCITY_LAYOUT = 1;
    public static final int VELOCITY_POST_LAYOUT = 0;
    public static final int VELOCITY_STATIC_LAYOUT = 3;
    public static final int VELOCITY_STATIC_POST_LAYOUT = 2;
    public androidx.constraintlayout.motion.utils.b A;
    public View A0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public f f11494B;
    public Matrix B0;
    public androidx.constraintlayout.motion.widget.c C;
    public ArrayList C0;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public boolean f11495D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int f11496E;
    public int F;
    public int G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f11497H;
    public boolean I;
    public float J;
    public float K;
    public long L;
    public float M;
    public boolean N;
    public ArrayList O;
    public ArrayList P;
    public ArrayList Q;
    public CopyOnWriteArrayList R;
    public int S;
    public long T;
    public float U;
    public int V;
    public float W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public r f11498a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f11499a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Interpolator f11500b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f11501b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Interpolator f11502c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f11503c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f11504d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f11505d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11506e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f11507e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11508f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f11509f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11510g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f11511g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11512h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public float f11513h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f11514i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public androidx.constraintlayout.core.motion.utils.f f11515i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f11516j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f11517j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public HashMap f11518k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public k f11519k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f11520l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public Runnable f11521l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f11522m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int[] f11523m0;
    protected boolean mMeasureDuringTransition;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f11524n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f11525n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f11526o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public boolean f11527o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f11528p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public int f11529p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f11530q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public HashMap f11531q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f11532r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f11533r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f11534s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f11535s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f11536t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f11537t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public l f11538u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public Rect f11539u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f11540v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public boolean f11541v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f11542w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public TransitionState f11543w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f11544x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public h f11545x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public g f11546y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public boolean f11547y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f11548z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public RectF f11549z0;

    public enum TransitionState {
        UNDEFINED,
        SETUP,
        MOVING,
        FINISHED
    }

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MotionLayout.this.f11519k0.a();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MotionLayout.this.f11527o0 = false;
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f11552a;

        public c(View view) {
            this.f11552a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f11552a.setNestedScrollingEnabled(true);
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MotionLayout.this.f11519k0.a();
        }
    }

    public static /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f11555a;

        static {
            int[] iArr = new int[TransitionState.values().length];
            f11555a = iArr;
            try {
                iArr[TransitionState.UNDEFINED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11555a[TransitionState.SETUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11555a[TransitionState.MOVING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11555a[TransitionState.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public class f extends p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f11556a = 0.0f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f11557b = 0.0f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f11558c;

        public f() {
        }

        public void config(float f10, float f11, float f12) {
            this.f11556a = f10;
            this.f11557b = f11;
            this.f11558c = f12;
        }

        @Override // androidx.constraintlayout.motion.widget.p, android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            float f11;
            float f12;
            float f13 = this.f11556a;
            if (f13 > 0.0f) {
                float f14 = this.f11558c;
                if (f13 / f14 < f10) {
                    f10 = f13 / f14;
                }
                MotionLayout.this.f11504d = f13 - (f14 * f10);
                f11 = (f13 * f10) - (((f14 * f10) * f10) / 2.0f);
                f12 = this.f11557b;
            } else {
                float f15 = this.f11558c;
                if ((-f13) / f15 < f10) {
                    f10 = (-f13) / f15;
                }
                MotionLayout.this.f11504d = (f15 * f10) + f13;
                f11 = (f13 * f10) + (((f15 * f10) * f10) / 2.0f);
                f12 = this.f11557b;
            }
            return f11 + f12;
        }

        @Override // androidx.constraintlayout.motion.widget.p
        public float getVelocity() {
            return MotionLayout.this.f11504d;
        }
    }

    public class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float[] f11560a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int[] f11561b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float[] f11562c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Path f11563d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Paint f11564e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Paint f11565f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Paint f11566g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Paint f11567h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public Paint f11568i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float[] f11569j;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public DashPathEffect f11575p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f11576q;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f11579t;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f11570k = -21965;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final int f11571l = -2067046;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final int f11572m = -13391360;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final int f11573n = 1996488704;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final int f11574o = 10;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public Rect f11577r = new Rect();

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public boolean f11578s = false;

        public g() {
            this.f11579t = 1;
            Paint paint = new Paint();
            this.f11564e = paint;
            paint.setAntiAlias(true);
            this.f11564e.setColor(-21965);
            this.f11564e.setStrokeWidth(2.0f);
            Paint paint2 = this.f11564e;
            Paint.Style style = Paint.Style.STROKE;
            paint2.setStyle(style);
            Paint paint3 = new Paint();
            this.f11565f = paint3;
            paint3.setAntiAlias(true);
            this.f11565f.setColor(-2067046);
            this.f11565f.setStrokeWidth(2.0f);
            this.f11565f.setStyle(style);
            Paint paint4 = new Paint();
            this.f11566g = paint4;
            paint4.setAntiAlias(true);
            this.f11566g.setColor(-13391360);
            this.f11566g.setStrokeWidth(2.0f);
            this.f11566g.setStyle(style);
            Paint paint5 = new Paint();
            this.f11567h = paint5;
            paint5.setAntiAlias(true);
            this.f11567h.setColor(-13391360);
            this.f11567h.setTextSize(MotionLayout.this.getContext().getResources().getDisplayMetrics().density * 12.0f);
            this.f11569j = new float[8];
            Paint paint6 = new Paint();
            this.f11568i = paint6;
            paint6.setAntiAlias(true);
            DashPathEffect dashPathEffect = new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f);
            this.f11575p = dashPathEffect;
            this.f11566g.setPathEffect(dashPathEffect);
            this.f11562c = new float[100];
            this.f11561b = new int[50];
            if (this.f11578s) {
                this.f11564e.setStrokeWidth(8.0f);
                this.f11568i.setStrokeWidth(8.0f);
                this.f11565f.setStrokeWidth(8.0f);
                this.f11579t = 4;
            }
        }

        public final void a(Canvas canvas) {
            canvas.drawLines(this.f11560a, this.f11564e);
        }

        public final void b(Canvas canvas) {
            boolean z10 = false;
            boolean z11 = false;
            for (int i10 = 0; i10 < this.f11576q; i10++) {
                int i11 = this.f11561b[i10];
                if (i11 == 1) {
                    z10 = true;
                }
                if (i11 == 0) {
                    z11 = true;
                }
            }
            if (z10) {
                e(canvas);
            }
            if (z11) {
                c(canvas);
            }
        }

        public final void c(Canvas canvas) {
            float[] fArr = this.f11560a;
            float f10 = fArr[0];
            float f11 = fArr[1];
            float f12 = fArr[fArr.length - 2];
            float f13 = fArr[fArr.length - 1];
            canvas.drawLine(Math.min(f10, f12), Math.max(f11, f13), Math.max(f10, f12), Math.max(f11, f13), this.f11566g);
            canvas.drawLine(Math.min(f10, f12), Math.min(f11, f13), Math.min(f10, f12), Math.max(f11, f13), this.f11566g);
        }

        public final void d(Canvas canvas, float f10, float f11) {
            float[] fArr = this.f11560a;
            float f12 = fArr[0];
            float f13 = fArr[1];
            float f14 = fArr[fArr.length - 2];
            float f15 = fArr[fArr.length - 1];
            float fMin = Math.min(f12, f14);
            float fMax = Math.max(f13, f15);
            float fMin2 = f10 - Math.min(f12, f14);
            float fMax2 = Math.max(f13, f15) - f11;
            String str = "" + (((int) (((double) ((fMin2 * 100.0f) / Math.abs(f14 - f12))) + 0.5d)) / 100.0f);
            j(str, this.f11567h);
            canvas.drawText(str, ((fMin2 / 2.0f) - (this.f11577r.width() / 2)) + fMin, f11 - 20.0f, this.f11567h);
            canvas.drawLine(f10, f11, Math.min(f12, f14), f11, this.f11566g);
            String str2 = "" + (((int) (((double) ((fMax2 * 100.0f) / Math.abs(f15 - f13))) + 0.5d)) / 100.0f);
            j(str2, this.f11567h);
            canvas.drawText(str2, f10 + 5.0f, fMax - ((fMax2 / 2.0f) - (this.f11577r.height() / 2)), this.f11567h);
            canvas.drawLine(f10, f11, f10, Math.max(f13, f15), this.f11566g);
        }

        public void draw(Canvas canvas, HashMap<View, n> map, int i10, int i11) {
            if (map == null || map.size() == 0) {
                return;
            }
            canvas.save();
            if (!MotionLayout.this.isInEditMode() && (i11 & 1) == 2) {
                String str = MotionLayout.this.getContext().getResources().getResourceName(MotionLayout.this.f11510g) + ":" + MotionLayout.this.getProgress();
                canvas.drawText(str, 10.0f, MotionLayout.this.getHeight() - 30, this.f11567h);
                canvas.drawText(str, 11.0f, MotionLayout.this.getHeight() - 29, this.f11564e);
            }
            for (n nVar : map.values()) {
                int drawPath = nVar.getDrawPath();
                if (i11 > 0 && drawPath == 0) {
                    drawPath = 1;
                }
                if (drawPath != 0) {
                    this.f11576q = nVar.b(this.f11562c, this.f11561b);
                    if (drawPath >= 1) {
                        int i12 = i10 / 16;
                        float[] fArr = this.f11560a;
                        if (fArr == null || fArr.length != i12 * 2) {
                            this.f11560a = new float[i12 * 2];
                            this.f11563d = new Path();
                        }
                        int i13 = this.f11579t;
                        canvas.translate(i13, i13);
                        this.f11564e.setColor(1996488704);
                        this.f11568i.setColor(1996488704);
                        this.f11565f.setColor(1996488704);
                        this.f11566g.setColor(1996488704);
                        nVar.c(this.f11560a, i12);
                        drawAll(canvas, drawPath, this.f11576q, nVar);
                        this.f11564e.setColor(-21965);
                        this.f11565f.setColor(-2067046);
                        this.f11568i.setColor(-2067046);
                        this.f11566g.setColor(-13391360);
                        int i14 = this.f11579t;
                        canvas.translate(-i14, -i14);
                        drawAll(canvas, drawPath, this.f11576q, nVar);
                        if (drawPath == 5) {
                            h(canvas, nVar);
                        }
                    }
                }
            }
            canvas.restore();
        }

        public void drawAll(Canvas canvas, int i10, int i11, n nVar) {
            if (i10 == 4) {
                b(canvas);
            }
            if (i10 == 2) {
                e(canvas);
            }
            if (i10 == 3) {
                c(canvas);
            }
            a(canvas);
            i(canvas, i10, i11, nVar);
        }

        public final void e(Canvas canvas) {
            float[] fArr = this.f11560a;
            canvas.drawLine(fArr[0], fArr[1], fArr[fArr.length - 2], fArr[fArr.length - 1], this.f11566g);
        }

        public final void f(Canvas canvas, float f10, float f11) {
            float[] fArr = this.f11560a;
            float f12 = fArr[0];
            float f13 = fArr[1];
            float f14 = fArr[fArr.length - 2];
            float f15 = fArr[fArr.length - 1];
            float fHypot = (float) Math.hypot(f12 - f14, f13 - f15);
            float f16 = f14 - f12;
            float f17 = f15 - f13;
            float f18 = (((f10 - f12) * f16) + ((f11 - f13) * f17)) / (fHypot * fHypot);
            float f19 = f12 + (f16 * f18);
            float f20 = f13 + (f18 * f17);
            Path path = new Path();
            path.moveTo(f10, f11);
            path.lineTo(f19, f20);
            float fHypot2 = (float) Math.hypot(f19 - f10, f20 - f11);
            String str = "" + (((int) ((fHypot2 * 100.0f) / fHypot)) / 100.0f);
            j(str, this.f11567h);
            canvas.drawTextOnPath(str, path, (fHypot2 / 2.0f) - (this.f11577r.width() / 2), -20.0f, this.f11567h);
            canvas.drawLine(f10, f11, f19, f20, this.f11566g);
        }

        public final void g(Canvas canvas, float f10, float f11, int i10, int i11) {
            String str = "" + (((int) (((double) (((f10 - (i10 / 2)) * 100.0f) / (MotionLayout.this.getWidth() - i10))) + 0.5d)) / 100.0f);
            j(str, this.f11567h);
            canvas.drawText(str, ((f10 / 2.0f) - (this.f11577r.width() / 2)) + 0.0f, f11 - 20.0f, this.f11567h);
            canvas.drawLine(f10, f11, Math.min(0.0f, 1.0f), f11, this.f11566g);
            String str2 = "" + (((int) (((double) (((f11 - (i11 / 2)) * 100.0f) / (MotionLayout.this.getHeight() - i11))) + 0.5d)) / 100.0f);
            j(str2, this.f11567h);
            canvas.drawText(str2, 5.0f + f10, 0.0f - ((f11 / 2.0f) - (this.f11577r.height() / 2)), this.f11567h);
            canvas.drawLine(f10, f11, f10, Math.max(0.0f, 1.0f), this.f11566g);
        }

        public final void h(Canvas canvas, n nVar) {
            this.f11563d.reset();
            for (int i10 = 0; i10 <= 50; i10++) {
                nVar.d(i10 / 50, this.f11569j, 0);
                Path path = this.f11563d;
                float[] fArr = this.f11569j;
                path.moveTo(fArr[0], fArr[1]);
                Path path2 = this.f11563d;
                float[] fArr2 = this.f11569j;
                path2.lineTo(fArr2[2], fArr2[3]);
                Path path3 = this.f11563d;
                float[] fArr3 = this.f11569j;
                path3.lineTo(fArr3[4], fArr3[5]);
                Path path4 = this.f11563d;
                float[] fArr4 = this.f11569j;
                path4.lineTo(fArr4[6], fArr4[7]);
                this.f11563d.close();
            }
            this.f11564e.setColor(1140850688);
            canvas.translate(2.0f, 2.0f);
            canvas.drawPath(this.f11563d, this.f11564e);
            canvas.translate(-2.0f, -2.0f);
            this.f11564e.setColor(y4.a.CATEGORY_MASK);
            canvas.drawPath(this.f11563d, this.f11564e);
        }

        public final void i(Canvas canvas, int i10, int i11, n nVar) {
            int width;
            int height;
            View view = nVar.f11739b;
            if (view != null) {
                width = view.getWidth();
                height = nVar.f11739b.getHeight();
            } else {
                width = 0;
                height = 0;
            }
            for (int i12 = 1; i12 < i11 - 1; i12++) {
                if (i10 != 4 || this.f11561b[i12 - 1] != 0) {
                    float[] fArr = this.f11562c;
                    int i13 = i12 * 2;
                    float f10 = fArr[i13];
                    float f11 = fArr[i13 + 1];
                    this.f11563d.reset();
                    this.f11563d.moveTo(f10, f11 + 10.0f);
                    this.f11563d.lineTo(f10 + 10.0f, f11);
                    this.f11563d.lineTo(f10, f11 - 10.0f);
                    this.f11563d.lineTo(f10 - 10.0f, f11);
                    this.f11563d.close();
                    int i14 = i12 - 1;
                    nVar.k(i14);
                    if (i10 == 4) {
                        int i15 = this.f11561b[i14];
                        if (i15 == 1) {
                            f(canvas, f10 - 0.0f, f11 - 0.0f);
                        } else if (i15 == 0) {
                            d(canvas, f10 - 0.0f, f11 - 0.0f);
                        } else if (i15 == 2) {
                            g(canvas, f10 - 0.0f, f11 - 0.0f, width, height);
                        }
                        canvas.drawPath(this.f11563d, this.f11568i);
                    }
                    if (i10 == 2) {
                        f(canvas, f10 - 0.0f, f11 - 0.0f);
                    }
                    if (i10 == 3) {
                        d(canvas, f10 - 0.0f, f11 - 0.0f);
                    }
                    if (i10 == 6) {
                        g(canvas, f10 - 0.0f, f11 - 0.0f, width, height);
                    }
                    canvas.drawPath(this.f11563d, this.f11568i);
                }
            }
            float[] fArr2 = this.f11560a;
            if (fArr2.length > 1) {
                canvas.drawCircle(fArr2[0], fArr2[1], 8.0f, this.f11565f);
                float[] fArr3 = this.f11560a;
                canvas.drawCircle(fArr3[fArr3.length - 2], fArr3[fArr3.length - 1], 8.0f, this.f11565f);
            }
        }

        public void j(String str, Paint paint) {
            paint.getTextBounds(str, 0, str.length(), this.f11577r);
        }
    }

    public class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public androidx.constraintlayout.core.widgets.d f11581a = new androidx.constraintlayout.core.widgets.d();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public androidx.constraintlayout.core.widgets.d f11582b = new androidx.constraintlayout.core.widgets.d();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public androidx.constraintlayout.widget.b f11583c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public androidx.constraintlayout.widget.b f11584d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f11585e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f11586f;

        public h() {
        }

        public final void a(int i10, int i11) {
            int optimizationLevel = MotionLayout.this.getOptimizationLevel();
            MotionLayout motionLayout = MotionLayout.this;
            if (motionLayout.f11508f == motionLayout.getStartState()) {
                MotionLayout motionLayout2 = MotionLayout.this;
                androidx.constraintlayout.core.widgets.d dVar = this.f11582b;
                androidx.constraintlayout.widget.b bVar = this.f11584d;
                motionLayout2.resolveSystem(dVar, optimizationLevel, (bVar == null || bVar.mRotate == 0) ? i10 : i11, (bVar == null || bVar.mRotate == 0) ? i11 : i10);
                androidx.constraintlayout.widget.b bVar2 = this.f11583c;
                if (bVar2 != null) {
                    MotionLayout motionLayout3 = MotionLayout.this;
                    androidx.constraintlayout.core.widgets.d dVar2 = this.f11581a;
                    int i12 = bVar2.mRotate;
                    int i13 = i12 == 0 ? i10 : i11;
                    if (i12 == 0) {
                        i10 = i11;
                    }
                    motionLayout3.resolveSystem(dVar2, optimizationLevel, i13, i10);
                    return;
                }
                return;
            }
            androidx.constraintlayout.widget.b bVar3 = this.f11583c;
            if (bVar3 != null) {
                MotionLayout motionLayout4 = MotionLayout.this;
                androidx.constraintlayout.core.widgets.d dVar3 = this.f11581a;
                int i14 = bVar3.mRotate;
                motionLayout4.resolveSystem(dVar3, optimizationLevel, i14 == 0 ? i10 : i11, i14 == 0 ? i11 : i10);
            }
            MotionLayout motionLayout5 = MotionLayout.this;
            androidx.constraintlayout.core.widgets.d dVar4 = this.f11582b;
            androidx.constraintlayout.widget.b bVar4 = this.f11584d;
            int i15 = (bVar4 == null || bVar4.mRotate == 0) ? i10 : i11;
            if (bVar4 == null || bVar4.mRotate == 0) {
                i10 = i11;
            }
            motionLayout5.resolveSystem(dVar4, optimizationLevel, i15, i10);
        }

        public void b(androidx.constraintlayout.core.widgets.d dVar, androidx.constraintlayout.core.widgets.d dVar2) {
            ArrayList<ConstraintWidget> children = dVar.getChildren();
            HashMap<ConstraintWidget, ConstraintWidget> map = new HashMap<>();
            map.put(dVar, dVar2);
            dVar2.getChildren().clear();
            dVar2.copy(dVar, map);
            for (ConstraintWidget constraintWidget : children) {
                ConstraintWidget aVar = constraintWidget instanceof androidx.constraintlayout.core.widgets.a ? new androidx.constraintlayout.core.widgets.a() : constraintWidget instanceof androidx.constraintlayout.core.widgets.f ? new androidx.constraintlayout.core.widgets.f() : constraintWidget instanceof androidx.constraintlayout.core.widgets.e ? new androidx.constraintlayout.core.widgets.e() : constraintWidget instanceof androidx.constraintlayout.core.widgets.j ? new androidx.constraintlayout.core.widgets.j() : constraintWidget instanceof androidx.constraintlayout.core.widgets.g ? new androidx.constraintlayout.core.widgets.h() : new ConstraintWidget();
                dVar2.add(aVar);
                map.put(constraintWidget, aVar);
            }
            for (ConstraintWidget constraintWidget2 : children) {
                map.get(constraintWidget2).copy(constraintWidget2, map);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x00df  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x0133 A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void build() {
            /*
                Method dump skipped, instruction units count: 341
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.h.build():void");
        }

        public ConstraintWidget c(androidx.constraintlayout.core.widgets.d dVar, View view) {
            if (dVar.getCompanionWidget() == view) {
                return dVar;
            }
            ArrayList<ConstraintWidget> children = dVar.getChildren();
            int size = children.size();
            for (int i10 = 0; i10 < size; i10++) {
                ConstraintWidget constraintWidget = children.get(i10);
                if (constraintWidget.getCompanionWidget() == view) {
                    return constraintWidget;
                }
            }
            return null;
        }

        public void d(androidx.constraintlayout.core.widgets.d dVar, androidx.constraintlayout.widget.b bVar, androidx.constraintlayout.widget.b bVar2) {
            this.f11583c = bVar;
            this.f11584d = bVar2;
            this.f11581a = new androidx.constraintlayout.core.widgets.d();
            this.f11582b = new androidx.constraintlayout.core.widgets.d();
            this.f11581a.setMeasurer(((ConstraintLayout) MotionLayout.this).mLayoutWidget.getMeasurer());
            this.f11582b.setMeasurer(((ConstraintLayout) MotionLayout.this).mLayoutWidget.getMeasurer());
            this.f11581a.removeAllChildren();
            this.f11582b.removeAllChildren();
            b(((ConstraintLayout) MotionLayout.this).mLayoutWidget, this.f11581a);
            b(((ConstraintLayout) MotionLayout.this).mLayoutWidget, this.f11582b);
            if (MotionLayout.this.f11526o > 0.5d) {
                if (bVar != null) {
                    e(this.f11581a, bVar);
                }
                e(this.f11582b, bVar2);
            } else {
                e(this.f11582b, bVar2);
                if (bVar != null) {
                    e(this.f11581a, bVar);
                }
            }
            this.f11581a.setRtl(MotionLayout.this.isRtl());
            this.f11581a.updateHierarchy();
            this.f11582b.setRtl(MotionLayout.this.isRtl());
            this.f11582b.updateHierarchy();
            ViewGroup.LayoutParams layoutParams = MotionLayout.this.getLayoutParams();
            if (layoutParams != null) {
                if (layoutParams.width == -2) {
                    androidx.constraintlayout.core.widgets.d dVar2 = this.f11581a;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    dVar2.setHorizontalDimensionBehaviour(dimensionBehaviour);
                    this.f11582b.setHorizontalDimensionBehaviour(dimensionBehaviour);
                }
                if (layoutParams.height == -2) {
                    androidx.constraintlayout.core.widgets.d dVar3 = this.f11581a;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    dVar3.setVerticalDimensionBehaviour(dimensionBehaviour2);
                    this.f11582b.setVerticalDimensionBehaviour(dimensionBehaviour2);
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void e(androidx.constraintlayout.core.widgets.d dVar, androidx.constraintlayout.widget.b bVar) {
            SparseArray<ConstraintWidget> sparseArray = new SparseArray<>();
            Constraints.a aVar = new Constraints.a(-2, -2);
            sparseArray.clear();
            sparseArray.put(0, dVar);
            sparseArray.put(MotionLayout.this.getId(), dVar);
            if (bVar != null && bVar.mRotate != 0) {
                MotionLayout motionLayout = MotionLayout.this;
                motionLayout.resolveSystem(this.f11582b, motionLayout.getOptimizationLevel(), View.MeasureSpec.makeMeasureSpec(MotionLayout.this.getHeight(), 1073741824), View.MeasureSpec.makeMeasureSpec(MotionLayout.this.getWidth(), 1073741824));
            }
            for (ConstraintWidget constraintWidget : dVar.getChildren()) {
                sparseArray.put(((View) constraintWidget.getCompanionWidget()).getId(), constraintWidget);
            }
            for (ConstraintWidget constraintWidget2 : dVar.getChildren()) {
                View view = (View) constraintWidget2.getCompanionWidget();
                bVar.applyToLayoutParams(view.getId(), aVar);
                constraintWidget2.setWidth(bVar.getWidth(view.getId()));
                constraintWidget2.setHeight(bVar.getHeight(view.getId()));
                if (view instanceof ConstraintHelper) {
                    bVar.applyToHelper((ConstraintHelper) view, constraintWidget2, aVar, sparseArray);
                    if (view instanceof Barrier) {
                        ((Barrier) view).validateParams();
                    }
                }
                aVar.resolveLayoutDirection(MotionLayout.this.getLayoutDirection());
                MotionLayout.this.applyConstraintsFromLayoutParams(false, view, constraintWidget2, aVar, sparseArray);
                if (bVar.getVisibilityMode(view.getId()) == 1) {
                    constraintWidget2.setVisibility(view.getVisibility());
                } else {
                    constraintWidget2.setVisibility(bVar.getVisibility(view.getId()));
                }
            }
            for (ConstraintWidget constraintWidget3 : dVar.getChildren()) {
                if (constraintWidget3 instanceof androidx.constraintlayout.core.widgets.k) {
                    ConstraintHelper constraintHelper = (ConstraintHelper) constraintWidget3.getCompanionWidget();
                    androidx.constraintlayout.core.widgets.g gVar = (androidx.constraintlayout.core.widgets.g) constraintWidget3;
                    constraintHelper.updatePreLayout(dVar, gVar, sparseArray);
                    ((androidx.constraintlayout.core.widgets.k) gVar).captureWidgets();
                }
            }
        }

        public boolean isNotConfiguredWith(int i10, int i11) {
            return (i10 == this.f11585e && i11 == this.f11586f) ? false : true;
        }

        public void measure(int i10, int i11) {
            int mode = View.MeasureSpec.getMode(i10);
            int mode2 = View.MeasureSpec.getMode(i11);
            MotionLayout motionLayout = MotionLayout.this;
            motionLayout.f11509f0 = mode;
            motionLayout.f11511g0 = mode2;
            motionLayout.getOptimizationLevel();
            a(i10, i11);
            if (!(MotionLayout.this.getParent() instanceof MotionLayout) || mode != 1073741824 || mode2 != 1073741824) {
                a(i10, i11);
                MotionLayout.this.f11501b0 = this.f11581a.getWidth();
                MotionLayout.this.f11503c0 = this.f11581a.getHeight();
                MotionLayout.this.f11505d0 = this.f11582b.getWidth();
                MotionLayout.this.f11507e0 = this.f11582b.getHeight();
                MotionLayout motionLayout2 = MotionLayout.this;
                motionLayout2.mMeasureDuringTransition = (motionLayout2.f11501b0 == motionLayout2.f11505d0 && motionLayout2.f11503c0 == motionLayout2.f11507e0) ? false : true;
            }
            MotionLayout motionLayout3 = MotionLayout.this;
            int i12 = motionLayout3.f11501b0;
            int i13 = motionLayout3.f11503c0;
            int i14 = motionLayout3.f11509f0;
            if (i14 == Integer.MIN_VALUE || i14 == 0) {
                i12 = (int) (i12 + (motionLayout3.f11513h0 * (motionLayout3.f11505d0 - i12)));
            }
            int i15 = i12;
            int i16 = motionLayout3.f11511g0;
            if (i16 == Integer.MIN_VALUE || i16 == 0) {
                i13 = (int) (i13 + (motionLayout3.f11513h0 * (motionLayout3.f11507e0 - i13)));
            }
            MotionLayout.this.resolveMeasuredDimension(i10, i11, i15, i13, this.f11581a.isWidthMeasuredTooSmall() || this.f11582b.isWidthMeasuredTooSmall(), this.f11581a.isHeightMeasuredTooSmall() || this.f11582b.isHeightMeasuredTooSmall());
        }

        public void reEvaluateState() {
            measure(MotionLayout.this.f11512h, MotionLayout.this.f11514i);
            MotionLayout.this.X();
        }

        public void setMeasuredId(int i10, int i11) {
            this.f11585e = i10;
            this.f11586f = i11;
        }
    }

    public interface i {
        void addMovement(MotionEvent motionEvent);

        void clear();

        void computeCurrentVelocity(int i10);

        void computeCurrentVelocity(int i10, float f10);

        float getXVelocity();

        float getXVelocity(int i10);

        float getYVelocity();

        float getYVelocity(int i10);

        void recycle();
    }

    public class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f11590a = Float.NaN;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f11591b = Float.NaN;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f11592c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f11593d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f11594e = "motion.progress";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f11595f = "motion.velocity";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final String f11596g = "motion.StartState";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final String f11597h = "motion.EndState";

        public k() {
        }

        public void a() {
            int i10 = this.f11592c;
            if (i10 != -1 || this.f11593d != -1) {
                if (i10 == -1) {
                    MotionLayout.this.transitionToState(this.f11593d);
                } else {
                    int i11 = this.f11593d;
                    if (i11 == -1) {
                        MotionLayout.this.setState(i10, -1, -1);
                    } else {
                        MotionLayout.this.setTransition(i10, i11);
                    }
                }
                MotionLayout.this.setState(TransitionState.SETUP);
            }
            if (Float.isNaN(this.f11591b)) {
                if (Float.isNaN(this.f11590a)) {
                    return;
                }
                MotionLayout.this.setProgress(this.f11590a);
            } else {
                MotionLayout.this.setProgress(this.f11590a, this.f11591b);
                this.f11590a = Float.NaN;
                this.f11591b = Float.NaN;
                this.f11592c = -1;
                this.f11593d = -1;
            }
        }

        public Bundle getTransitionState() {
            Bundle bundle = new Bundle();
            bundle.putFloat("motion.progress", this.f11590a);
            bundle.putFloat("motion.velocity", this.f11591b);
            bundle.putInt("motion.StartState", this.f11592c);
            bundle.putInt("motion.EndState", this.f11593d);
            return bundle;
        }

        public void recordState() {
            this.f11593d = MotionLayout.this.f11510g;
            this.f11592c = MotionLayout.this.f11506e;
            this.f11591b = MotionLayout.this.getVelocity();
            this.f11590a = MotionLayout.this.getProgress();
        }

        public void setEndState(int i10) {
            this.f11593d = i10;
        }

        public void setProgress(float f10) {
            this.f11590a = f10;
        }

        public void setStartState(int i10) {
            this.f11592c = i10;
        }

        public void setTransitionState(Bundle bundle) {
            this.f11590a = bundle.getFloat("motion.progress");
            this.f11591b = bundle.getFloat("motion.velocity");
            this.f11592c = bundle.getInt("motion.StartState");
            this.f11593d = bundle.getInt("motion.EndState");
        }

        public void setVelocity(float f10) {
            this.f11591b = f10;
        }
    }

    public interface l {
        void onTransitionChange(MotionLayout motionLayout, int i10, int i11, float f10);

        void onTransitionCompleted(MotionLayout motionLayout, int i10);

        void onTransitionStarted(MotionLayout motionLayout, int i10, int i11);

        void onTransitionTrigger(MotionLayout motionLayout, int i10, boolean z10, float f10);
    }

    public MotionLayout(@NonNull Context context) {
        super(context);
        this.f11502c = null;
        this.f11504d = 0.0f;
        this.f11506e = -1;
        this.f11508f = -1;
        this.f11510g = -1;
        this.f11512h = 0;
        this.f11514i = 0;
        this.f11516j = true;
        this.f11518k = new HashMap();
        this.f11520l = 0L;
        this.f11522m = 1.0f;
        this.f11524n = 0.0f;
        this.f11526o = 0.0f;
        this.f11530q = 0.0f;
        this.f11534s = false;
        this.f11536t = false;
        this.f11544x = 0;
        this.f11548z = false;
        this.A = new androidx.constraintlayout.motion.utils.b();
        this.f11494B = new f();
        this.f11495D = true;
        this.I = false;
        this.N = false;
        this.O = null;
        this.P = null;
        this.Q = null;
        this.R = null;
        this.S = 0;
        this.T = -1L;
        this.U = 0.0f;
        this.V = 0;
        this.W = 0.0f;
        this.f11499a0 = false;
        this.mMeasureDuringTransition = false;
        this.f11515i0 = new androidx.constraintlayout.core.motion.utils.f();
        this.f11517j0 = false;
        this.f11521l0 = null;
        this.f11523m0 = null;
        this.f11525n0 = 0;
        this.f11527o0 = false;
        this.f11529p0 = 0;
        this.f11531q0 = new HashMap();
        this.f11539u0 = new Rect();
        this.f11541v0 = false;
        this.f11543w0 = TransitionState.UNDEFINED;
        this.f11545x0 = new h();
        this.f11547y0 = false;
        this.f11549z0 = new RectF();
        this.A0 = null;
        this.B0 = null;
        this.C0 = new ArrayList();
        T(null);
    }

    public static boolean Z(float f10, float f11, float f12) {
        if (f10 > 0.0f) {
            float f13 = f10 / f12;
            return f11 + ((f10 * f13) - (((f12 * f13) * f13) / 2.0f)) > 1.0f;
        }
        float f14 = (-f10) / f12;
        return f11 + ((f10 * f14) + (((f12 * f14) * f14) / 2.0f)) < 0.0f;
    }

    public void E(float f10) {
        if (this.f11498a == null) {
            return;
        }
        float f11 = this.f11526o;
        float f12 = this.f11524n;
        if (f11 != f12 && this.f11532r) {
            this.f11526o = f12;
        }
        float f13 = this.f11526o;
        if (f13 == f10) {
            return;
        }
        this.f11548z = false;
        this.f11530q = f10;
        this.f11522m = r0.getDuration() / 1000.0f;
        setProgress(this.f11530q);
        this.f11500b = null;
        this.f11502c = this.f11498a.getInterpolator();
        this.f11532r = false;
        this.f11520l = getNanoTime();
        this.f11534s = true;
        this.f11524n = f13;
        this.f11526o = f13;
        invalidate();
    }

    public final boolean F(View view, MotionEvent motionEvent, float f10, float f11) {
        Matrix matrix = view.getMatrix();
        if (matrix.isIdentity()) {
            motionEvent.offsetLocation(f10, f11);
            boolean zOnTouchEvent = view.onTouchEvent(motionEvent);
            motionEvent.offsetLocation(-f10, -f11);
            return zOnTouchEvent;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(f10, f11);
        if (this.B0 == null) {
            this.B0 = new Matrix();
        }
        matrix.invert(this.B0);
        motionEventObtain.transform(this.B0);
        boolean zOnTouchEvent2 = view.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
        return zOnTouchEvent2;
    }

    public final void G() {
        r rVar = this.f11498a;
        if (rVar == null) {
            Log.e("MotionLayout", "CHECK: motion scene not set! set \"app:layoutDescription=\"@xml/file\"");
            return;
        }
        int iX = rVar.x();
        r rVar2 = this.f11498a;
        H(iX, rVar2.h(rVar2.x()));
        SparseIntArray sparseIntArray = new SparseIntArray();
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        for (r.b bVar : this.f11498a.getDefinedTransitions()) {
            r.b bVar2 = this.f11498a.f11787c;
            I(bVar);
            int startConstraintSetId = bVar.getStartConstraintSetId();
            int endConstraintSetId = bVar.getEndConstraintSetId();
            String name = androidx.constraintlayout.motion.widget.b.getName(getContext(), startConstraintSetId);
            String name2 = androidx.constraintlayout.motion.widget.b.getName(getContext(), endConstraintSetId);
            if (sparseIntArray.get(startConstraintSetId) == endConstraintSetId) {
                Log.e("MotionLayout", "CHECK: two transitions with the same start and end " + name + "->" + name2);
            }
            if (sparseIntArray2.get(endConstraintSetId) == startConstraintSetId) {
                Log.e("MotionLayout", "CHECK: you can't have reverse transitions" + name + "->" + name2);
            }
            sparseIntArray.put(startConstraintSetId, endConstraintSetId);
            sparseIntArray2.put(endConstraintSetId, startConstraintSetId);
            if (this.f11498a.h(startConstraintSetId) == null) {
                Log.e("MotionLayout", " no such constraintSetStart " + name);
            }
            if (this.f11498a.h(endConstraintSetId) == null) {
                Log.e("MotionLayout", " no such constraintSetEnd " + name);
            }
        }
    }

    public final void H(int i10, androidx.constraintlayout.widget.b bVar) {
        String name = androidx.constraintlayout.motion.widget.b.getName(getContext(), i10);
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            int id2 = childAt.getId();
            if (id2 == -1) {
                Log.w("MotionLayout", "CHECK: " + name + " ALL VIEWS SHOULD HAVE ID's " + childAt.getClass().getName() + " does not!");
            }
            if (bVar.getConstraint(id2) == null) {
                Log.w("MotionLayout", "CHECK: " + name + " NO CONSTRAINTS for " + androidx.constraintlayout.motion.widget.b.getName(childAt));
            }
        }
        int[] knownIds = bVar.getKnownIds();
        for (int i12 = 0; i12 < knownIds.length; i12++) {
            int i13 = knownIds[i12];
            String name2 = androidx.constraintlayout.motion.widget.b.getName(getContext(), i13);
            if (findViewById(knownIds[i12]) == null) {
                Log.w("MotionLayout", "CHECK: " + name + " NO View matches id " + name2);
            }
            if (bVar.getHeight(i13) == -1) {
                Log.w("MotionLayout", "CHECK: " + name + "(" + name2 + ") no LAYOUT_HEIGHT");
            }
            if (bVar.getWidth(i13) == -1) {
                Log.w("MotionLayout", "CHECK: " + name + "(" + name2 + ") no LAYOUT_HEIGHT");
            }
        }
    }

    public final void I(r.b bVar) {
        if (bVar.getStartConstraintSetId() == bVar.getEndConstraintSetId()) {
            Log.e("MotionLayout", "CHECK: start and end constraint set should not be the same!");
        }
    }

    public final void J() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            n nVar = (n) this.f11518k.get(childAt);
            if (nVar != null) {
                nVar.x(childAt);
            }
        }
    }

    public void K(boolean z10) {
        r rVar = this.f11498a;
        if (rVar == null) {
            return;
        }
        rVar.disableAutoTransition(z10);
    }

    public void L(boolean z10) {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            n nVar = (n) this.f11518k.get(getChildAt(i10));
            if (nVar != null) {
                nVar.f(z10);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e2 A[PHI: r3
      0x00e2: PHI (r3v50 float) = (r3v49 float), (r3v51 float), (r3v51 float) binds: [B:47:0x00ae, B:58:0x00d6, B:60:0x00da] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0171  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void M(boolean r21) {
        /*
            Method dump skipped, instruction units count: 617
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.M(boolean):void");
    }

    public final void N() {
        boolean z10;
        float fSignum = Math.signum(this.f11530q - this.f11526o);
        long nanoTime = getNanoTime();
        Interpolator interpolator = this.f11500b;
        float interpolation = this.f11526o + (!(interpolator instanceof androidx.constraintlayout.motion.utils.b) ? (((nanoTime - this.f11528p) * fSignum) * 1.0E-9f) / this.f11522m : 0.0f);
        if (this.f11532r) {
            interpolation = this.f11530q;
        }
        if ((fSignum <= 0.0f || interpolation < this.f11530q) && (fSignum > 0.0f || interpolation > this.f11530q)) {
            z10 = false;
        } else {
            interpolation = this.f11530q;
            z10 = true;
        }
        if (interpolator != null && !z10) {
            interpolation = this.f11548z ? interpolator.getInterpolation((nanoTime - this.f11520l) * 1.0E-9f) : interpolator.getInterpolation(interpolation);
        }
        if ((fSignum > 0.0f && interpolation >= this.f11530q) || (fSignum <= 0.0f && interpolation <= this.f11530q)) {
            interpolation = this.f11530q;
        }
        this.f11513h0 = interpolation;
        int childCount = getChildCount();
        long nanoTime2 = getNanoTime();
        Interpolator interpolator2 = this.f11502c;
        if (interpolator2 != null) {
            interpolation = interpolator2.getInterpolation(interpolation);
        }
        float f10 = interpolation;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            n nVar = (n) this.f11518k.get(childAt);
            if (nVar != null) {
                nVar.r(childAt, f10, nanoTime2, this.f11515i0);
            }
        }
        if (this.mMeasureDuringTransition) {
            requestLayout();
        }
    }

    public final void O() {
        CopyOnWriteArrayList copyOnWriteArrayList;
        if ((this.f11538u == null && ((copyOnWriteArrayList = this.R) == null || copyOnWriteArrayList.isEmpty())) || this.W == this.f11524n) {
            return;
        }
        if (this.V != -1) {
            l lVar = this.f11538u;
            if (lVar != null) {
                lVar.onTransitionStarted(this, this.f11506e, this.f11510g);
            }
            CopyOnWriteArrayList copyOnWriteArrayList2 = this.R;
            if (copyOnWriteArrayList2 != null) {
                Iterator it = copyOnWriteArrayList2.iterator();
                while (it.hasNext()) {
                    ((l) it.next()).onTransitionStarted(this, this.f11506e, this.f11510g);
                }
            }
            this.f11499a0 = true;
        }
        this.V = -1;
        float f10 = this.f11524n;
        this.W = f10;
        l lVar2 = this.f11538u;
        if (lVar2 != null) {
            lVar2.onTransitionChange(this, this.f11506e, this.f11510g, f10);
        }
        CopyOnWriteArrayList copyOnWriteArrayList3 = this.R;
        if (copyOnWriteArrayList3 != null) {
            Iterator it2 = copyOnWriteArrayList3.iterator();
            while (it2.hasNext()) {
                ((l) it2.next()).onTransitionChange(this, this.f11506e, this.f11510g, this.f11524n);
            }
        }
        this.f11499a0 = true;
    }

    public void P(int i10, float f10, float f11, float f12, float[] fArr) {
        String resourceName;
        HashMap map = this.f11518k;
        View viewById = getViewById(i10);
        n nVar = (n) map.get(viewById);
        if (nVar != null) {
            nVar.i(f10, f11, f12, fArr);
            float y10 = viewById.getY();
            this.f11540v = f10;
            this.f11542w = y10;
            return;
        }
        if (viewById == null) {
            resourceName = "" + i10;
        } else {
            resourceName = viewById.getContext().getResources().getResourceName(i10);
        }
        Log.w("MotionLayout", "WARNING could not find view id " + resourceName);
    }

    public String Q(int i10) {
        r rVar = this.f11498a;
        if (rVar == null) {
            return null;
        }
        return rVar.lookUpConstraintName(i10);
    }

    public n R(int i10) {
        return (n) this.f11518k.get(findViewById(i10));
    }

    public final boolean S(float f10, float f11, View view, MotionEvent motionEvent) {
        boolean z10;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                if (S((r3.getLeft() + f10) - view.getScrollX(), (r3.getTop() + f11) - view.getScrollY(), viewGroup.getChildAt(childCount), motionEvent)) {
                    z10 = true;
                    break;
                }
            }
            z10 = false;
        } else {
            z10 = false;
        }
        if (!z10) {
            this.f11549z0.set(f10, f11, (view.getRight() + f10) - view.getLeft(), (view.getBottom() + f11) - view.getTop());
            if ((motionEvent.getAction() != 0 || this.f11549z0.contains(motionEvent.getX(), motionEvent.getY())) && F(view, motionEvent, -f10, -f11)) {
                return true;
            }
        }
        return z10;
    }

    public final void T(AttributeSet attributeSet) {
        r rVar;
        IS_IN_EDIT_MODE = isInEditMode();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.MotionLayout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            boolean z10 = true;
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == R$styleable.MotionLayout_layoutDescription) {
                    this.f11498a = new r(getContext(), this, typedArrayObtainStyledAttributes.getResourceId(index, -1));
                } else if (index == R$styleable.MotionLayout_currentState) {
                    this.f11508f = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                } else if (index == R$styleable.MotionLayout_motionProgress) {
                    this.f11530q = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
                    this.f11534s = true;
                } else if (index == R$styleable.MotionLayout_applyMotionScene) {
                    z10 = typedArrayObtainStyledAttributes.getBoolean(index, z10);
                } else if (index == R$styleable.MotionLayout_showPaths) {
                    if (this.f11544x == 0) {
                        this.f11544x = typedArrayObtainStyledAttributes.getBoolean(index, false) ? 2 : 0;
                    }
                } else if (index == R$styleable.MotionLayout_motionDebug) {
                    this.f11544x = typedArrayObtainStyledAttributes.getInt(index, 0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            if (this.f11498a == null) {
                Log.e("MotionLayout", "WARNING NO app:layoutDescription tag");
            }
            if (!z10) {
                this.f11498a = null;
            }
        }
        if (this.f11544x != 0) {
            G();
        }
        if (this.f11508f != -1 || (rVar = this.f11498a) == null) {
            return;
        }
        this.f11508f = rVar.x();
        this.f11506e = this.f11498a.x();
        this.f11510g = this.f11498a.j();
    }

    public int U(String str) {
        r rVar = this.f11498a;
        if (rVar == null) {
            return 0;
        }
        return rVar.lookUpConstraintId(str);
    }

    public void V() {
        r rVar = this.f11498a;
        if (rVar == null) {
            return;
        }
        if (rVar.f(this, this.f11508f)) {
            requestLayout();
            return;
        }
        int i10 = this.f11508f;
        if (i10 != -1) {
            this.f11498a.addOnClickListeners(this, i10);
        }
        if (this.f11498a.N()) {
            this.f11498a.M();
        }
    }

    public final void W() {
        CopyOnWriteArrayList copyOnWriteArrayList;
        if (this.f11538u == null && ((copyOnWriteArrayList = this.R) == null || copyOnWriteArrayList.isEmpty())) {
            return;
        }
        this.f11499a0 = false;
        for (Integer num : this.C0) {
            l lVar = this.f11538u;
            if (lVar != null) {
                lVar.onTransitionCompleted(this, num.intValue());
            }
            CopyOnWriteArrayList copyOnWriteArrayList2 = this.R;
            if (copyOnWriteArrayList2 != null) {
                Iterator it = copyOnWriteArrayList2.iterator();
                while (it.hasNext()) {
                    ((l) it.next()).onTransitionCompleted(this, num.intValue());
                }
            }
        }
        this.C0.clear();
    }

    public final void X() {
        int childCount = getChildCount();
        this.f11545x0.build();
        this.f11534s = true;
        SparseArray sparseArray = new SparseArray();
        int i10 = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            sparseArray.put(childAt.getId(), (n) this.f11518k.get(childAt));
        }
        int width = getWidth();
        int height = getHeight();
        int iGatPathMotionArc = this.f11498a.gatPathMotionArc();
        if (iGatPathMotionArc != -1) {
            for (int i12 = 0; i12 < childCount; i12++) {
                n nVar = (n) this.f11518k.get(getChildAt(i12));
                if (nVar != null) {
                    nVar.setPathMotionArc(iGatPathMotionArc);
                }
            }
        }
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        int[] iArr = new int[this.f11518k.size()];
        int i13 = 0;
        for (int i14 = 0; i14 < childCount; i14++) {
            n nVar2 = (n) this.f11518k.get(getChildAt(i14));
            if (nVar2.getAnimateRelativeTo() != -1) {
                sparseBooleanArray.put(nVar2.getAnimateRelativeTo(), true);
                iArr[i13] = nVar2.getAnimateRelativeTo();
                i13++;
            }
        }
        if (this.Q != null) {
            for (int i15 = 0; i15 < i13; i15++) {
                n nVar3 = (n) this.f11518k.get(findViewById(iArr[i15]));
                if (nVar3 != null) {
                    this.f11498a.getKeyFrames(nVar3);
                }
            }
            Iterator it = this.Q.iterator();
            while (it.hasNext()) {
                ((MotionHelper) it.next()).onPreSetup(this, this.f11518k);
            }
            for (int i16 = 0; i16 < i13; i16++) {
                n nVar4 = (n) this.f11518k.get(findViewById(iArr[i16]));
                if (nVar4 != null) {
                    nVar4.setup(width, height, this.f11522m, getNanoTime());
                }
            }
        } else {
            for (int i17 = 0; i17 < i13; i17++) {
                n nVar5 = (n) this.f11518k.get(findViewById(iArr[i17]));
                if (nVar5 != null) {
                    this.f11498a.getKeyFrames(nVar5);
                    nVar5.setup(width, height, this.f11522m, getNanoTime());
                }
            }
        }
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt2 = getChildAt(i18);
            n nVar6 = (n) this.f11518k.get(childAt2);
            if (!sparseBooleanArray.get(childAt2.getId()) && nVar6 != null) {
                this.f11498a.getKeyFrames(nVar6);
                nVar6.setup(width, height, this.f11522m, getNanoTime());
            }
        }
        float staggered = this.f11498a.getStaggered();
        if (staggered != 0.0f) {
            boolean z10 = ((double) staggered) < androidx.camera.video.b.AUDIO_AMPLITUDE_NONE;
            float fAbs = Math.abs(staggered);
            float fMax = -3.4028235E38f;
            float fMin = Float.MAX_VALUE;
            float fMax2 = -3.4028235E38f;
            float fMin2 = Float.MAX_VALUE;
            for (int i19 = 0; i19 < childCount; i19++) {
                n nVar7 = (n) this.f11518k.get(getChildAt(i19));
                if (!Float.isNaN(nVar7.f11750m)) {
                    for (int i20 = 0; i20 < childCount; i20++) {
                        n nVar8 = (n) this.f11518k.get(getChildAt(i20));
                        if (!Float.isNaN(nVar8.f11750m)) {
                            fMin = Math.min(fMin, nVar8.f11750m);
                            fMax = Math.max(fMax, nVar8.f11750m);
                        }
                    }
                    while (i10 < childCount) {
                        n nVar9 = (n) this.f11518k.get(getChildAt(i10));
                        if (!Float.isNaN(nVar9.f11750m)) {
                            nVar9.f11752o = 1.0f / (1.0f - fAbs);
                            if (z10) {
                                nVar9.f11751n = fAbs - (((fMax - nVar9.f11750m) / (fMax - fMin)) * fAbs);
                            } else {
                                nVar9.f11751n = fAbs - (((nVar9.f11750m - fMin) * fAbs) / (fMax - fMin));
                            }
                        }
                        i10++;
                    }
                    return;
                }
                float finalX = nVar7.getFinalX();
                float finalY = nVar7.getFinalY();
                float f10 = z10 ? finalY - finalX : finalY + finalX;
                fMin2 = Math.min(fMin2, f10);
                fMax2 = Math.max(fMax2, f10);
            }
            while (i10 < childCount) {
                n nVar10 = (n) this.f11518k.get(getChildAt(i10));
                float finalX2 = nVar10.getFinalX();
                float finalY2 = nVar10.getFinalY();
                float f11 = z10 ? finalY2 - finalX2 : finalY2 + finalX2;
                nVar10.f11752o = 1.0f / (1.0f - fAbs);
                nVar10.f11751n = fAbs - (((f11 - fMin2) * fAbs) / (fMax2 - fMin2));
                i10++;
            }
        }
    }

    public final Rect Y(ConstraintWidget constraintWidget) {
        this.f11539u0.top = constraintWidget.getY();
        this.f11539u0.left = constraintWidget.getX();
        Rect rect = this.f11539u0;
        int width = constraintWidget.getWidth();
        Rect rect2 = this.f11539u0;
        rect.right = width + rect2.left;
        int height = constraintWidget.getHeight();
        Rect rect3 = this.f11539u0;
        rect2.bottom = height + rect3.top;
        return rect3;
    }

    public void addTransitionListener(l lVar) {
        if (this.R == null) {
            this.R = new CopyOnWriteArrayList();
        }
        this.R.add(lVar);
    }

    public boolean applyViewTransition(int i10, n nVar) {
        r rVar = this.f11498a;
        if (rVar != null) {
            return rVar.applyViewTransition(i10, nVar);
        }
        return false;
    }

    public androidx.constraintlayout.widget.b cloneConstraintSet(int i10) {
        r rVar = this.f11498a;
        if (rVar == null) {
            return null;
        }
        androidx.constraintlayout.widget.b bVarH = rVar.h(i10);
        androidx.constraintlayout.widget.b bVar = new androidx.constraintlayout.widget.b();
        bVar.clone(bVarH);
        return bVar;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        x xVar;
        ArrayList arrayList = this.Q;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((MotionHelper) it.next()).onPreDraw(canvas);
            }
        }
        M(false);
        r rVar = this.f11498a;
        if (rVar != null && (xVar = rVar.f11803s) != null) {
            xVar.c();
        }
        super.dispatchDraw(canvas);
        if (this.f11498a == null) {
            return;
        }
        if ((this.f11544x & 1) == 1 && !isInEditMode()) {
            this.S++;
            long nanoTime = getNanoTime();
            long j10 = this.T;
            if (j10 != -1) {
                if (nanoTime - j10 > 200000000) {
                    this.U = ((int) ((this.S / (r5 * 1.0E-9f)) * 100.0f)) / 100.0f;
                    this.S = 0;
                    this.T = nanoTime;
                }
            } else {
                this.T = nanoTime;
            }
            Paint paint = new Paint();
            paint.setTextSize(42.0f);
            String str = this.U + " fps " + androidx.constraintlayout.motion.widget.b.getState(this, this.f11506e) + " -> ";
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append(androidx.constraintlayout.motion.widget.b.getState(this, this.f11510g));
            sb2.append(" (progress: ");
            sb2.append(((int) (getProgress() * 1000.0f)) / 10.0f);
            sb2.append(" ) state=");
            int i10 = this.f11508f;
            sb2.append(i10 == -1 ? ConnectionMethod.UNDEFINED : androidx.constraintlayout.motion.widget.b.getState(this, i10));
            String string = sb2.toString();
            paint.setColor(-16777216);
            canvas.drawText(string, 11.0f, getHeight() - 29, paint);
            paint.setColor(-7864184);
            canvas.drawText(string, 10.0f, getHeight() - 30, paint);
        }
        if (this.f11544x > 1) {
            if (this.f11546y == null) {
                this.f11546y = new g();
            }
            this.f11546y.draw(canvas, this.f11518k, this.f11498a.getDuration(), this.f11544x);
        }
        ArrayList arrayList2 = this.Q;
        if (arrayList2 != null) {
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                ((MotionHelper) it2.next()).onPostDraw(canvas);
            }
        }
    }

    public void enableTransition(int i10, boolean z10) {
        r.b transition = getTransition(i10);
        if (z10) {
            transition.setEnabled(true);
            return;
        }
        r rVar = this.f11498a;
        if (transition == rVar.f11787c) {
            Iterator<r.b> it = rVar.getTransitionsWithState(this.f11508f).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                r.b next = it.next();
                if (next.isEnabled()) {
                    this.f11498a.f11787c = next;
                    break;
                }
            }
        }
        transition.setEnabled(false);
    }

    public void enableViewTransition(int i10, boolean z10) {
        r rVar = this.f11498a;
        if (rVar != null) {
            rVar.enableViewTransition(i10, z10);
        }
    }

    public void fireTransitionCompleted() {
        int iIntValue;
        CopyOnWriteArrayList copyOnWriteArrayList;
        if ((this.f11538u != null || ((copyOnWriteArrayList = this.R) != null && !copyOnWriteArrayList.isEmpty())) && this.V == -1) {
            this.V = this.f11508f;
            if (this.C0.isEmpty()) {
                iIntValue = -1;
            } else {
                ArrayList arrayList = this.C0;
                iIntValue = ((Integer) arrayList.get(arrayList.size() - 1)).intValue();
            }
            int i10 = this.f11508f;
            if (iIntValue != i10 && i10 != -1) {
                this.C0.add(Integer.valueOf(i10));
            }
        }
        W();
        Runnable runnable = this.f11521l0;
        if (runnable != null) {
            runnable.run();
        }
        int[] iArr = this.f11523m0;
        if (iArr == null || this.f11525n0 <= 0) {
            return;
        }
        transitionToState(iArr[0]);
        int[] iArr2 = this.f11523m0;
        System.arraycopy(iArr2, 1, iArr2, 0, iArr2.length - 1);
        this.f11525n0--;
    }

    public void fireTrigger(int i10, boolean z10, float f10) {
        l lVar = this.f11538u;
        if (lVar != null) {
            lVar.onTransitionTrigger(this, i10, z10, f10);
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.R;
        if (copyOnWriteArrayList != null) {
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                ((l) it.next()).onTransitionTrigger(this, i10, z10, f10);
            }
        }
    }

    public androidx.constraintlayout.widget.b getConstraintSet(int i10) {
        r rVar = this.f11498a;
        if (rVar == null) {
            return null;
        }
        return rVar.h(i10);
    }

    public int[] getConstraintSetIds() {
        r rVar = this.f11498a;
        if (rVar == null) {
            return null;
        }
        return rVar.getConstraintSetIds();
    }

    public int getCurrentState() {
        return this.f11508f;
    }

    public void getDebugMode(boolean z10) {
        this.f11544x = z10 ? 2 : 1;
        invalidate();
    }

    public ArrayList<r.b> getDefinedTransitions() {
        r rVar = this.f11498a;
        if (rVar == null) {
            return null;
        }
        return rVar.getDefinedTransitions();
    }

    public androidx.constraintlayout.motion.widget.c getDesignTool() {
        if (this.C == null) {
            this.C = new androidx.constraintlayout.motion.widget.c(this);
        }
        return this.C;
    }

    public int getEndState() {
        return this.f11510g;
    }

    public long getNanoTime() {
        return System.nanoTime();
    }

    public float getProgress() {
        return this.f11526o;
    }

    public r getScene() {
        return this.f11498a;
    }

    public int getStartState() {
        return this.f11506e;
    }

    public float getTargetPosition() {
        return this.f11530q;
    }

    public r.b getTransition(int i10) {
        return this.f11498a.getTransitionById(i10);
    }

    public Bundle getTransitionState() {
        if (this.f11519k0 == null) {
            this.f11519k0 = new k();
        }
        this.f11519k0.recordState();
        return this.f11519k0.getTransitionState();
    }

    public long getTransitionTimeMs() {
        if (this.f11498a != null) {
            this.f11522m = r0.getDuration() / 1000.0f;
        }
        return (long) (this.f11522m * 1000.0f);
    }

    public float getVelocity() {
        return this.f11504d;
    }

    public void getViewVelocity(View view, float f10, float f11, float[] fArr, int i10) {
        float interpolation;
        float[] fArr2;
        float velocity = this.f11504d;
        float f12 = this.f11526o;
        if (this.f11500b != null) {
            float fSignum = Math.signum(this.f11530q - f12);
            float interpolation2 = this.f11500b.getInterpolation(this.f11526o + 1.0E-5f);
            interpolation = this.f11500b.getInterpolation(this.f11526o);
            velocity = (fSignum * ((interpolation2 - interpolation) / 1.0E-5f)) / this.f11522m;
        } else {
            interpolation = f12;
        }
        Interpolator interpolator = this.f11500b;
        if (interpolator instanceof p) {
            velocity = ((p) interpolator).getVelocity();
        }
        n nVar = (n) this.f11518k.get(view);
        if ((i10 & 1) == 0) {
            fArr2 = fArr;
            nVar.o(interpolation, view.getWidth(), view.getHeight(), f10, f11, fArr2);
        } else {
            fArr2 = fArr;
            nVar.i(interpolation, f10, f11, fArr2);
        }
        if (i10 < 2) {
            fArr2[0] = fArr2[0] * velocity;
            fArr2[1] = fArr2[1] * velocity;
        }
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return super.isAttachedToWindow();
    }

    public boolean isDelayedApplicationOfInitialState() {
        return this.f11541v0;
    }

    public boolean isInRotation() {
        return this.f11527o0;
    }

    public boolean isInteractionEnabled() {
        return this.f11516j;
    }

    public boolean isViewTransitionEnabled(int i10) {
        r rVar = this.f11498a;
        if (rVar != null) {
            return rVar.isViewTransitionEnabled(i10);
        }
        return false;
    }

    public void jumpToState(int i10) {
        if (!isAttachedToWindow()) {
            this.f11508f = i10;
        }
        if (this.f11506e == i10) {
            setProgress(0.0f);
        } else if (this.f11510g == i10) {
            setProgress(1.0f);
        } else {
            setTransition(i10, i10);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public void loadLayoutDescription(int i10) {
        r.b bVar;
        if (i10 == 0) {
            this.f11498a = null;
            return;
        }
        try {
            r rVar = new r(getContext(), this, i10);
            this.f11498a = rVar;
            if (this.f11508f == -1) {
                this.f11508f = rVar.x();
                this.f11506e = this.f11498a.x();
                this.f11510g = this.f11498a.j();
            }
            if (!isAttachedToWindow()) {
                this.f11498a = null;
                return;
            }
            try {
                Display display = getDisplay();
                this.f11537t0 = display == null ? 0 : display.getRotation();
                r rVar2 = this.f11498a;
                if (rVar2 != null) {
                    androidx.constraintlayout.widget.b bVarH = rVar2.h(this.f11508f);
                    this.f11498a.K(this);
                    ArrayList arrayList = this.Q;
                    if (arrayList != null) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            ((MotionHelper) it.next()).onFinishedMotionScene(this);
                        }
                    }
                    if (bVarH != null) {
                        bVarH.applyTo(this);
                    }
                    this.f11506e = this.f11508f;
                }
                V();
                k kVar = this.f11519k0;
                if (kVar != null) {
                    if (this.f11541v0) {
                        post(new a());
                        return;
                    } else {
                        kVar.a();
                        return;
                    }
                }
                r rVar3 = this.f11498a;
                if (rVar3 == null || (bVar = rVar3.f11787c) == null || bVar.getAutoTransition() != 4) {
                    return;
                }
                transitionToEnd();
                setState(TransitionState.SETUP);
                setState(TransitionState.MOVING);
            } catch (Exception e10) {
                throw new IllegalArgumentException("unable to parse MotionScene file", e10);
            }
        } catch (Exception e11) {
            throw new IllegalArgumentException("unable to parse MotionScene file", e11);
        }
    }

    public i obtainVelocityTracker() {
        return j.obtain();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        r.b bVar;
        int i10;
        super.onAttachedToWindow();
        Display display = getDisplay();
        if (display != null) {
            this.f11537t0 = display.getRotation();
        }
        r rVar = this.f11498a;
        if (rVar != null && (i10 = this.f11508f) != -1) {
            androidx.constraintlayout.widget.b bVarH = rVar.h(i10);
            this.f11498a.K(this);
            ArrayList arrayList = this.Q;
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((MotionHelper) it.next()).onFinishedMotionScene(this);
                }
            }
            if (bVarH != null) {
                bVarH.applyTo(this);
            }
            this.f11506e = this.f11508f;
        }
        V();
        k kVar = this.f11519k0;
        if (kVar != null) {
            if (this.f11541v0) {
                post(new d());
                return;
            } else {
                kVar.a();
                return;
            }
        }
        r rVar2 = this.f11498a;
        if (rVar2 == null || (bVar = rVar2.f11787c) == null || bVar.getAutoTransition() != 4) {
            return;
        }
        transitionToEnd();
        setState(TransitionState.SETUP);
        setState(TransitionState.MOVING);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        u touchResponse;
        int i10;
        RectF rectFH;
        r rVar = this.f11498a;
        if (rVar != null && this.f11516j) {
            x xVar = rVar.f11803s;
            if (xVar != null) {
                xVar.j(motionEvent);
            }
            r.b bVar = this.f11498a.f11787c;
            if (bVar != null && bVar.isEnabled() && (touchResponse = bVar.getTouchResponse()) != null && ((motionEvent.getAction() != 0 || (rectFH = touchResponse.h(this, new RectF())) == null || rectFH.contains(motionEvent.getX(), motionEvent.getY())) && (i10 = touchResponse.i()) != -1)) {
                View view = this.A0;
                if (view == null || view.getId() != i10) {
                    this.A0 = findViewById(i10);
                }
                if (this.A0 != null) {
                    this.f11549z0.set(r0.getLeft(), this.A0.getTop(), this.A0.getRight(), this.A0.getBottom());
                    if (this.f11549z0.contains(motionEvent.getX(), motionEvent.getY()) && !S(this.A0.getLeft(), this.A0.getTop(), this.A0, motionEvent)) {
                        return onTouchEvent(motionEvent);
                    }
                }
            }
        }
        return false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) throws Throwable {
        MotionLayout motionLayout;
        this.f11517j0 = true;
        try {
            if (this.f11498a == null) {
                super.onLayout(z10, i10, i11, i12, i13);
                this.f11517j0 = false;
                return;
            }
            motionLayout = this;
            int i14 = i12 - i10;
            int i15 = i13 - i11;
            try {
                if (motionLayout.G != i14 || motionLayout.f11497H != i15) {
                    rebuildScene();
                    M(true);
                }
                motionLayout.G = i14;
                motionLayout.f11497H = i15;
                motionLayout.f11496E = i14;
                motionLayout.F = i15;
                motionLayout.f11517j0 = false;
                return;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            motionLayout = this;
        }
        Throwable th4 = th;
        motionLayout.f11517j0 = false;
        throw th4;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        if (this.f11498a == null) {
            super.onMeasure(i10, i11);
            return;
        }
        boolean z10 = false;
        boolean z11 = (this.f11512h == i10 && this.f11514i == i11) ? false : true;
        if (this.f11547y0) {
            this.f11547y0 = false;
            V();
            W();
            z11 = true;
        }
        if (this.mDirtyHierarchy) {
            z11 = true;
        }
        this.f11512h = i10;
        this.f11514i = i11;
        int iX = this.f11498a.x();
        int iJ = this.f11498a.j();
        if ((z11 || this.f11545x0.isNotConfiguredWith(iX, iJ)) && this.f11506e != -1) {
            super.onMeasure(i10, i11);
            this.f11545x0.d(this.mLayoutWidget, this.f11498a.h(iX), this.f11498a.h(iJ));
            this.f11545x0.reEvaluateState();
            this.f11545x0.setMeasuredId(iX, iJ);
        } else {
            if (z11) {
                super.onMeasure(i10, i11);
            }
            z10 = true;
        }
        if (this.mMeasureDuringTransition || z10) {
            int paddingTop = getPaddingTop() + getPaddingBottom();
            int width = this.mLayoutWidget.getWidth() + getPaddingLeft() + getPaddingRight();
            int height = this.mLayoutWidget.getHeight() + paddingTop;
            int i12 = this.f11509f0;
            if (i12 == Integer.MIN_VALUE || i12 == 0) {
                width = (int) (this.f11501b0 + (this.f11513h0 * (this.f11505d0 - r8)));
                requestLayout();
            }
            int i13 = this.f11511g0;
            if (i13 == Integer.MIN_VALUE || i13 == 0) {
                height = (int) (this.f11503c0 + (this.f11513h0 * (this.f11507e0 - r8)));
                requestLayout();
            }
            setMeasuredDimension(width, height);
        }
        N();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.t0, androidx.core.view.s0
    public boolean onNestedFling(@NonNull View view, float f10, float f11, boolean z10) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.t0, androidx.core.view.s0
    public boolean onNestedPreFling(@NonNull View view, float f10, float f11) {
        return false;
    }

    @Override // androidx.core.view.t0
    public void onNestedPreScroll(@NonNull View view, int i10, int i11, @NonNull int[] iArr, int i12) {
        r.b bVar;
        u touchResponse;
        int i13;
        r rVar = this.f11498a;
        if (rVar == null || (bVar = rVar.f11787c) == null || !bVar.isEnabled()) {
            return;
        }
        int i14 = -1;
        if (!bVar.isEnabled() || (touchResponse = bVar.getTouchResponse()) == null || (i13 = touchResponse.i()) == -1 || view.getId() == i13) {
            if (rVar.p()) {
                u touchResponse2 = bVar.getTouchResponse();
                if (touchResponse2 != null && (touchResponse2.getFlags() & 4) != 0) {
                    i14 = i11;
                }
                float f10 = this.f11524n;
                if ((f10 == 1.0f || f10 == 0.0f) && view.canScrollVertically(i14)) {
                    return;
                }
            }
            if (bVar.getTouchResponse() != null && (bVar.getTouchResponse().getFlags() & 1) != 0) {
                float fQ = rVar.q(i10, i11);
                float f11 = this.f11526o;
                if ((f11 <= 0.0f && fQ < 0.0f) || (f11 >= 1.0f && fQ > 0.0f)) {
                    view.setNestedScrollingEnabled(false);
                    view.post(new c(view));
                    return;
                }
            }
            float f12 = this.f11524n;
            long nanoTime = getNanoTime();
            float f13 = i10;
            this.J = f13;
            float f14 = i11;
            this.K = f14;
            this.M = (float) ((nanoTime - this.L) * 1.0E-9d);
            this.L = nanoTime;
            rVar.G(f13, f14);
            if (f12 != this.f11524n) {
                iArr[0] = i10;
                iArr[1] = i11;
            }
            M(false);
            if (iArr[0] == 0 && iArr[1] == 0) {
                return;
            }
            this.I = true;
        }
    }

    @Override // androidx.core.view.t0
    public void onNestedScroll(@NonNull View view, int i10, int i11, int i12, int i13, int i14) {
    }

    @Override // androidx.core.view.t0
    public void onNestedScrollAccepted(@NonNull View view, @NonNull View view2, int i10, int i11) {
        this.L = getNanoTime();
        this.M = 0.0f;
        this.J = 0.0f;
        this.K = 0.0f;
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i10) {
        r rVar = this.f11498a;
        if (rVar != null) {
            rVar.setRtl(isRtl());
        }
    }

    @Override // androidx.core.view.t0
    public boolean onStartNestedScroll(@NonNull View view, @NonNull View view2, int i10, int i11) {
        r.b bVar;
        r rVar = this.f11498a;
        return (rVar == null || (bVar = rVar.f11787c) == null || bVar.getTouchResponse() == null || (this.f11498a.f11787c.getTouchResponse().getFlags() & 2) != 0) ? false : true;
    }

    @Override // androidx.core.view.t0
    public void onStopNestedScroll(@NonNull View view, int i10) {
        r rVar = this.f11498a;
        if (rVar != null) {
            float f10 = this.M;
            if (f10 == 0.0f) {
                return;
            }
            rVar.H(this.J / f10, this.K / f10);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        r rVar = this.f11498a;
        if (rVar == null || !this.f11516j || !rVar.N()) {
            return super.onTouchEvent(motionEvent);
        }
        r.b bVar = this.f11498a.f11787c;
        if (bVar != null && !bVar.isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        this.f11498a.I(motionEvent, getCurrentState(), this);
        if (this.f11498a.f11787c.isTransitionFlag(4)) {
            return this.f11498a.f11787c.getTouchResponse().j();
        }
        return true;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof MotionHelper) {
            MotionHelper motionHelper = (MotionHelper) view;
            if (this.R == null) {
                this.R = new CopyOnWriteArrayList();
            }
            this.R.add(motionHelper);
            if (motionHelper.isUsedOnShow()) {
                if (this.O == null) {
                    this.O = new ArrayList();
                }
                this.O.add(motionHelper);
            }
            if (motionHelper.isUseOnHide()) {
                if (this.P == null) {
                    this.P = new ArrayList();
                }
                this.P.add(motionHelper);
            }
            if (motionHelper.isDecorator()) {
                if (this.Q == null) {
                    this.Q = new ArrayList();
                }
                this.Q.add(motionHelper);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        ArrayList arrayList = this.O;
        if (arrayList != null) {
            arrayList.remove(view);
        }
        ArrayList arrayList2 = this.P;
        if (arrayList2 != null) {
            arrayList2.remove(view);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public void parseLayoutDescription(int i10) {
        this.mConstraintLayoutSpec = null;
    }

    @Deprecated
    public void rebuildMotion() {
        Log.e("MotionLayout", "This method is deprecated. Please call rebuildScene() instead.");
        rebuildScene();
    }

    public void rebuildScene() {
        this.f11545x0.reEvaluateState();
        invalidate();
    }

    public boolean removeTransitionListener(l lVar) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.R;
        if (copyOnWriteArrayList == null) {
            return false;
        }
        return copyOnWriteArrayList.remove(lVar);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View, android.view.ViewParent
    public void requestLayout() {
        r rVar;
        r.b bVar;
        if (!this.mMeasureDuringTransition && this.f11508f == -1 && (rVar = this.f11498a) != null && (bVar = rVar.f11787c) != null) {
            int layoutDuringTransition = bVar.getLayoutDuringTransition();
            if (layoutDuringTransition == 0) {
                return;
            }
            if (layoutDuringTransition == 2) {
                int childCount = getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    ((n) this.f11518k.get(getChildAt(i10))).remeasure();
                }
                return;
            }
        }
        super.requestLayout();
    }

    public void rotateTo(int i10, int i11) {
        this.f11527o0 = true;
        this.f11533r0 = getWidth();
        this.f11535s0 = getHeight();
        int rotation = getDisplay().getRotation();
        this.f11529p0 = (rotation + 1) % 4 <= (this.f11537t0 + 1) % 4 ? 2 : 1;
        this.f11537t0 = rotation;
        int childCount = getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            androidx.constraintlayout.motion.utils.e eVar = (androidx.constraintlayout.motion.utils.e) this.f11531q0.get(childAt);
            if (eVar == null) {
                eVar = new androidx.constraintlayout.motion.utils.e();
                this.f11531q0.put(childAt, eVar);
            }
            eVar.getState(childAt);
        }
        this.f11506e = -1;
        this.f11510g = i10;
        this.f11498a.L(-1, i10);
        this.f11545x0.d(this.mLayoutWidget, null, this.f11498a.h(this.f11510g));
        this.f11524n = 0.0f;
        this.f11526o = 0.0f;
        invalidate();
        transitionToEnd(new b());
        if (i11 > 0) {
            this.f11522m = i11 / 1000.0f;
        }
    }

    public void scheduleTransitionTo(int i10) {
        if (getCurrentState() == -1) {
            transitionToState(i10);
            return;
        }
        int[] iArr = this.f11523m0;
        if (iArr == null) {
            this.f11523m0 = new int[4];
        } else if (iArr.length <= this.f11525n0) {
            this.f11523m0 = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f11523m0;
        int i11 = this.f11525n0;
        this.f11525n0 = i11 + 1;
        iArr2[i11] = i10;
    }

    public void setDebugMode(int i10) {
        this.f11544x = i10;
        invalidate();
    }

    public void setDelayedApplicationOfInitialState(boolean z10) {
        this.f11541v0 = z10;
    }

    public void setInteractionEnabled(boolean z10) {
        this.f11516j = z10;
    }

    public void setInterpolatedProgress(float f10) {
        if (this.f11498a != null) {
            setState(TransitionState.MOVING);
            Interpolator interpolator = this.f11498a.getInterpolator();
            if (interpolator != null) {
                setProgress(interpolator.getInterpolation(f10));
                return;
            }
        }
        setProgress(f10);
    }

    public void setOnHide(float f10) {
        ArrayList arrayList = this.P;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((MotionHelper) this.P.get(i10)).setProgress(f10);
            }
        }
    }

    public void setOnShow(float f10) {
        ArrayList arrayList = this.O;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((MotionHelper) this.O.get(i10)).setProgress(f10);
            }
        }
    }

    public void setProgress(float f10, float f11) {
        if (!isAttachedToWindow()) {
            if (this.f11519k0 == null) {
                this.f11519k0 = new k();
            }
            this.f11519k0.setProgress(f10);
            this.f11519k0.setVelocity(f11);
            return;
        }
        setProgress(f10);
        setState(TransitionState.MOVING);
        this.f11504d = f11;
        if (f11 != 0.0f) {
            E(f11 > 0.0f ? 1.0f : 0.0f);
        } else {
            if (f10 == 0.0f || f10 == 1.0f) {
                return;
            }
            E(f10 > 0.5f ? 1.0f : 0.0f);
        }
    }

    public void setScene(r rVar) {
        this.f11498a = rVar;
        rVar.setRtl(isRtl());
        rebuildScene();
    }

    public void setStartState(int i10) {
        if (isAttachedToWindow()) {
            this.f11508f = i10;
            return;
        }
        if (this.f11519k0 == null) {
            this.f11519k0 = new k();
        }
        this.f11519k0.setStartState(i10);
        this.f11519k0.setEndState(i10);
    }

    public void setState(TransitionState transitionState) {
        TransitionState transitionState2 = TransitionState.FINISHED;
        if (transitionState == transitionState2 && this.f11508f == -1) {
            return;
        }
        TransitionState transitionState3 = this.f11543w0;
        this.f11543w0 = transitionState;
        TransitionState transitionState4 = TransitionState.MOVING;
        if (transitionState3 == transitionState4 && transitionState == transitionState4) {
            O();
        }
        int i10 = e.f11555a[transitionState3.ordinal()];
        if (i10 != 1 && i10 != 2) {
            if (i10 == 3 && transitionState == transitionState2) {
                fireTransitionCompleted();
                return;
            }
            return;
        }
        if (transitionState == transitionState4) {
            O();
        }
        if (transitionState == transitionState2) {
            fireTransitionCompleted();
        }
    }

    public void setTransition(int i10, int i11) {
        if (!isAttachedToWindow()) {
            if (this.f11519k0 == null) {
                this.f11519k0 = new k();
            }
            this.f11519k0.setStartState(i10);
            this.f11519k0.setEndState(i11);
            return;
        }
        r rVar = this.f11498a;
        if (rVar != null) {
            this.f11506e = i10;
            this.f11510g = i11;
            rVar.L(i10, i11);
            this.f11545x0.d(this.mLayoutWidget, this.f11498a.h(i10), this.f11498a.h(i11));
            rebuildScene();
            this.f11526o = 0.0f;
            transitionToStart();
        }
    }

    public void setTransitionDuration(int i10) {
        r rVar = this.f11498a;
        if (rVar == null) {
            Log.e("MotionLayout", "MotionScene not defined");
        } else {
            rVar.setDuration(i10);
        }
    }

    public void setTransitionListener(l lVar) {
        this.f11538u = lVar;
    }

    public void setTransitionState(Bundle bundle) {
        if (this.f11519k0 == null) {
            this.f11519k0 = new k();
        }
        this.f11519k0.setTransitionState(bundle);
        if (isAttachedToWindow()) {
            this.f11519k0.a();
        }
    }

    @Override // android.view.View
    public String toString() {
        Context context = getContext();
        return androidx.constraintlayout.motion.widget.b.getName(context, this.f11506e) + "->" + androidx.constraintlayout.motion.widget.b.getName(context, this.f11510g) + " (pos:" + this.f11526o + " Dpos/Dt:" + this.f11504d;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void touchAnimateTo(int r10, float r11, float r12) {
        /*
            Method dump skipped, instruction units count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.touchAnimateTo(int, float, float):void");
    }

    public void touchSpringTo(float f10, float f11) {
        if (this.f11498a == null || this.f11526o == f10) {
            return;
        }
        this.f11548z = true;
        this.f11520l = getNanoTime();
        this.f11522m = this.f11498a.getDuration() / 1000.0f;
        this.f11530q = f10;
        this.f11534s = true;
        this.A.springConfig(this.f11526o, f10, f11, this.f11498a.u(), this.f11498a.v(), this.f11498a.t(), this.f11498a.w(), this.f11498a.s());
        int i10 = this.f11508f;
        this.f11530q = f10;
        this.f11508f = i10;
        this.f11500b = this.A;
        this.f11532r = false;
        this.f11520l = getNanoTime();
        invalidate();
    }

    public void transitionToEnd() {
        E(1.0f);
        this.f11521l0 = null;
    }

    public void transitionToStart() {
        E(0.0f);
    }

    public void transitionToState(int i10) {
        if (isAttachedToWindow()) {
            transitionToState(i10, -1, -1);
            return;
        }
        if (this.f11519k0 == null) {
            this.f11519k0 = new k();
        }
        this.f11519k0.setEndState(i10);
    }

    public void updateState(int i10, androidx.constraintlayout.widget.b bVar) {
        r rVar = this.f11498a;
        if (rVar != null) {
            rVar.setConstraintSet(i10, bVar);
        }
        updateState();
        if (this.f11508f == i10) {
            bVar.applyTo(this);
        }
    }

    public void updateStateAnimate(int i10, androidx.constraintlayout.widget.b bVar, int i11) {
        if (this.f11498a != null && this.f11508f == i10) {
            updateState(R$id.view_transition, getConstraintSet(i10));
            setState(R$id.view_transition, -1, -1);
            updateState(i10, bVar);
            r.b bVar2 = new r.b(-1, this.f11498a, R$id.view_transition, i10);
            bVar2.setDuration(i11);
            setTransition(bVar2);
            transitionToEnd();
        }
    }

    public void viewTransition(int i10, View... viewArr) {
        r rVar = this.f11498a;
        if (rVar != null) {
            rVar.viewTransition(i10, viewArr);
        } else {
            Log.e("MotionLayout", " no motionScene");
        }
    }

    public static class j implements i {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static j f11588b = new j();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public VelocityTracker f11589a;

        public static j obtain() {
            f11588b.f11589a = VelocityTracker.obtain();
            return f11588b;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.i
        public void addMovement(MotionEvent motionEvent) {
            VelocityTracker velocityTracker = this.f11589a;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.i
        public void clear() {
            VelocityTracker velocityTracker = this.f11589a;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.i
        public void computeCurrentVelocity(int i10) {
            VelocityTracker velocityTracker = this.f11589a;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(i10);
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.i
        public float getXVelocity() {
            VelocityTracker velocityTracker = this.f11589a;
            if (velocityTracker != null) {
                return velocityTracker.getXVelocity();
            }
            return 0.0f;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.i
        public float getYVelocity() {
            VelocityTracker velocityTracker = this.f11589a;
            if (velocityTracker != null) {
                return velocityTracker.getYVelocity();
            }
            return 0.0f;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.i
        public void recycle() {
            VelocityTracker velocityTracker = this.f11589a;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f11589a = null;
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.i
        public void computeCurrentVelocity(int i10, float f10) {
            VelocityTracker velocityTracker = this.f11589a;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(i10, f10);
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.i
        public float getXVelocity(int i10) {
            VelocityTracker velocityTracker = this.f11589a;
            if (velocityTracker != null) {
                return velocityTracker.getXVelocity(i10);
            }
            return 0.0f;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.i
        public float getYVelocity(int i10) {
            if (this.f11589a != null) {
                return getYVelocity(i10);
            }
            return 0.0f;
        }
    }

    @Override // androidx.core.view.t0
    public void onNestedScroll(@NonNull View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        if (this.I || i10 != 0 || i11 != 0) {
            iArr[0] = iArr[0] + i12;
            iArr[1] = iArr[1] + i13;
        }
        this.I = false;
    }

    public void transitionToEnd(Runnable runnable) {
        E(1.0f);
        this.f11521l0 = runnable;
    }

    public void transitionToState(int i10, int i11) {
        if (!isAttachedToWindow()) {
            if (this.f11519k0 == null) {
                this.f11519k0 = new k();
            }
            this.f11519k0.setEndState(i10);
            return;
        }
        transitionToState(i10, -1, -1, i11);
    }

    public void updateState() {
        this.f11545x0.d(this.mLayoutWidget, this.f11498a.h(this.f11506e), this.f11498a.h(this.f11510g));
        rebuildScene();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public void setState(int i10, int i11, int i12) {
        setState(TransitionState.SETUP);
        this.f11508f = i10;
        this.f11506e = -1;
        this.f11510g = -1;
        androidx.constraintlayout.widget.a aVar = this.mConstraintLayoutSpec;
        if (aVar != null) {
            aVar.updateConstraints(i10, i11, i12);
            return;
        }
        r rVar = this.f11498a;
        if (rVar != null) {
            rVar.h(i10).applyTo(this);
        }
    }

    public void setProgress(float f10) {
        if (f10 < 0.0f || f10 > 1.0f) {
            Log.w("MotionLayout", "Warning! Progress is defined for values between 0.0 and 1.0 inclusive");
        }
        if (!isAttachedToWindow()) {
            if (this.f11519k0 == null) {
                this.f11519k0 = new k();
            }
            this.f11519k0.setProgress(f10);
            return;
        }
        if (f10 <= 0.0f) {
            if (this.f11526o == 1.0f && this.f11508f == this.f11510g) {
                setState(TransitionState.MOVING);
            }
            this.f11508f = this.f11506e;
            if (this.f11526o == 0.0f) {
                setState(TransitionState.FINISHED);
            }
        } else if (f10 >= 1.0f) {
            if (this.f11526o == 0.0f && this.f11508f == this.f11506e) {
                setState(TransitionState.MOVING);
            }
            this.f11508f = this.f11510g;
            if (this.f11526o == 1.0f) {
                setState(TransitionState.FINISHED);
            }
        } else {
            this.f11508f = -1;
            setState(TransitionState.MOVING);
        }
        if (this.f11498a == null) {
            return;
        }
        this.f11532r = true;
        this.f11530q = f10;
        this.f11524n = f10;
        this.f11528p = -1L;
        this.f11520l = -1L;
        this.f11500b = null;
        this.f11534s = true;
        invalidate();
    }

    public void transitionToState(int i10, int i11, int i12) {
        transitionToState(i10, i11, i12, -1);
    }

    public void transitionToState(int i10, int i11, int i12, int i13) {
        androidx.constraintlayout.widget.e eVar;
        int iConvertToConstraintSet;
        r rVar = this.f11498a;
        if (rVar != null && (eVar = rVar.f11786b) != null && (iConvertToConstraintSet = eVar.convertToConstraintSet(this.f11508f, i10, i11, i12)) != -1) {
            i10 = iConvertToConstraintSet;
        }
        int i14 = this.f11508f;
        if (i14 == i10) {
            return;
        }
        if (this.f11506e == i10) {
            E(0.0f);
            if (i13 > 0) {
                this.f11522m = i13 / 1000.0f;
                return;
            }
            return;
        }
        if (this.f11510g == i10) {
            E(1.0f);
            if (i13 > 0) {
                this.f11522m = i13 / 1000.0f;
                return;
            }
            return;
        }
        this.f11510g = i10;
        if (i14 != -1) {
            setTransition(i14, i10);
            E(1.0f);
            this.f11526o = 0.0f;
            transitionToEnd();
            if (i13 > 0) {
                this.f11522m = i13 / 1000.0f;
                return;
            }
            return;
        }
        this.f11548z = false;
        this.f11530q = 1.0f;
        this.f11524n = 0.0f;
        this.f11526o = 0.0f;
        this.f11528p = getNanoTime();
        this.f11520l = getNanoTime();
        this.f11532r = false;
        this.f11500b = null;
        if (i13 == -1) {
            this.f11522m = this.f11498a.getDuration() / 1000.0f;
        }
        this.f11506e = -1;
        this.f11498a.L(-1, this.f11510g);
        SparseArray sparseArray = new SparseArray();
        if (i13 == 0) {
            this.f11522m = this.f11498a.getDuration() / 1000.0f;
        } else if (i13 > 0) {
            this.f11522m = i13 / 1000.0f;
        }
        int childCount = getChildCount();
        this.f11518k.clear();
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            this.f11518k.put(childAt, new n(childAt));
            sparseArray.put(childAt.getId(), (n) this.f11518k.get(childAt));
        }
        this.f11534s = true;
        this.f11545x0.d(this.mLayoutWidget, null, this.f11498a.h(i10));
        rebuildScene();
        this.f11545x0.build();
        J();
        int width = getWidth();
        int height = getHeight();
        if (this.Q != null) {
            for (int i16 = 0; i16 < childCount; i16++) {
                n nVar = (n) this.f11518k.get(getChildAt(i16));
                if (nVar != null) {
                    this.f11498a.getKeyFrames(nVar);
                }
            }
            Iterator it = this.Q.iterator();
            while (it.hasNext()) {
                ((MotionHelper) it.next()).onPreSetup(this, this.f11518k);
            }
            for (int i17 = 0; i17 < childCount; i17++) {
                n nVar2 = (n) this.f11518k.get(getChildAt(i17));
                if (nVar2 != null) {
                    nVar2.setup(width, height, this.f11522m, getNanoTime());
                }
            }
        } else {
            for (int i18 = 0; i18 < childCount; i18++) {
                n nVar3 = (n) this.f11518k.get(getChildAt(i18));
                if (nVar3 != null) {
                    this.f11498a.getKeyFrames(nVar3);
                    nVar3.setup(width, height, this.f11522m, getNanoTime());
                }
            }
        }
        float staggered = this.f11498a.getStaggered();
        if (staggered != 0.0f) {
            float fMin = Float.MAX_VALUE;
            float fMax = -3.4028235E38f;
            for (int i19 = 0; i19 < childCount; i19++) {
                n nVar4 = (n) this.f11518k.get(getChildAt(i19));
                float finalY = nVar4.getFinalY() + nVar4.getFinalX();
                fMin = Math.min(fMin, finalY);
                fMax = Math.max(fMax, finalY);
            }
            for (int i20 = 0; i20 < childCount; i20++) {
                n nVar5 = (n) this.f11518k.get(getChildAt(i20));
                float finalX = nVar5.getFinalX();
                float finalY2 = nVar5.getFinalY();
                nVar5.f11752o = 1.0f / (1.0f - staggered);
                nVar5.f11751n = staggered - ((((finalX + finalY2) - fMin) * staggered) / (fMax - fMin));
            }
        }
        this.f11524n = 0.0f;
        this.f11526o = 0.0f;
        this.f11534s = true;
        invalidate();
    }

    public void setTransition(int i10) {
        float f10;
        if (this.f11498a != null) {
            r.b transition = getTransition(i10);
            this.f11506e = transition.getStartConstraintSetId();
            this.f11510g = transition.getEndConstraintSetId();
            if (!isAttachedToWindow()) {
                if (this.f11519k0 == null) {
                    this.f11519k0 = new k();
                }
                this.f11519k0.setStartState(this.f11506e);
                this.f11519k0.setEndState(this.f11510g);
                return;
            }
            int i11 = this.f11508f;
            if (i11 == this.f11506e) {
                f10 = 0.0f;
            } else {
                f10 = i11 == this.f11510g ? 1.0f : Float.NaN;
            }
            this.f11498a.setTransition(transition);
            this.f11545x0.d(this.mLayoutWidget, this.f11498a.h(this.f11506e), this.f11498a.h(this.f11510g));
            rebuildScene();
            if (this.f11526o != f10) {
                if (f10 == 0.0f) {
                    L(true);
                    this.f11498a.h(this.f11506e).applyTo(this);
                } else if (f10 == 1.0f) {
                    L(false);
                    this.f11498a.h(this.f11510g).applyTo(this);
                }
            }
            this.f11526o = Float.isNaN(f10) ? 0.0f : f10;
            if (Float.isNaN(f10)) {
                androidx.constraintlayout.motion.widget.b.getLocation();
                transitionToStart();
            } else {
                setProgress(f10);
            }
        }
    }

    public void setTransition(r.b bVar) {
        this.f11498a.setTransition(bVar);
        setState(TransitionState.SETUP);
        if (this.f11508f == this.f11498a.j()) {
            this.f11526o = 1.0f;
            this.f11524n = 1.0f;
            this.f11530q = 1.0f;
        } else {
            this.f11526o = 0.0f;
            this.f11524n = 0.0f;
            this.f11530q = 0.0f;
        }
        this.f11528p = bVar.isTransitionFlag(1) ? -1L : getNanoTime();
        int iX = this.f11498a.x();
        int iJ = this.f11498a.j();
        if (iX == this.f11506e && iJ == this.f11510g) {
            return;
        }
        this.f11506e = iX;
        this.f11510g = iJ;
        this.f11498a.L(iX, iJ);
        this.f11545x0.d(this.mLayoutWidget, this.f11498a.h(this.f11506e), this.f11498a.h(this.f11510g));
        this.f11545x0.setMeasuredId(this.f11506e, this.f11510g);
        this.f11545x0.reEvaluateState();
        rebuildScene();
    }

    public MotionLayout(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f11502c = null;
        this.f11504d = 0.0f;
        this.f11506e = -1;
        this.f11508f = -1;
        this.f11510g = -1;
        this.f11512h = 0;
        this.f11514i = 0;
        this.f11516j = true;
        this.f11518k = new HashMap();
        this.f11520l = 0L;
        this.f11522m = 1.0f;
        this.f11524n = 0.0f;
        this.f11526o = 0.0f;
        this.f11530q = 0.0f;
        this.f11534s = false;
        this.f11536t = false;
        this.f11544x = 0;
        this.f11548z = false;
        this.A = new androidx.constraintlayout.motion.utils.b();
        this.f11494B = new f();
        this.f11495D = true;
        this.I = false;
        this.N = false;
        this.O = null;
        this.P = null;
        this.Q = null;
        this.R = null;
        this.S = 0;
        this.T = -1L;
        this.U = 0.0f;
        this.V = 0;
        this.W = 0.0f;
        this.f11499a0 = false;
        this.mMeasureDuringTransition = false;
        this.f11515i0 = new androidx.constraintlayout.core.motion.utils.f();
        this.f11517j0 = false;
        this.f11521l0 = null;
        this.f11523m0 = null;
        this.f11525n0 = 0;
        this.f11527o0 = false;
        this.f11529p0 = 0;
        this.f11531q0 = new HashMap();
        this.f11539u0 = new Rect();
        this.f11541v0 = false;
        this.f11543w0 = TransitionState.UNDEFINED;
        this.f11545x0 = new h();
        this.f11547y0 = false;
        this.f11549z0 = new RectF();
        this.A0 = null;
        this.B0 = null;
        this.C0 = new ArrayList();
        T(attributeSet);
    }

    public MotionLayout(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f11502c = null;
        this.f11504d = 0.0f;
        this.f11506e = -1;
        this.f11508f = -1;
        this.f11510g = -1;
        this.f11512h = 0;
        this.f11514i = 0;
        this.f11516j = true;
        this.f11518k = new HashMap();
        this.f11520l = 0L;
        this.f11522m = 1.0f;
        this.f11524n = 0.0f;
        this.f11526o = 0.0f;
        this.f11530q = 0.0f;
        this.f11534s = false;
        this.f11536t = false;
        this.f11544x = 0;
        this.f11548z = false;
        this.A = new androidx.constraintlayout.motion.utils.b();
        this.f11494B = new f();
        this.f11495D = true;
        this.I = false;
        this.N = false;
        this.O = null;
        this.P = null;
        this.Q = null;
        this.R = null;
        this.S = 0;
        this.T = -1L;
        this.U = 0.0f;
        this.V = 0;
        this.W = 0.0f;
        this.f11499a0 = false;
        this.mMeasureDuringTransition = false;
        this.f11515i0 = new androidx.constraintlayout.core.motion.utils.f();
        this.f11517j0 = false;
        this.f11521l0 = null;
        this.f11523m0 = null;
        this.f11525n0 = 0;
        this.f11527o0 = false;
        this.f11529p0 = 0;
        this.f11531q0 = new HashMap();
        this.f11539u0 = new Rect();
        this.f11541v0 = false;
        this.f11543w0 = TransitionState.UNDEFINED;
        this.f11545x0 = new h();
        this.f11547y0 = false;
        this.f11549z0 = new RectF();
        this.A0 = null;
        this.B0 = null;
        this.C0 = new ArrayList();
        T(attributeSet);
    }
}
