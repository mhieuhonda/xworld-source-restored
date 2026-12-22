package p1;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class b extends Drawable implements Drawable.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f37380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Rect f37381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Drawable f37382c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Drawable f37383d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f37385f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f37387h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Runnable f37388i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f37389j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f37390k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public c f37391l;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f37384e = 255;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f37386g = -1;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.a(true);
            b.this.invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: p1.b$b, reason: collision with other inner class name */
    public static class C0522b {
        public static boolean canApplyTheme(Drawable.ConstantState constantState) {
            return constantState.canApplyTheme();
        }

        public static void getOutline(Drawable drawable, Outline outline) {
            drawable.getOutline(outline);
        }

        public static Resources getResources(Resources.Theme theme) {
            return theme.getResources();
        }
    }

    public static abstract class d extends Drawable.ConstantState {
        public int A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public int f37394B;
        public boolean C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        public ColorFilter f37395D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public boolean f37396E;
        public ColorStateList F;
        public PorterDuff.Mode G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public boolean f37397H;
        public boolean I;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f37398a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Resources f37399b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f37400c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f37401d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f37402e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public SparseArray f37403f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Drawable[] f37404g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f37405h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f37406i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f37407j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public Rect f37408k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public boolean f37409l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f37410m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f37411n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f37412o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f37413p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f37414q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public boolean f37415r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f37416s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public boolean f37417t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public boolean f37418u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public boolean f37419v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public boolean f37420w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public boolean f37421x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public boolean f37422y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public int f37423z;

        public d(d dVar, b bVar, Resources resources) {
            this.f37406i = false;
            this.f37409l = false;
            this.f37421x = true;
            this.A = 0;
            this.f37394B = 0;
            this.f37398a = bVar;
            this.f37399b = resources != null ? resources : dVar != null ? dVar.f37399b : null;
            int iF = b.f(resources, dVar != null ? dVar.f37400c : 0);
            this.f37400c = iF;
            if (dVar == null) {
                this.f37404g = new Drawable[10];
                this.f37405h = 0;
                return;
            }
            this.f37401d = dVar.f37401d;
            this.f37402e = dVar.f37402e;
            this.f37419v = true;
            this.f37420w = true;
            this.f37406i = dVar.f37406i;
            this.f37409l = dVar.f37409l;
            this.f37421x = dVar.f37421x;
            this.f37422y = dVar.f37422y;
            this.f37423z = dVar.f37423z;
            this.A = dVar.A;
            this.f37394B = dVar.f37394B;
            this.C = dVar.C;
            this.f37395D = dVar.f37395D;
            this.f37396E = dVar.f37396E;
            this.F = dVar.F;
            this.G = dVar.G;
            this.f37397H = dVar.f37397H;
            this.I = dVar.I;
            if (dVar.f37400c == iF) {
                if (dVar.f37407j) {
                    this.f37408k = dVar.f37408k != null ? new Rect(dVar.f37408k) : null;
                    this.f37407j = true;
                }
                if (dVar.f37410m) {
                    this.f37411n = dVar.f37411n;
                    this.f37412o = dVar.f37412o;
                    this.f37413p = dVar.f37413p;
                    this.f37414q = dVar.f37414q;
                    this.f37410m = true;
                }
            }
            if (dVar.f37415r) {
                this.f37416s = dVar.f37416s;
                this.f37415r = true;
            }
            if (dVar.f37417t) {
                this.f37418u = dVar.f37418u;
                this.f37417t = true;
            }
            Drawable[] drawableArr = dVar.f37404g;
            this.f37404g = new Drawable[drawableArr.length];
            this.f37405h = dVar.f37405h;
            SparseArray sparseArray = dVar.f37403f;
            if (sparseArray != null) {
                this.f37403f = sparseArray.clone();
            } else {
                this.f37403f = new SparseArray(this.f37405h);
            }
            int i10 = this.f37405h;
            for (int i11 = 0; i11 < i10; i11++) {
                Drawable drawable = drawableArr[i11];
                if (drawable != null) {
                    Drawable.ConstantState constantState = drawable.getConstantState();
                    if (constantState != null) {
                        this.f37403f.put(i11, constantState);
                    } else {
                        this.f37404g[i11] = drawableArr[i11];
                    }
                }
            }
        }

        public final void a(Resources.Theme theme) {
            if (theme != null) {
                b();
                int i10 = this.f37405h;
                Drawable[] drawableArr = this.f37404g;
                for (int i11 = 0; i11 < i10; i11++) {
                    Drawable drawable = drawableArr[i11];
                    if (drawable != null && w4.a.canApplyTheme(drawable)) {
                        w4.a.applyTheme(drawableArr[i11], theme);
                        this.f37402e |= drawableArr[i11].getChangingConfigurations();
                    }
                }
                h(C0522b.getResources(theme));
            }
        }

        public final int addChild(Drawable drawable) {
            int i10 = this.f37405h;
            if (i10 >= this.f37404g.length) {
                growArray(i10, i10 + 10);
            }
            drawable.mutate();
            drawable.setVisible(false, true);
            drawable.setCallback(this.f37398a);
            this.f37404g[i10] = drawable;
            this.f37405h++;
            this.f37402e = drawable.getChangingConfigurations() | this.f37402e;
            d();
            this.f37408k = null;
            this.f37407j = false;
            this.f37410m = false;
            this.f37419v = false;
            return i10;
        }

        public final void b() {
            SparseArray sparseArray = this.f37403f;
            if (sparseArray != null) {
                int size = sparseArray.size();
                for (int i10 = 0; i10 < size; i10++) {
                    this.f37404g[this.f37403f.keyAt(i10)] = f(((Drawable.ConstantState) this.f37403f.valueAt(i10)).newDrawable(this.f37399b));
                }
                this.f37403f = null;
            }
        }

        public final int c() {
            return this.f37404g.length;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            int i10 = this.f37405h;
            Drawable[] drawableArr = this.f37404g;
            for (int i11 = 0; i11 < i10; i11++) {
                Drawable drawable = drawableArr[i11];
                if (drawable == null) {
                    Drawable.ConstantState constantState = (Drawable.ConstantState) this.f37403f.get(i11);
                    if (constantState != null && C0522b.canApplyTheme(constantState)) {
                        return true;
                    }
                } else if (w4.a.canApplyTheme(drawable)) {
                    return true;
                }
            }
            return false;
        }

        public boolean canConstantState() {
            if (this.f37419v) {
                return this.f37420w;
            }
            b();
            this.f37419v = true;
            int i10 = this.f37405h;
            Drawable[] drawableArr = this.f37404g;
            for (int i11 = 0; i11 < i10; i11++) {
                if (drawableArr[i11].getConstantState() == null) {
                    this.f37420w = false;
                    return false;
                }
            }
            this.f37420w = true;
            return true;
        }

        public void computeConstantSize() {
            this.f37410m = true;
            b();
            int i10 = this.f37405h;
            Drawable[] drawableArr = this.f37404g;
            this.f37412o = -1;
            this.f37411n = -1;
            this.f37414q = 0;
            this.f37413p = 0;
            for (int i11 = 0; i11 < i10; i11++) {
                Drawable drawable = drawableArr[i11];
                int intrinsicWidth = drawable.getIntrinsicWidth();
                if (intrinsicWidth > this.f37411n) {
                    this.f37411n = intrinsicWidth;
                }
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (intrinsicHeight > this.f37412o) {
                    this.f37412o = intrinsicHeight;
                }
                int minimumWidth = drawable.getMinimumWidth();
                if (minimumWidth > this.f37413p) {
                    this.f37413p = minimumWidth;
                }
                int minimumHeight = drawable.getMinimumHeight();
                if (minimumHeight > this.f37414q) {
                    this.f37414q = minimumHeight;
                }
            }
        }

        public void d() {
            this.f37415r = false;
            this.f37417t = false;
        }

        public abstract void e();

        public final Drawable f(Drawable drawable) {
            w4.a.setLayoutDirection(drawable, this.f37423z);
            Drawable drawableMutate = drawable.mutate();
            drawableMutate.setCallback(this.f37398a);
            return drawableMutate;
        }

        public final boolean g(int i10, int i11) {
            int i12 = this.f37405h;
            Drawable[] drawableArr = this.f37404g;
            boolean z10 = false;
            for (int i13 = 0; i13 < i12; i13++) {
                Drawable drawable = drawableArr[i13];
                if (drawable != null) {
                    boolean layoutDirection = w4.a.setLayoutDirection(drawable, i10);
                    if (i13 == i11) {
                        z10 = layoutDirection;
                    }
                }
            }
            this.f37423z = i10;
            return z10;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f37401d | this.f37402e;
        }

        public final Drawable getChild(int i10) {
            int iIndexOfKey;
            Drawable drawable = this.f37404g[i10];
            if (drawable != null) {
                return drawable;
            }
            SparseArray sparseArray = this.f37403f;
            if (sparseArray == null || (iIndexOfKey = sparseArray.indexOfKey(i10)) < 0) {
                return null;
            }
            Drawable drawableF = f(((Drawable.ConstantState) this.f37403f.valueAt(iIndexOfKey)).newDrawable(this.f37399b));
            this.f37404g[i10] = drawableF;
            this.f37403f.removeAt(iIndexOfKey);
            if (this.f37403f.size() == 0) {
                this.f37403f = null;
            }
            return drawableF;
        }

        public final int getChildCount() {
            return this.f37405h;
        }

        public final int getConstantHeight() {
            if (!this.f37410m) {
                computeConstantSize();
            }
            return this.f37412o;
        }

        public final int getConstantMinimumHeight() {
            if (!this.f37410m) {
                computeConstantSize();
            }
            return this.f37414q;
        }

        public final int getConstantMinimumWidth() {
            if (!this.f37410m) {
                computeConstantSize();
            }
            return this.f37413p;
        }

        public final Rect getConstantPadding() {
            Rect rect = null;
            if (this.f37406i) {
                return null;
            }
            Rect rect2 = this.f37408k;
            if (rect2 != null || this.f37407j) {
                return rect2;
            }
            b();
            Rect rect3 = new Rect();
            int i10 = this.f37405h;
            Drawable[] drawableArr = this.f37404g;
            for (int i11 = 0; i11 < i10; i11++) {
                if (drawableArr[i11].getPadding(rect3)) {
                    if (rect == null) {
                        rect = new Rect(0, 0, 0, 0);
                    }
                    int i12 = rect3.left;
                    if (i12 > rect.left) {
                        rect.left = i12;
                    }
                    int i13 = rect3.top;
                    if (i13 > rect.top) {
                        rect.top = i13;
                    }
                    int i14 = rect3.right;
                    if (i14 > rect.right) {
                        rect.right = i14;
                    }
                    int i15 = rect3.bottom;
                    if (i15 > rect.bottom) {
                        rect.bottom = i15;
                    }
                }
            }
            this.f37407j = true;
            this.f37408k = rect;
            return rect;
        }

        public final int getConstantWidth() {
            if (!this.f37410m) {
                computeConstantSize();
            }
            return this.f37411n;
        }

        public final int getEnterFadeDuration() {
            return this.A;
        }

        public final int getExitFadeDuration() {
            return this.f37394B;
        }

        public final int getOpacity() {
            if (this.f37415r) {
                return this.f37416s;
            }
            b();
            int i10 = this.f37405h;
            Drawable[] drawableArr = this.f37404g;
            int opacity = i10 > 0 ? drawableArr[0].getOpacity() : -2;
            for (int i11 = 1; i11 < i10; i11++) {
                opacity = Drawable.resolveOpacity(opacity, drawableArr[i11].getOpacity());
            }
            this.f37416s = opacity;
            this.f37415r = true;
            return opacity;
        }

        public void growArray(int i10, int i11) {
            Drawable[] drawableArr = new Drawable[i11];
            Drawable[] drawableArr2 = this.f37404g;
            if (drawableArr2 != null) {
                System.arraycopy(drawableArr2, 0, drawableArr, 0, i10);
            }
            this.f37404g = drawableArr;
        }

        public final void h(Resources resources) {
            if (resources != null) {
                this.f37399b = resources;
                int iF = b.f(resources, this.f37400c);
                int i10 = this.f37400c;
                this.f37400c = iF;
                if (i10 != iF) {
                    this.f37410m = false;
                    this.f37407j = false;
                }
            }
        }

        public final boolean isConstantSize() {
            return this.f37409l;
        }

        public final boolean isStateful() {
            if (this.f37417t) {
                return this.f37418u;
            }
            b();
            int i10 = this.f37405h;
            Drawable[] drawableArr = this.f37404g;
            boolean z10 = false;
            int i11 = 0;
            while (true) {
                if (i11 >= i10) {
                    break;
                }
                if (drawableArr[i11].isStateful()) {
                    z10 = true;
                    break;
                }
                i11++;
            }
            this.f37418u = z10;
            this.f37417t = true;
            return z10;
        }

        public final void setConstantSize(boolean z10) {
            this.f37409l = z10;
        }

        public final void setEnterFadeDuration(int i10) {
            this.A = i10;
        }

        public final void setExitFadeDuration(int i10) {
            this.f37394B = i10;
        }

        public final void setVariablePadding(boolean z10) {
            this.f37406i = z10;
        }
    }

    public static int f(Resources resources, int i10) {
        if (resources != null) {
            i10 = resources.getDisplayMetrics().densityDpi;
        }
        if (i10 == 0) {
            return 160;
        }
        return i10;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0066 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(boolean r14) {
        /*
            r13 = this;
            r0 = 1
            r13.f37385f = r0
            long r1 = android.os.SystemClock.uptimeMillis()
            android.graphics.drawable.Drawable r3 = r13.f37382c
            r4 = 255(0xff, double:1.26E-321)
            r6 = 0
            r8 = 0
            if (r3 == 0) goto L36
            long r9 = r13.f37389j
            int r11 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r11 == 0) goto L38
            int r11 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r11 > 0) goto L22
            int r9 = r13.f37384e
            r3.setAlpha(r9)
            r13.f37389j = r6
            goto L38
        L22:
            long r9 = r9 - r1
            long r9 = r9 * r4
            int r9 = (int) r9
            p1.b$d r10 = r13.f37380a
            int r10 = r10.A
            int r9 = r9 / r10
            int r9 = 255 - r9
            int r10 = r13.f37384e
            int r9 = r9 * r10
            int r9 = r9 / 255
            r3.setAlpha(r9)
            r3 = r0
            goto L39
        L36:
            r13.f37389j = r6
        L38:
            r3 = r8
        L39:
            android.graphics.drawable.Drawable r9 = r13.f37383d
            if (r9 == 0) goto L61
            long r10 = r13.f37390k
            int r12 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r12 == 0) goto L63
            int r12 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r12 > 0) goto L50
            r9.setVisible(r8, r8)
            r0 = 0
            r13.f37383d = r0
            r13.f37390k = r6
            goto L63
        L50:
            long r10 = r10 - r1
            long r10 = r10 * r4
            int r3 = (int) r10
            p1.b$d r4 = r13.f37380a
            int r4 = r4.f37394B
            int r3 = r3 / r4
            int r4 = r13.f37384e
            int r3 = r3 * r4
            int r3 = r3 / 255
            r9.setAlpha(r3)
            goto L64
        L61:
            r13.f37390k = r6
        L63:
            r0 = r3
        L64:
            if (r14 == 0) goto L70
            if (r0 == 0) goto L70
            java.lang.Runnable r14 = r13.f37388i
            r3 = 16
            long r1 = r1 + r3
            r13.scheduleSelf(r14, r1)
        L70:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p1.b.a(boolean):void");
    }

    @Override // android.graphics.drawable.Drawable
    public void applyTheme(@NonNull Resources.Theme theme) {
        this.f37380a.a(theme);
    }

    public d b() {
        return this.f37380a;
    }

    public int c() {
        return this.f37386g;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        return this.f37380a.canApplyTheme();
    }

    public final void d(Drawable drawable) {
        if (this.f37391l == null) {
            this.f37391l = new c();
        }
        drawable.setCallback(this.f37391l.wrap(drawable.getCallback()));
        try {
            if (this.f37380a.A <= 0 && this.f37385f) {
                drawable.setAlpha(this.f37384e);
            }
            d dVar = this.f37380a;
            if (dVar.f37396E) {
                drawable.setColorFilter(dVar.f37395D);
            } else {
                if (dVar.f37397H) {
                    w4.a.setTintList(drawable, dVar.F);
                }
                d dVar2 = this.f37380a;
                if (dVar2.I) {
                    w4.a.setTintMode(drawable, dVar2.G);
                }
            }
            drawable.setVisible(isVisible(), true);
            drawable.setDither(this.f37380a.f37421x);
            drawable.setState(getState());
            drawable.setLevel(getLevel());
            drawable.setBounds(getBounds());
            w4.a.setLayoutDirection(drawable, w4.a.getLayoutDirection(this));
            w4.a.setAutoMirrored(drawable, this.f37380a.C);
            Rect rect = this.f37381b;
            if (rect != null) {
                w4.a.setHotspotBounds(drawable, rect.left, rect.top, rect.right, rect.bottom);
            }
            drawable.setCallback(this.f37391l.unwrap());
        } catch (Throwable th2) {
            drawable.setCallback(this.f37391l.unwrap());
            throw th2;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Drawable drawable = this.f37382c;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        Drawable drawable2 = this.f37383d;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
    }

    public final boolean e() {
        return isAutoMirrored() && w4.a.getLayoutDirection(this) == 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean g(int r10) {
        /*
            r9 = this;
            int r0 = r9.f37386g
            r1 = 0
            if (r10 != r0) goto L6
            return r1
        L6:
            long r2 = android.os.SystemClock.uptimeMillis()
            p1.b$d r0 = r9.f37380a
            int r0 = r0.f37394B
            r4 = 0
            r5 = 0
            if (r0 <= 0) goto L2e
            android.graphics.drawable.Drawable r0 = r9.f37383d
            if (r0 == 0) goto L1a
            r0.setVisible(r1, r1)
        L1a:
            android.graphics.drawable.Drawable r0 = r9.f37382c
            if (r0 == 0) goto L29
            r9.f37383d = r0
            p1.b$d r0 = r9.f37380a
            int r0 = r0.f37394B
            long r0 = (long) r0
            long r0 = r0 + r2
            r9.f37390k = r0
            goto L35
        L29:
            r9.f37383d = r4
            r9.f37390k = r5
            goto L35
        L2e:
            android.graphics.drawable.Drawable r0 = r9.f37382c
            if (r0 == 0) goto L35
            r0.setVisible(r1, r1)
        L35:
            if (r10 < 0) goto L55
            p1.b$d r0 = r9.f37380a
            int r1 = r0.f37405h
            if (r10 >= r1) goto L55
            android.graphics.drawable.Drawable r0 = r0.getChild(r10)
            r9.f37382c = r0
            r9.f37386g = r10
            if (r0 == 0) goto L5a
            p1.b$d r10 = r9.f37380a
            int r10 = r10.A
            if (r10 <= 0) goto L51
            long r7 = (long) r10
            long r2 = r2 + r7
            r9.f37389j = r2
        L51:
            r9.d(r0)
            goto L5a
        L55:
            r9.f37382c = r4
            r10 = -1
            r9.f37386g = r10
        L5a:
            long r0 = r9.f37389j
            int r10 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            r0 = 1
            if (r10 != 0) goto L67
            long r1 = r9.f37390k
            int r10 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r10 == 0) goto L79
        L67:
            java.lang.Runnable r10 = r9.f37388i
            if (r10 != 0) goto L73
            p1.b$a r10 = new p1.b$a
            r10.<init>()
            r9.f37388i = r10
            goto L76
        L73:
            r9.unscheduleSelf(r10)
        L76:
            r9.a(r0)
        L79:
            r9.invalidateSelf()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p1.b.g(int):boolean");
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f37384e;
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.f37380a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (!this.f37380a.canConstantState()) {
            return null;
        }
        this.f37380a.f37401d = getChangingConfigurations();
        return this.f37380a;
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public Drawable getCurrent() {
        return this.f37382c;
    }

    @Override // android.graphics.drawable.Drawable
    public void getHotspotBounds(@NonNull Rect rect) {
        Rect rect2 = this.f37381b;
        if (rect2 != null) {
            rect.set(rect2);
        } else {
            super.getHotspotBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.f37380a.isConstantSize()) {
            return this.f37380a.getConstantHeight();
        }
        Drawable drawable = this.f37382c;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.f37380a.isConstantSize()) {
            return this.f37380a.getConstantWidth();
        }
        Drawable drawable = this.f37382c;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        if (this.f37380a.isConstantSize()) {
            return this.f37380a.getConstantMinimumHeight();
        }
        Drawable drawable = this.f37382c;
        if (drawable != null) {
            return drawable.getMinimumHeight();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        if (this.f37380a.isConstantSize()) {
            return this.f37380a.getConstantMinimumWidth();
        }
        Drawable drawable = this.f37382c;
        if (drawable != null) {
            return drawable.getMinimumWidth();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f37382c;
        if (drawable == null || !drawable.isVisible()) {
            return -2;
        }
        return this.f37380a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(@NonNull Outline outline) {
        Drawable drawable = this.f37382c;
        if (drawable != null) {
            C0522b.getOutline(drawable, outline);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(@NonNull Rect rect) {
        boolean padding;
        Rect constantPadding = this.f37380a.getConstantPadding();
        if (constantPadding != null) {
            rect.set(constantPadding);
            padding = (constantPadding.right | ((constantPadding.left | constantPadding.top) | constantPadding.bottom)) != 0;
        } else {
            Drawable drawable = this.f37382c;
            padding = drawable != null ? drawable.getPadding(rect) : super.getPadding(rect);
        }
        if (e()) {
            int i10 = rect.left;
            rect.left = rect.right;
            rect.right = i10;
        }
        return padding;
    }

    public void h(d dVar) {
        this.f37380a = dVar;
        int i10 = this.f37386g;
        if (i10 >= 0) {
            Drawable child = dVar.getChild(i10);
            this.f37382c = child;
            if (child != null) {
                d(child);
            }
        }
        this.f37383d = null;
    }

    public final void i(Resources resources) {
        this.f37380a.h(resources);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@NonNull Drawable drawable) {
        d dVar = this.f37380a;
        if (dVar != null) {
            dVar.d();
        }
        if (drawable != this.f37382c || getCallback() == null) {
            return;
        }
        getCallback().invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return this.f37380a.C;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.f37380a.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        boolean z10;
        Drawable drawable = this.f37383d;
        boolean z11 = true;
        if (drawable != null) {
            drawable.jumpToCurrentState();
            this.f37383d = null;
            z10 = true;
        } else {
            z10 = false;
        }
        Drawable drawable2 = this.f37382c;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
            if (this.f37385f) {
                this.f37382c.setAlpha(this.f37384e);
            }
        }
        if (this.f37390k != 0) {
            this.f37390k = 0L;
            z10 = true;
        }
        if (this.f37389j != 0) {
            this.f37389j = 0L;
        } else {
            z11 = z10;
        }
        if (z11) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f37387h && super.mutate() == this) {
            d dVarB = b();
            dVarB.e();
            h(dVarB);
            this.f37387h = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.f37383d;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        Drawable drawable2 = this.f37382c;
        if (drawable2 != null) {
            drawable2.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i10) {
        return this.f37380a.g(i10, c());
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i10) {
        Drawable drawable = this.f37383d;
        if (drawable != null) {
            return drawable.setLevel(i10);
        }
        Drawable drawable2 = this.f37382c;
        if (drawable2 != null) {
            return drawable2.setLevel(i10);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(@NonNull int[] iArr) {
        Drawable drawable = this.f37383d;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        Drawable drawable2 = this.f37382c;
        if (drawable2 != null) {
            return drawable2.setState(iArr);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j10) {
        if (drawable != this.f37382c || getCallback() == null) {
            return;
        }
        getCallback().scheduleDrawable(this, runnable, j10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (this.f37385f && this.f37384e == i10) {
            return;
        }
        this.f37385f = true;
        this.f37384e = i10;
        Drawable drawable = this.f37382c;
        if (drawable != null) {
            if (this.f37389j == 0) {
                drawable.setAlpha(i10);
            } else {
                a(false);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z10) {
        d dVar = this.f37380a;
        if (dVar.C != z10) {
            dVar.C = z10;
            Drawable drawable = this.f37382c;
            if (drawable != null) {
                w4.a.setAutoMirrored(drawable, z10);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        d dVar = this.f37380a;
        dVar.f37396E = true;
        if (dVar.f37395D != colorFilter) {
            dVar.f37395D = colorFilter;
            Drawable drawable = this.f37382c;
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z10) {
        d dVar = this.f37380a;
        if (dVar.f37421x != z10) {
            dVar.f37421x = z10;
            Drawable drawable = this.f37382c;
            if (drawable != null) {
                drawable.setDither(z10);
            }
        }
    }

    public void setEnterFadeDuration(int i10) {
        this.f37380a.A = i10;
    }

    public void setExitFadeDuration(int i10) {
        this.f37380a.f37394B = i10;
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f10, float f11) {
        Drawable drawable = this.f37382c;
        if (drawable != null) {
            w4.a.setHotspot(drawable, f10, f11);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspotBounds(int i10, int i11, int i12, int i13) {
        Rect rect = this.f37381b;
        if (rect == null) {
            this.f37381b = new Rect(i10, i11, i12, i13);
        } else {
            rect.set(i10, i11, i12, i13);
        }
        Drawable drawable = this.f37382c;
        if (drawable != null) {
            w4.a.setHotspotBounds(drawable, i10, i11, i12, i13);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i10) {
        setTintList(ColorStateList.valueOf(i10));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        d dVar = this.f37380a;
        dVar.f37397H = true;
        if (dVar.F != colorStateList) {
            dVar.F = colorStateList;
            w4.a.setTintList(this.f37382c, colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(@NonNull PorterDuff.Mode mode) {
        d dVar = this.f37380a;
        dVar.I = true;
        if (dVar.G != mode) {
            dVar.G = mode;
            w4.a.setTintMode(this.f37382c, mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        boolean visible = super.setVisible(z10, z11);
        Drawable drawable = this.f37383d;
        if (drawable != null) {
            drawable.setVisible(z10, z11);
        }
        Drawable drawable2 = this.f37382c;
        if (drawable2 != null) {
            drawable2.setVisible(z10, z11);
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
        if (drawable != this.f37382c || getCallback() == null) {
            return;
        }
        getCallback().unscheduleDrawable(this, runnable);
    }

    public static class c implements Drawable.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Drawable.Callback f37393a;

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j10) {
            Drawable.Callback callback = this.f37393a;
            if (callback != null) {
                callback.scheduleDrawable(drawable, runnable, j10);
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
            Drawable.Callback callback = this.f37393a;
            if (callback != null) {
                callback.unscheduleDrawable(drawable, runnable);
            }
        }

        public Drawable.Callback unwrap() {
            Drawable.Callback callback = this.f37393a;
            this.f37393a = null;
            return callback;
        }

        public c wrap(Drawable.Callback callback) {
            this.f37393a = callback;
            return this;
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(@NonNull Drawable drawable) {
        }
    }
}
