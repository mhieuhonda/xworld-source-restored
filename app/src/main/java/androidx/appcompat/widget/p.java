package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.R$styleable;
import androidx.core.view.q1;
import java.lang.ref.WeakReference;
import java.util.Locale;
import v4.h;

/* JADX INFO: loaded from: classes.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f1476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k0 f1477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public k0 f1478c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k0 f1479d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public k0 f1480e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public k0 f1481f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public k0 f1482g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public k0 f1483h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final q f1484i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1485j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1486k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Typeface f1487l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1488m;

    public class a extends h.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f1489a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f1490b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ WeakReference f1491c;

        public a(int i10, int i11, WeakReference weakReference) {
            this.f1489a = i10;
            this.f1490b = i11;
            this.f1491c = weakReference;
        }

        @Override // v4.h.f
        public void onFontRetrievalFailed(int i10) {
        }

        @Override // v4.h.f
        public void onFontRetrieved(@NonNull Typeface typeface) {
            int i10;
            if (Build.VERSION.SDK_INT >= 28 && (i10 = this.f1489a) != -1) {
                typeface = f.a(typeface, i10, (this.f1490b & 2) != 0);
            }
            p.this.n(this.f1491c, typeface);
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ TextView f1493a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Typeface f1494b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f1495c;

        public b(TextView textView, Typeface typeface, int i10) {
            this.f1493a = textView;
            this.f1494b = typeface;
            this.f1495c = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f1493a.setTypeface(this.f1494b, this.f1495c);
        }
    }

    public static class c {
        public static Locale a(String str) {
            return Locale.forLanguageTag(str);
        }
    }

    public static class d {
        public static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }

        public static void b(TextView textView, LocaleList localeList) {
            textView.setTextLocales(localeList);
        }
    }

    public static class e {
        public static int a(TextView textView) {
            return textView.getAutoSizeStepGranularity();
        }

        public static void b(TextView textView, int i10, int i11, int i12, int i13) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i10, i11, i12, i13);
        }

        public static void c(TextView textView, int[] iArr, int i10) {
            textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i10);
        }

        public static boolean d(TextView textView, String str) {
            return textView.setFontVariationSettings(str);
        }
    }

    public static class f {
        public static Typeface a(Typeface typeface, int i10, boolean z10) {
            return Typeface.create(typeface, i10, z10);
        }
    }

    public p(TextView textView) {
        this.f1476a = textView;
        this.f1484i = new q(textView);
    }

    public static k0 d(Context context, androidx.appcompat.widget.f fVar, int i10) {
        ColorStateList colorStateListC = fVar.c(context, i10);
        if (colorStateListC == null) {
            return null;
        }
        k0 k0Var = new k0();
        k0Var.mHasTintList = true;
        k0Var.mTintList = colorStateListC;
        return k0Var;
    }

    public void A(int i10, float f10) {
        if (x0.f1559c || l()) {
            return;
        }
        B(i10, f10);
    }

    public final void B(int i10, float f10) {
        this.f1484i.t(i10, f10);
    }

    public final void C(Context context, m0 m0Var) {
        String string;
        this.f1485j = m0Var.getInt(R$styleable.TextAppearance_android_textStyle, this.f1485j);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 28) {
            int i11 = m0Var.getInt(R$styleable.TextAppearance_android_textFontWeight, -1);
            this.f1486k = i11;
            if (i11 != -1) {
                this.f1485j &= 2;
            }
        }
        if (!m0Var.hasValue(R$styleable.TextAppearance_android_fontFamily) && !m0Var.hasValue(R$styleable.TextAppearance_fontFamily)) {
            if (m0Var.hasValue(R$styleable.TextAppearance_android_typeface)) {
                this.f1488m = false;
                int i12 = m0Var.getInt(R$styleable.TextAppearance_android_typeface, 1);
                if (i12 == 1) {
                    this.f1487l = Typeface.SANS_SERIF;
                    return;
                } else if (i12 == 2) {
                    this.f1487l = Typeface.SERIF;
                    return;
                } else {
                    if (i12 != 3) {
                        return;
                    }
                    this.f1487l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.f1487l = null;
        int i13 = m0Var.hasValue(R$styleable.TextAppearance_fontFamily) ? R$styleable.TextAppearance_fontFamily : R$styleable.TextAppearance_android_fontFamily;
        int i14 = this.f1486k;
        int i15 = this.f1485j;
        if (!context.isRestricted()) {
            try {
                Typeface font = m0Var.getFont(i13, this.f1485j, new a(i14, i15, new WeakReference(this.f1476a)));
                if (font != null) {
                    if (i10 < 28 || this.f1486k == -1) {
                        this.f1487l = font;
                    } else {
                        this.f1487l = f.a(Typeface.create(font, 0), this.f1486k, (this.f1485j & 2) != 0);
                    }
                }
                this.f1488m = this.f1487l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f1487l != null || (string = m0Var.getString(i13)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.f1486k == -1) {
            this.f1487l = Typeface.create(string, this.f1485j);
        } else {
            this.f1487l = f.a(Typeface.create(string, 0), this.f1486k, (this.f1485j & 2) != 0);
        }
    }

    public final void a(Drawable drawable, k0 k0Var) {
        if (drawable == null || k0Var == null) {
            return;
        }
        androidx.appcompat.widget.f.d(drawable, k0Var, this.f1476a.getDrawableState());
    }

    public void b() {
        if (this.f1477b != null || this.f1478c != null || this.f1479d != null || this.f1480e != null) {
            Drawable[] compoundDrawables = this.f1476a.getCompoundDrawables();
            a(compoundDrawables[0], this.f1477b);
            a(compoundDrawables[1], this.f1478c);
            a(compoundDrawables[2], this.f1479d);
            a(compoundDrawables[3], this.f1480e);
        }
        if (this.f1481f == null && this.f1482g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = this.f1476a.getCompoundDrawablesRelative();
        a(compoundDrawablesRelative[0], this.f1481f);
        a(compoundDrawablesRelative[2], this.f1482g);
    }

    public void c() {
        this.f1484i.a();
    }

    public int e() {
        return this.f1484i.f();
    }

    public int f() {
        return this.f1484i.g();
    }

    public int g() {
        return this.f1484i.h();
    }

    public int[] h() {
        return this.f1484i.i();
    }

    public int i() {
        return this.f1484i.j();
    }

    public ColorStateList j() {
        k0 k0Var = this.f1483h;
        if (k0Var != null) {
            return k0Var.mTintList;
        }
        return null;
    }

    public PorterDuff.Mode k() {
        k0 k0Var = this.f1483h;
        if (k0Var != null) {
            return k0Var.mTintMode;
        }
        return null;
    }

    public boolean l() {
        return this.f1484i.n();
    }

    public void m(AttributeSet attributeSet, int i10) {
        boolean z10;
        boolean z11;
        String string;
        String string2;
        boolean z12;
        int unitFromComplexDimension;
        float dimensionPixelSize;
        Context context = this.f1476a.getContext();
        androidx.appcompat.widget.f fVar = androidx.appcompat.widget.f.get();
        m0 m0VarObtainStyledAttributes = m0.obtainStyledAttributes(context, attributeSet, R$styleable.AppCompatTextHelper, i10, 0);
        TextView textView = this.f1476a;
        q1.saveAttributeDataForStyleable(textView, textView.getContext(), R$styleable.AppCompatTextHelper, attributeSet, m0VarObtainStyledAttributes.getWrappedTypeArray(), i10, 0);
        int resourceId = m0VarObtainStyledAttributes.getResourceId(R$styleable.AppCompatTextHelper_android_textAppearance, -1);
        if (m0VarObtainStyledAttributes.hasValue(R$styleable.AppCompatTextHelper_android_drawableLeft)) {
            this.f1477b = d(context, fVar, m0VarObtainStyledAttributes.getResourceId(R$styleable.AppCompatTextHelper_android_drawableLeft, 0));
        }
        if (m0VarObtainStyledAttributes.hasValue(R$styleable.AppCompatTextHelper_android_drawableTop)) {
            this.f1478c = d(context, fVar, m0VarObtainStyledAttributes.getResourceId(R$styleable.AppCompatTextHelper_android_drawableTop, 0));
        }
        if (m0VarObtainStyledAttributes.hasValue(R$styleable.AppCompatTextHelper_android_drawableRight)) {
            this.f1479d = d(context, fVar, m0VarObtainStyledAttributes.getResourceId(R$styleable.AppCompatTextHelper_android_drawableRight, 0));
        }
        if (m0VarObtainStyledAttributes.hasValue(R$styleable.AppCompatTextHelper_android_drawableBottom)) {
            this.f1480e = d(context, fVar, m0VarObtainStyledAttributes.getResourceId(R$styleable.AppCompatTextHelper_android_drawableBottom, 0));
        }
        if (m0VarObtainStyledAttributes.hasValue(R$styleable.AppCompatTextHelper_android_drawableStart)) {
            this.f1481f = d(context, fVar, m0VarObtainStyledAttributes.getResourceId(R$styleable.AppCompatTextHelper_android_drawableStart, 0));
        }
        if (m0VarObtainStyledAttributes.hasValue(R$styleable.AppCompatTextHelper_android_drawableEnd)) {
            this.f1482g = d(context, fVar, m0VarObtainStyledAttributes.getResourceId(R$styleable.AppCompatTextHelper_android_drawableEnd, 0));
        }
        m0VarObtainStyledAttributes.recycle();
        boolean z13 = this.f1476a.getTransformationMethod() instanceof PasswordTransformationMethod;
        if (resourceId != -1) {
            m0 m0VarObtainStyledAttributes2 = m0.obtainStyledAttributes(context, resourceId, R$styleable.TextAppearance);
            if (z13 || !m0VarObtainStyledAttributes2.hasValue(R$styleable.TextAppearance_textAllCaps)) {
                z10 = false;
                z11 = false;
            } else {
                z10 = m0VarObtainStyledAttributes2.getBoolean(R$styleable.TextAppearance_textAllCaps, false);
                z11 = true;
            }
            C(context, m0VarObtainStyledAttributes2);
            int i11 = Build.VERSION.SDK_INT;
            string2 = m0VarObtainStyledAttributes2.hasValue(R$styleable.TextAppearance_textLocale) ? m0VarObtainStyledAttributes2.getString(R$styleable.TextAppearance_textLocale) : null;
            string = (i11 < 26 || !m0VarObtainStyledAttributes2.hasValue(R$styleable.TextAppearance_fontVariationSettings)) ? null : m0VarObtainStyledAttributes2.getString(R$styleable.TextAppearance_fontVariationSettings);
            m0VarObtainStyledAttributes2.recycle();
        } else {
            z10 = false;
            z11 = false;
            string = null;
            string2 = null;
        }
        m0 m0VarObtainStyledAttributes3 = m0.obtainStyledAttributes(context, attributeSet, R$styleable.TextAppearance, i10, 0);
        if (z13 || !m0VarObtainStyledAttributes3.hasValue(R$styleable.TextAppearance_textAllCaps)) {
            z12 = z11;
        } else {
            z10 = m0VarObtainStyledAttributes3.getBoolean(R$styleable.TextAppearance_textAllCaps, false);
            z12 = true;
        }
        int i12 = Build.VERSION.SDK_INT;
        if (m0VarObtainStyledAttributes3.hasValue(R$styleable.TextAppearance_textLocale)) {
            string2 = m0VarObtainStyledAttributes3.getString(R$styleable.TextAppearance_textLocale);
        }
        if (i12 >= 26 && m0VarObtainStyledAttributes3.hasValue(R$styleable.TextAppearance_fontVariationSettings)) {
            string = m0VarObtainStyledAttributes3.getString(R$styleable.TextAppearance_fontVariationSettings);
        }
        if (i12 >= 28 && m0VarObtainStyledAttributes3.hasValue(R$styleable.TextAppearance_android_textSize) && m0VarObtainStyledAttributes3.getDimensionPixelSize(R$styleable.TextAppearance_android_textSize, -1) == 0) {
            this.f1476a.setTextSize(0, 0.0f);
        }
        C(context, m0VarObtainStyledAttributes3);
        m0VarObtainStyledAttributes3.recycle();
        if (!z13 && z12) {
            s(z10);
        }
        Typeface typeface = this.f1487l;
        if (typeface != null) {
            if (this.f1486k == -1) {
                this.f1476a.setTypeface(typeface, this.f1485j);
            } else {
                this.f1476a.setTypeface(typeface);
            }
        }
        if (string != null) {
            e.d(this.f1476a, string);
        }
        if (string2 != null) {
            if (i12 >= 24) {
                d.b(this.f1476a, d.a(string2));
            } else {
                this.f1476a.setTextLocale(c.a(string2.split(",")[0]));
            }
        }
        this.f1484i.o(attributeSet, i10);
        if (x0.f1559c && this.f1484i.j() != 0) {
            int[] iArrI = this.f1484i.i();
            if (iArrI.length > 0) {
                if (e.a(this.f1476a) != -1.0f) {
                    e.b(this.f1476a, this.f1484i.g(), this.f1484i.f(), this.f1484i.h(), 0);
                } else {
                    e.c(this.f1476a, iArrI, 0);
                }
            }
        }
        m0 m0VarObtainStyledAttributes4 = m0.obtainStyledAttributes(context, attributeSet, R$styleable.AppCompatTextView);
        int resourceId2 = m0VarObtainStyledAttributes4.getResourceId(R$styleable.AppCompatTextView_drawableLeftCompat, -1);
        Drawable drawable = resourceId2 != -1 ? fVar.getDrawable(context, resourceId2) : null;
        int resourceId3 = m0VarObtainStyledAttributes4.getResourceId(R$styleable.AppCompatTextView_drawableTopCompat, -1);
        Drawable drawable2 = resourceId3 != -1 ? fVar.getDrawable(context, resourceId3) : null;
        int resourceId4 = m0VarObtainStyledAttributes4.getResourceId(R$styleable.AppCompatTextView_drawableRightCompat, -1);
        Drawable drawable3 = resourceId4 != -1 ? fVar.getDrawable(context, resourceId4) : null;
        int resourceId5 = m0VarObtainStyledAttributes4.getResourceId(R$styleable.AppCompatTextView_drawableBottomCompat, -1);
        Drawable drawable4 = resourceId5 != -1 ? fVar.getDrawable(context, resourceId5) : null;
        int resourceId6 = m0VarObtainStyledAttributes4.getResourceId(R$styleable.AppCompatTextView_drawableStartCompat, -1);
        Drawable drawable5 = resourceId6 != -1 ? fVar.getDrawable(context, resourceId6) : null;
        int resourceId7 = m0VarObtainStyledAttributes4.getResourceId(R$styleable.AppCompatTextView_drawableEndCompat, -1);
        y(drawable, drawable2, drawable3, drawable4, drawable5, resourceId7 != -1 ? fVar.getDrawable(context, resourceId7) : null);
        if (m0VarObtainStyledAttributes4.hasValue(R$styleable.AppCompatTextView_drawableTint)) {
            androidx.core.widget.n.setCompoundDrawableTintList(this.f1476a, m0VarObtainStyledAttributes4.getColorStateList(R$styleable.AppCompatTextView_drawableTint));
        }
        if (m0VarObtainStyledAttributes4.hasValue(R$styleable.AppCompatTextView_drawableTintMode)) {
            androidx.core.widget.n.setCompoundDrawableTintMode(this.f1476a, z.parseTintMode(m0VarObtainStyledAttributes4.getInt(R$styleable.AppCompatTextView_drawableTintMode, -1), null));
        }
        int dimensionPixelSize2 = m0VarObtainStyledAttributes4.getDimensionPixelSize(R$styleable.AppCompatTextView_firstBaselineToTopHeight, -1);
        int dimensionPixelSize3 = m0VarObtainStyledAttributes4.getDimensionPixelSize(R$styleable.AppCompatTextView_lastBaselineToBottomHeight, -1);
        if (m0VarObtainStyledAttributes4.hasValue(R$styleable.AppCompatTextView_lineHeight)) {
            TypedValue typedValuePeekValue = m0VarObtainStyledAttributes4.peekValue(R$styleable.AppCompatTextView_lineHeight);
            if (typedValuePeekValue == null || typedValuePeekValue.type != 5) {
                dimensionPixelSize = m0VarObtainStyledAttributes4.getDimensionPixelSize(R$styleable.AppCompatTextView_lineHeight, -1);
                unitFromComplexDimension = -1;
            } else {
                unitFromComplexDimension = androidx.core.util.r.getUnitFromComplexDimension(typedValuePeekValue.data);
                dimensionPixelSize = TypedValue.complexToFloat(typedValuePeekValue.data);
            }
        } else {
            unitFromComplexDimension = -1;
            dimensionPixelSize = -1.0f;
        }
        m0VarObtainStyledAttributes4.recycle();
        if (dimensionPixelSize2 != -1) {
            androidx.core.widget.n.setFirstBaselineToTopHeight(this.f1476a, dimensionPixelSize2);
        }
        if (dimensionPixelSize3 != -1) {
            androidx.core.widget.n.setLastBaselineToBottomHeight(this.f1476a, dimensionPixelSize3);
        }
        if (dimensionPixelSize != -1.0f) {
            if (unitFromComplexDimension == -1) {
                androidx.core.widget.n.setLineHeight(this.f1476a, (int) dimensionPixelSize);
            } else {
                androidx.core.widget.n.setLineHeight(this.f1476a, unitFromComplexDimension, dimensionPixelSize);
            }
        }
    }

    public void n(WeakReference weakReference, Typeface typeface) {
        if (this.f1488m) {
            this.f1487l = typeface;
            TextView textView = (TextView) weakReference.get();
            if (textView != null) {
                if (textView.isAttachedToWindow()) {
                    textView.post(new b(textView, typeface, this.f1485j));
                } else {
                    textView.setTypeface(typeface, this.f1485j);
                }
            }
        }
    }

    public void o(boolean z10, int i10, int i11, int i12, int i13) {
        if (x0.f1559c) {
            return;
        }
        c();
    }

    public void p() {
        b();
    }

    public void q(Context context, int i10) {
        String string;
        m0 m0VarObtainStyledAttributes = m0.obtainStyledAttributes(context, i10, R$styleable.TextAppearance);
        if (m0VarObtainStyledAttributes.hasValue(R$styleable.TextAppearance_textAllCaps)) {
            s(m0VarObtainStyledAttributes.getBoolean(R$styleable.TextAppearance_textAllCaps, false));
        }
        int i11 = Build.VERSION.SDK_INT;
        if (m0VarObtainStyledAttributes.hasValue(R$styleable.TextAppearance_android_textSize) && m0VarObtainStyledAttributes.getDimensionPixelSize(R$styleable.TextAppearance_android_textSize, -1) == 0) {
            this.f1476a.setTextSize(0, 0.0f);
        }
        C(context, m0VarObtainStyledAttributes);
        if (i11 >= 26 && m0VarObtainStyledAttributes.hasValue(R$styleable.TextAppearance_fontVariationSettings) && (string = m0VarObtainStyledAttributes.getString(R$styleable.TextAppearance_fontVariationSettings)) != null) {
            e.d(this.f1476a, string);
        }
        m0VarObtainStyledAttributes.recycle();
        Typeface typeface = this.f1487l;
        if (typeface != null) {
            this.f1476a.setTypeface(typeface, this.f1485j);
        }
    }

    public void r(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 30 || inputConnection == null) {
            return;
        }
        g5.c.setInitialSurroundingText(editorInfo, textView.getText());
    }

    public void s(boolean z10) {
        this.f1476a.setAllCaps(z10);
    }

    public void t(int i10, int i11, int i12, int i13) {
        this.f1484i.p(i10, i11, i12, i13);
    }

    public void u(int[] iArr, int i10) {
        this.f1484i.q(iArr, i10);
    }

    public void v(int i10) {
        this.f1484i.r(i10);
    }

    public void w(ColorStateList colorStateList) {
        if (this.f1483h == null) {
            this.f1483h = new k0();
        }
        k0 k0Var = this.f1483h;
        k0Var.mTintList = colorStateList;
        k0Var.mHasTintList = colorStateList != null;
        z();
    }

    public void x(PorterDuff.Mode mode) {
        if (this.f1483h == null) {
            this.f1483h = new k0();
        }
        k0 k0Var = this.f1483h;
        k0Var.mTintMode = mode;
        k0Var.mHasTintMode = mode != null;
        z();
    }

    public final void y(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        if (drawable5 != null || drawable6 != null) {
            Drawable[] compoundDrawablesRelative = this.f1476a.getCompoundDrawablesRelative();
            if (drawable5 == null) {
                drawable5 = compoundDrawablesRelative[0];
            }
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative[1];
            }
            if (drawable6 == null) {
                drawable6 = compoundDrawablesRelative[2];
            }
            TextView textView = this.f1476a;
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable5, drawable2, drawable6, drawable4);
            return;
        }
        if (drawable == null && drawable2 == null && drawable3 == null && drawable4 == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative2 = this.f1476a.getCompoundDrawablesRelative();
        Drawable drawable7 = compoundDrawablesRelative2[0];
        if (drawable7 != null || compoundDrawablesRelative2[2] != null) {
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative2[1];
            }
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative2[3];
            }
            this.f1476a.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable7, drawable2, compoundDrawablesRelative2[2], drawable4);
            return;
        }
        Drawable[] compoundDrawables = this.f1476a.getCompoundDrawables();
        TextView textView2 = this.f1476a;
        if (drawable == null) {
            drawable = compoundDrawables[0];
        }
        if (drawable2 == null) {
            drawable2 = compoundDrawables[1];
        }
        if (drawable3 == null) {
            drawable3 = compoundDrawables[2];
        }
        if (drawable4 == null) {
            drawable4 = compoundDrawables[3];
        }
        textView2.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    public final void z() {
        k0 k0Var = this.f1483h;
        this.f1477b = k0Var;
        this.f1478c = k0Var;
        this.f1479d = k0Var;
        this.f1480e = k0Var;
        this.f1481f = k0Var;
        this.f1482g = k0Var;
    }
}
