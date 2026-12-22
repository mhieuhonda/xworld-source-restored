package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import androidx.annotation.NonNull;
import androidx.appcompat.resources.R$drawable;
import androidx.core.content.ContextCompat;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class e0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static e0 f1393i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakHashMap f1395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.collection.l0 f1396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.collection.m0 f1397c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final WeakHashMap f1398d = new WeakHashMap(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TypedValue f1399e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1400f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public f f1401g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final PorterDuff.Mode f1392h = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final c f1394j = new c(6);

    public static class a implements e {
        @Override // androidx.appcompat.widget.e0.e
        public Drawable createFromXmlInner(@NonNull Context context, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return p1.a.createFromXmlInner(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e10) {
                Log.e("AsldcInflateDelegate", "Exception while inflating <animated-selector>", e10);
                return null;
            }
        }
    }

    public static class b implements e {
        @Override // androidx.appcompat.widget.e0.e
        public Drawable createFromXmlInner(@NonNull Context context, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return androidx.vectordrawable.graphics.drawable.c.createFromXmlInner(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e10) {
                Log.e("AvdcInflateDelegate", "Exception while inflating <animated-vector>", e10);
                return null;
            }
        }
    }

    public static class c extends androidx.collection.t {
        public c(int i10) {
            super(i10);
        }

        public static int b(int i10, PorterDuff.Mode mode) {
            return ((i10 + 31) * 31) + mode.hashCode();
        }

        public PorterDuffColorFilter c(int i10, PorterDuff.Mode mode) {
            return (PorterDuffColorFilter) get(Integer.valueOf(b(i10, mode)));
        }

        public PorterDuffColorFilter d(int i10, PorterDuff.Mode mode, PorterDuffColorFilter porterDuffColorFilter) {
            return (PorterDuffColorFilter) put(Integer.valueOf(b(i10, mode)), porterDuffColorFilter);
        }
    }

    public static class d implements e {
        @Override // androidx.appcompat.widget.e0.e
        public Drawable createFromXmlInner(@NonNull Context context, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, Resources.Theme theme) {
            String classAttribute = attributeSet.getClassAttribute();
            if (classAttribute != null) {
                try {
                    Drawable drawable = (Drawable) d.class.getClassLoader().loadClass(classAttribute).asSubclass(Drawable.class).getDeclaredConstructor(null).newInstance(null);
                    q1.a.inflate(drawable, context.getResources(), xmlPullParser, attributeSet, theme);
                    return drawable;
                } catch (Exception e10) {
                    Log.e("DrawableDelegate", "Exception while inflating <drawable>", e10);
                }
            }
            return null;
        }
    }

    public interface e {
        Drawable createFromXmlInner(@NonNull Context context, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, Resources.Theme theme);
    }

    public interface f {
        Drawable createDrawableFor(@NonNull e0 e0Var, @NonNull Context context, int i10);

        ColorStateList getTintListForDrawableRes(@NonNull Context context, int i10);

        PorterDuff.Mode getTintModeForDrawableRes(int i10);

        boolean tintDrawable(@NonNull Context context, int i10, @NonNull Drawable drawable);

        boolean tintDrawableUsingColorFilter(@NonNull Context context, int i10, @NonNull Drawable drawable);
    }

    public static class g implements e {
        @Override // androidx.appcompat.widget.e0.e
        public Drawable createFromXmlInner(@NonNull Context context, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return androidx.vectordrawable.graphics.drawable.h.createFromXmlInner(context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e10) {
                Log.e("VdcInflateDelegate", "Exception while inflating <vector>", e10);
                return null;
            }
        }
    }

    public static long e(TypedValue typedValue) {
        return (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
    }

    public static PorterDuffColorFilter g(ColorStateList colorStateList, PorterDuff.Mode mode, int[] iArr) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return getPorterDuffColorFilter(colorStateList.getColorForState(iArr, 0), mode);
    }

    public static synchronized e0 get() {
        try {
            if (f1393i == null) {
                e0 e0Var = new e0();
                f1393i = e0Var;
                m(e0Var);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f1393i;
    }

    public static synchronized PorterDuffColorFilter getPorterDuffColorFilter(int i10, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterC;
        c cVar = f1394j;
        porterDuffColorFilterC = cVar.c(i10, mode);
        if (porterDuffColorFilterC == null) {
            porterDuffColorFilterC = new PorterDuffColorFilter(i10, mode);
            cVar.d(i10, mode, porterDuffColorFilterC);
        }
        return porterDuffColorFilterC;
    }

    public static void m(e0 e0Var) {
        if (Build.VERSION.SDK_INT < 24) {
            e0Var.a("vector", new g());
            e0Var.a("animated-vector", new b());
            e0Var.a("animated-selector", new a());
            e0Var.a("drawable", new d());
        }
    }

    public static boolean n(Drawable drawable) {
        return (drawable instanceof androidx.vectordrawable.graphics.drawable.h) || "android.graphics.drawable.VectorDrawable".equals(drawable.getClass().getName());
    }

    public static void r(Drawable drawable, k0 k0Var, int[] iArr) {
        int[] state = drawable.getState();
        if (drawable.mutate() == drawable) {
            if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
                drawable.setState(new int[0]);
                drawable.setState(state);
            }
            boolean z10 = k0Var.mHasTintList;
            if (z10 || k0Var.mHasTintMode) {
                drawable.setColorFilter(g(z10 ? k0Var.mTintList : null, k0Var.mHasTintMode ? k0Var.mTintMode : f1392h, iArr));
            } else {
                drawable.clearColorFilter();
            }
            if (Build.VERSION.SDK_INT <= 23) {
                drawable.invalidateSelf();
            }
        }
    }

    public final void a(String str, e eVar) {
        if (this.f1396b == null) {
            this.f1396b = new androidx.collection.l0();
        }
        this.f1396b.put(str, eVar);
    }

    public final synchronized boolean b(Context context, long j10, Drawable drawable) {
        try {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState == null) {
                return false;
            }
            androidx.collection.r rVar = (androidx.collection.r) this.f1398d.get(context);
            if (rVar == null) {
                rVar = new androidx.collection.r();
                this.f1398d.put(context, rVar);
            }
            rVar.put(j10, new WeakReference(constantState));
            return true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void c(Context context, int i10, ColorStateList colorStateList) {
        if (this.f1395a == null) {
            this.f1395a = new WeakHashMap();
        }
        androidx.collection.m0 m0Var = (androidx.collection.m0) this.f1395a.get(context);
        if (m0Var == null) {
            m0Var = new androidx.collection.m0();
            this.f1395a.put(context, m0Var);
        }
        m0Var.append(i10, colorStateList);
    }

    public final void d(Context context) {
        if (this.f1400f) {
            return;
        }
        this.f1400f = true;
        Drawable drawable = getDrawable(context, R$drawable.abc_vector_test);
        if (drawable == null || !n(drawable)) {
            this.f1400f = false;
            throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
        }
    }

    public final Drawable f(Context context, int i10) {
        if (this.f1399e == null) {
            this.f1399e = new TypedValue();
        }
        TypedValue typedValue = this.f1399e;
        context.getResources().getValue(i10, typedValue, true);
        long jE = e(typedValue);
        Drawable drawableH = h(context, jE);
        if (drawableH != null) {
            return drawableH;
        }
        f fVar = this.f1401g;
        Drawable drawableCreateDrawableFor = fVar == null ? null : fVar.createDrawableFor(this, context, i10);
        if (drawableCreateDrawableFor != null) {
            drawableCreateDrawableFor.setChangingConfigurations(typedValue.changingConfigurations);
            b(context, jE, drawableCreateDrawableFor);
        }
        return drawableCreateDrawableFor;
    }

    public synchronized Drawable getDrawable(@NonNull Context context, int i10) {
        return i(context, i10, false);
    }

    public final synchronized Drawable h(Context context, long j10) {
        androidx.collection.r rVar = (androidx.collection.r) this.f1398d.get(context);
        if (rVar == null) {
            return null;
        }
        WeakReference weakReference = (WeakReference) rVar.get(j10);
        if (weakReference != null) {
            Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            rVar.remove(j10);
        }
        return null;
    }

    public synchronized Drawable i(Context context, int i10, boolean z10) {
        Drawable drawableO;
        try {
            d(context);
            drawableO = o(context, i10);
            if (drawableO == null) {
                drawableO = f(context, i10);
            }
            if (drawableO == null) {
                drawableO = ContextCompat.getDrawable(context, i10);
            }
            if (drawableO != null) {
                drawableO = q(context, i10, z10, drawableO);
            }
            if (drawableO != null) {
                z.a(drawableO);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return drawableO;
    }

    public synchronized ColorStateList j(Context context, int i10) {
        ColorStateList colorStateListK;
        colorStateListK = k(context, i10);
        if (colorStateListK == null) {
            f fVar = this.f1401g;
            colorStateListK = fVar == null ? null : fVar.getTintListForDrawableRes(context, i10);
            if (colorStateListK != null) {
                c(context, i10, colorStateListK);
            }
        }
        return colorStateListK;
    }

    public final ColorStateList k(Context context, int i10) {
        androidx.collection.m0 m0Var;
        WeakHashMap weakHashMap = this.f1395a;
        if (weakHashMap == null || (m0Var = (androidx.collection.m0) weakHashMap.get(context)) == null) {
            return null;
        }
        return (ColorStateList) m0Var.get(i10);
    }

    public PorterDuff.Mode l(int i10) {
        f fVar = this.f1401g;
        if (fVar == null) {
            return null;
        }
        return fVar.getTintModeForDrawableRes(i10);
    }

    public final Drawable o(Context context, int i10) {
        int next;
        androidx.collection.l0 l0Var = this.f1396b;
        if (l0Var == null || l0Var.isEmpty()) {
            return null;
        }
        androidx.collection.m0 m0Var = this.f1397c;
        if (m0Var != null) {
            String str = (String) m0Var.get(i10);
            if ("appcompat_skip_skip".equals(str) || (str != null && this.f1396b.get(str) == null)) {
                return null;
            }
        } else {
            this.f1397c = new androidx.collection.m0();
        }
        if (this.f1399e == null) {
            this.f1399e = new TypedValue();
        }
        TypedValue typedValue = this.f1399e;
        Resources resources = context.getResources();
        resources.getValue(i10, typedValue, true);
        long jE = e(typedValue);
        Drawable drawableH = h(context, jE);
        if (drawableH != null) {
            return drawableH;
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence != null && charSequence.toString().endsWith(".xml")) {
            try {
                XmlResourceParser xml = resources.getXml(i10);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                String name = xml.getName();
                this.f1397c.append(i10, name);
                e eVar = (e) this.f1396b.get(name);
                if (eVar != null) {
                    drawableH = eVar.createFromXmlInner(context, xml, attributeSetAsAttributeSet, context.getTheme());
                }
                if (drawableH != null) {
                    drawableH.setChangingConfigurations(typedValue.changingConfigurations);
                    b(context, jE, drawableH);
                }
            } catch (Exception e10) {
                Log.e("ResourceManagerInternal", "Exception while inflating drawable", e10);
            }
        }
        if (drawableH == null) {
            this.f1397c.append(i10, "appcompat_skip_skip");
        }
        return drawableH;
    }

    public synchronized void onConfigurationChanged(@NonNull Context context) {
        androidx.collection.r rVar = (androidx.collection.r) this.f1398d.get(context);
        if (rVar != null) {
            rVar.clear();
        }
    }

    public synchronized Drawable p(Context context, w0 w0Var, int i10) {
        try {
            Drawable drawableO = o(context, i10);
            if (drawableO == null) {
                drawableO = w0Var.a(i10);
            }
            if (drawableO == null) {
                return null;
            }
            return q(context, i10, false, drawableO);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final Drawable q(Context context, int i10, boolean z10, Drawable drawable) {
        ColorStateList colorStateListJ = j(context, i10);
        if (colorStateListJ != null) {
            Drawable drawableWrap = w4.a.wrap(drawable.mutate());
            w4.a.setTintList(drawableWrap, colorStateListJ);
            PorterDuff.Mode modeL = l(i10);
            if (modeL != null) {
                w4.a.setTintMode(drawableWrap, modeL);
            }
            return drawableWrap;
        }
        f fVar = this.f1401g;
        if ((fVar == null || !fVar.tintDrawable(context, i10, drawable)) && !s(context, i10, drawable) && z10) {
            return null;
        }
        return drawable;
    }

    public boolean s(Context context, int i10, Drawable drawable) {
        f fVar = this.f1401g;
        return fVar != null && fVar.tintDrawableUsingColorFilter(context, i10, drawable);
    }

    public synchronized void setHooks(f fVar) {
        this.f1401g = fVar;
    }
}
