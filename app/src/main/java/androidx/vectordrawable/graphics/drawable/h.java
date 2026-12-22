package androidx.vectordrawable.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import androidx.annotation.NonNull;
import androidx.core.graphics.f;
import androidx.core.view.q1;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import v4.k;

/* JADX INFO: loaded from: classes3.dex */
public class h extends androidx.vectordrawable.graphics.drawable.g {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final PorterDuff.Mode f15443k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C0232h f15444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PorterDuffColorFilter f15445c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ColorFilter f15446d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f15447e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f15448f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Drawable.ConstantState f15449g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f15450h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Matrix f15451i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Rect f15452j;

    public static class b extends f {
        public b() {
        }

        private void a(TypedArray typedArray, XmlPullParser xmlPullParser) {
            String string = typedArray.getString(0);
            if (string != null) {
                this.f15478a = string;
            }
            String string2 = typedArray.getString(1);
            if (string2 != null) {
                this.mNodes = androidx.core.graphics.f.createNodesFromPathData(string2);
            }
            this.f15479b = k.getNamedInt(typedArray, xmlPullParser, "fillType", 2, 0);
        }

        public void inflate(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            if (k.hasAttribute(xmlPullParser, "pathData")) {
                TypedArray typedArrayObtainAttributes = k.obtainAttributes(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f15421d);
                a(typedArrayObtainAttributes, xmlPullParser);
                typedArrayObtainAttributes.recycle();
            }
        }

        @Override // androidx.vectordrawable.graphics.drawable.h.f
        public boolean isClipPath() {
            return true;
        }

        public b(b bVar) {
            super(bVar);
        }
    }

    public static abstract class e {
        public e() {
        }

        public boolean isStateful() {
            return false;
        }

        public boolean onStateChanged(int[] iArr) {
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.h$h, reason: collision with other inner class name */
    public static class C0232h extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f15498a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public g f15499b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ColorStateList f15500c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public PorterDuff.Mode f15501d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f15502e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Bitmap f15503f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public ColorStateList f15504g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public PorterDuff.Mode f15505h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f15506i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f15507j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f15508k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public Paint f15509l;

        public C0232h(C0232h c0232h) {
            this.f15500c = null;
            this.f15501d = h.f15443k;
            if (c0232h != null) {
                this.f15498a = c0232h.f15498a;
                g gVar = new g(c0232h.f15499b);
                this.f15499b = gVar;
                if (c0232h.f15499b.f15486e != null) {
                    gVar.f15486e = new Paint(c0232h.f15499b.f15486e);
                }
                if (c0232h.f15499b.f15485d != null) {
                    this.f15499b.f15485d = new Paint(c0232h.f15499b.f15485d);
                }
                this.f15500c = c0232h.f15500c;
                this.f15501d = c0232h.f15501d;
                this.f15502e = c0232h.f15502e;
            }
        }

        public boolean canReuseBitmap(int i10, int i11) {
            return i10 == this.f15503f.getWidth() && i11 == this.f15503f.getHeight();
        }

        public boolean canReuseCache() {
            return !this.f15508k && this.f15504g == this.f15500c && this.f15505h == this.f15501d && this.f15507j == this.f15502e && this.f15506i == this.f15499b.getRootAlpha();
        }

        public void createCachedBitmapIfNeeded(int i10, int i11) {
            if (this.f15503f == null || !canReuseBitmap(i10, i11)) {
                this.f15503f = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
                this.f15508k = true;
            }
        }

        public void drawCachedBitmapWithRootAlpha(Canvas canvas, ColorFilter colorFilter, Rect rect) {
            canvas.drawBitmap(this.f15503f, (Rect) null, rect, getPaint(colorFilter));
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f15498a;
        }

        public Paint getPaint(ColorFilter colorFilter) {
            if (!hasTranslucentRoot() && colorFilter == null) {
                return null;
            }
            if (this.f15509l == null) {
                Paint paint = new Paint();
                this.f15509l = paint;
                paint.setFilterBitmap(true);
            }
            this.f15509l.setAlpha(this.f15499b.getRootAlpha());
            this.f15509l.setColorFilter(colorFilter);
            return this.f15509l;
        }

        public boolean hasTranslucentRoot() {
            return this.f15499b.getRootAlpha() < 255;
        }

        public boolean isStateful() {
            return this.f15499b.isStateful();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable() {
            return new h(this);
        }

        public boolean onStateChanged(int[] iArr) {
            boolean zOnStateChanged = this.f15499b.onStateChanged(iArr);
            this.f15508k |= zOnStateChanged;
            return zOnStateChanged;
        }

        public void updateCacheStates() {
            this.f15504g = this.f15500c;
            this.f15505h = this.f15501d;
            this.f15506i = this.f15499b.getRootAlpha();
            this.f15507j = this.f15502e;
            this.f15508k = false;
        }

        public void updateCachedBitmap(int i10, int i11) {
            this.f15503f.eraseColor(0);
            this.f15499b.draw(new Canvas(this.f15503f), i10, i11, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable(Resources resources) {
            return new h(this);
        }

        public C0232h() {
            this.f15500c = null;
            this.f15501d = h.f15443k;
            this.f15499b = new g();
        }
    }

    public h() {
        this.f15448f = true;
        this.f15450h = new float[9];
        this.f15451i = new Matrix();
        this.f15452j = new Rect();
        this.f15444b = new C0232h();
    }

    public static int a(int i10, float f10) {
        return (i10 & q1.MEASURED_SIZE_MASK) | (((int) (Color.alpha(i10) * f10)) << 24);
    }

    public static h create(@NonNull Resources resources, int i10, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            h hVar = new h();
            hVar.f15442a = v4.h.getDrawable(resources, i10, theme);
            hVar.f15449g = new i(hVar.f15442a.getConstantState());
            return hVar;
        }
        try {
            XmlResourceParser xml = resources.getXml(i10);
            AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    break;
                }
            } while (next != 1);
            if (next == 2) {
                return createFromXmlInner(resources, (XmlPullParser) xml, attributeSetAsAttributeSet, theme);
            }
            throw new XmlPullParserException("No start tag found");
        } catch (IOException e10) {
            Log.e("VectorDrawableCompat", "parser error", e10);
            return null;
        } catch (XmlPullParserException e11) {
            Log.e("VectorDrawableCompat", "parser error", e11);
            return null;
        }
    }

    public static h createFromXmlInner(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        h hVar = new h();
        hVar.inflate(resources, xmlPullParser, attributeSet, theme);
        return hVar;
    }

    public static PorterDuff.Mode e(int i10, PorterDuff.Mode mode) {
        if (i10 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i10 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i10 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i10) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
    }

    public Object b(String str) {
        return this.f15444b.f15499b.f15497p.get(str);
    }

    public final void c(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        C0232h c0232h = this.f15444b;
        g gVar = c0232h.f15499b;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(gVar.f15489h);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z10 = true;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                d dVar = (d) arrayDeque.peek();
                if (bf.a.PATH_ATTR.equals(name)) {
                    c cVar = new c();
                    cVar.inflate(resources, attributeSet, theme, xmlPullParser);
                    dVar.f15466b.add(cVar);
                    if (cVar.getPathName() != null) {
                        gVar.f15497p.put(cVar.getPathName(), cVar);
                    }
                    c0232h.f15498a = cVar.f15480c | c0232h.f15498a;
                    z10 = false;
                } else if ("clip-path".equals(name)) {
                    b bVar = new b();
                    bVar.inflate(resources, attributeSet, theme, xmlPullParser);
                    dVar.f15466b.add(bVar);
                    if (bVar.getPathName() != null) {
                        gVar.f15497p.put(bVar.getPathName(), bVar);
                    }
                    c0232h.f15498a = bVar.f15480c | c0232h.f15498a;
                } else if ("group".equals(name)) {
                    d dVar2 = new d();
                    dVar2.inflate(resources, attributeSet, theme, xmlPullParser);
                    dVar.f15466b.add(dVar2);
                    arrayDeque.push(dVar2);
                    if (dVar2.getGroupName() != null) {
                        gVar.f15497p.put(dVar2.getGroupName(), dVar2);
                    }
                    c0232h.f15498a = dVar2.f15475k | c0232h.f15498a;
                }
            } else if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                arrayDeque.pop();
            }
            eventType = xmlPullParser.next();
        }
        if (z10) {
            throw new XmlPullParserException("no path defined");
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f15442a;
        if (drawable == null) {
            return false;
        }
        w4.a.canApplyTheme(drawable);
        return false;
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    public final boolean d() {
        return isAutoMirrored() && w4.a.getLayoutDirection(this) == 1;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f15442a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        copyBounds(this.f15452j);
        if (this.f15452j.width() <= 0 || this.f15452j.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f15446d;
        if (colorFilter == null) {
            colorFilter = this.f15445c;
        }
        canvas.getMatrix(this.f15451i);
        this.f15451i.getValues(this.f15450h);
        float fAbs = Math.abs(this.f15450h[0]);
        float fAbs2 = Math.abs(this.f15450h[4]);
        float fAbs3 = Math.abs(this.f15450h[1]);
        float fAbs4 = Math.abs(this.f15450h[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iMin = Math.min(2048, (int) (this.f15452j.width() * fAbs));
        int iMin2 = Math.min(2048, (int) (this.f15452j.height() * fAbs2));
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        Rect rect = this.f15452j;
        canvas.translate(rect.left, rect.top);
        if (d()) {
            canvas.translate(this.f15452j.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        this.f15452j.offsetTo(0, 0);
        this.f15444b.createCachedBitmapIfNeeded(iMin, iMin2);
        if (!this.f15448f) {
            this.f15444b.updateCachedBitmap(iMin, iMin2);
        } else if (!this.f15444b.canReuseCache()) {
            this.f15444b.updateCachedBitmap(iMin, iMin2);
            this.f15444b.updateCacheStates();
        }
        this.f15444b.drawCachedBitmapWithRootAlpha(canvas, colorFilter, this.f15452j);
        canvas.restoreToCount(iSave);
    }

    public void f(boolean z10) {
        this.f15448f = z10;
    }

    public final void g(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) throws XmlPullParserException {
        C0232h c0232h = this.f15444b;
        g gVar = c0232h.f15499b;
        c0232h.f15501d = e(k.getNamedInt(typedArray, xmlPullParser, "tintMode", 6, -1), PorterDuff.Mode.SRC_IN);
        ColorStateList namedColorStateList = k.getNamedColorStateList(typedArray, xmlPullParser, theme, "tint", 1);
        if (namedColorStateList != null) {
            c0232h.f15500c = namedColorStateList;
        }
        c0232h.f15502e = k.getNamedBoolean(typedArray, xmlPullParser, "autoMirrored", 5, c0232h.f15502e);
        gVar.f15492k = k.getNamedFloat(typedArray, xmlPullParser, "viewportWidth", 7, gVar.f15492k);
        float namedFloat = k.getNamedFloat(typedArray, xmlPullParser, "viewportHeight", 8, gVar.f15493l);
        gVar.f15493l = namedFloat;
        if (gVar.f15492k <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (namedFloat <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        gVar.f15490i = typedArray.getDimension(3, gVar.f15490i);
        float dimension = typedArray.getDimension(2, gVar.f15491j);
        gVar.f15491j = dimension;
        if (gVar.f15490i <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires height > 0");
        }
        gVar.setAlpha(k.getNamedFloat(typedArray, xmlPullParser, "alpha", 4, gVar.getAlpha()));
        String string = typedArray.getString(0);
        if (string != null) {
            gVar.f15495n = string;
            gVar.f15497p.put(string, gVar);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f15442a;
        return drawable != null ? w4.a.getAlpha(drawable) : this.f15444b.f15499b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f15442a;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f15444b.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f15442a;
        return drawable != null ? w4.a.getColorFilter(drawable) : this.f15446d;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f15442a != null && Build.VERSION.SDK_INT >= 24) {
            return new i(this.f15442a.getConstantState());
        }
        this.f15444b.f15498a = getChangingConfigurations();
        return this.f15444b;
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f15442a;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f15444b.f15499b.f15491j;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f15442a;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f15444b.f15499b.f15490i;
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f15442a;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    public float getPixelSize() {
        g gVar;
        C0232h c0232h = this.f15444b;
        if (c0232h == null || (gVar = c0232h.f15499b) == null) {
            return 1.0f;
        }
        float f10 = gVar.f15490i;
        if (f10 == 0.0f) {
            return 1.0f;
        }
        float f11 = gVar.f15491j;
        if (f11 == 0.0f) {
            return 1.0f;
        }
        float f12 = gVar.f15493l;
        if (f12 == 0.0f) {
            return 1.0f;
        }
        float f13 = gVar.f15492k;
        if (f13 == 0.0f) {
            return 1.0f;
        }
        return Math.min(f13 / f10, f12 / f11);
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    public PorterDuffColorFilter h(PorterDuffColorFilter porterDuffColorFilter, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.f15442a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable drawable = this.f15442a;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f15442a;
        return drawable != null ? w4.a.isAutoMirrored(drawable) : this.f15444b.f15502e;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.f15442a;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        C0232h c0232h = this.f15444b;
        if (c0232h == null) {
            return false;
        }
        if (c0232h.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.f15444b.f15500c;
        return colorStateList != null && colorStateList.isStateful();
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f15442a;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f15447e && super.mutate() == this) {
            this.f15444b = new C0232h(this.f15444b);
            this.f15447e = true;
        }
        return this;
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.f15442a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean z10;
        PorterDuff.Mode mode;
        Drawable drawable = this.f15442a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        C0232h c0232h = this.f15444b;
        ColorStateList colorStateList = c0232h.f15500c;
        if (colorStateList == null || (mode = c0232h.f15501d) == null) {
            z10 = false;
        } else {
            this.f15445c = h(this.f15445c, colorStateList, mode);
            invalidateSelf();
            z10 = true;
        }
        if (!c0232h.isStateful() || !c0232h.onStateChanged(iArr)) {
            return z10;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable, long j10) {
        Drawable drawable = this.f15442a;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j10);
        } else {
            super.scheduleSelf(runnable, j10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        Drawable drawable = this.f15442a;
        if (drawable != null) {
            drawable.setAlpha(i10);
        } else if (this.f15444b.f15499b.getRootAlpha() != i10) {
            this.f15444b.f15499b.setRootAlpha(i10);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z10) {
        Drawable drawable = this.f15442a;
        if (drawable != null) {
            w4.a.setAutoMirrored(drawable, z10);
        } else {
            this.f15444b.f15502e = z10;
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i10) {
        super.setChangingConfigurations(i10);
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i10, PorterDuff.Mode mode) {
        super.setColorFilter(i10, mode);
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z10) {
        super.setFilterBitmap(z10);
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f10, float f11) {
        super.setHotspot(f10, f11);
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i10, int i11, int i12, int i13) {
        super.setHotspotBounds(i10, i11, i12, i13);
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable, w4.e
    public void setTint(int i10) {
        Drawable drawable = this.f15442a;
        if (drawable != null) {
            w4.a.setTint(drawable, i10);
        } else {
            setTintList(ColorStateList.valueOf(i10));
        }
    }

    @Override // android.graphics.drawable.Drawable, w4.e
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f15442a;
        if (drawable != null) {
            w4.a.setTintList(drawable, colorStateList);
            return;
        }
        C0232h c0232h = this.f15444b;
        if (c0232h.f15500c != colorStateList) {
            c0232h.f15500c = colorStateList;
            this.f15445c = h(this.f15445c, colorStateList, c0232h.f15501d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable, w4.e
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f15442a;
        if (drawable != null) {
            w4.a.setTintMode(drawable, mode);
            return;
        }
        C0232h c0232h = this.f15444b;
        if (c0232h.f15501d != mode) {
            c0232h.f15501d = mode;
            this.f15445c = h(this.f15445c, c0232h.f15500c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        Drawable drawable = this.f15442a;
        return drawable != null ? drawable.setVisible(z10, z11) : super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f15442a;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    public static class i extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Drawable.ConstantState f15510a;

        public i(Drawable.ConstantState constantState) {
            this.f15510a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f15510a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f15510a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            h hVar = new h();
            hVar.f15442a = (VectorDrawable) this.f15510a.newDrawable();
            return hVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            h hVar = new h();
            hVar.f15442a = (VectorDrawable) this.f15510a.newDrawable(resources);
            return hVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            h hVar = new h();
            hVar.f15442a = (VectorDrawable) this.f15510a.newDrawable(resources, theme);
            return hVar;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f15442a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f15446d = colorFilter;
            invalidateSelf();
        }
    }

    public static abstract class f extends e {
        protected static final int FILL_TYPE_WINDING = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f15478a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f15479b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f15480c;
        protected f.b[] mNodes;

        public f() {
            super();
            this.mNodes = null;
            this.f15479b = 0;
        }

        public void applyTheme(Resources.Theme theme) {
        }

        public boolean canApplyTheme() {
            return false;
        }

        public f.b[] getPathData() {
            return this.mNodes;
        }

        public String getPathName() {
            return this.f15478a;
        }

        public boolean isClipPath() {
            return false;
        }

        public String nodesToString(f.b[] bVarArr) {
            String str = " ";
            for (int i10 = 0; i10 < bVarArr.length; i10++) {
                str = str + bVarArr[i10].f12455a + ":";
                for (float f10 : bVarArr[i10].f12456b) {
                    str = str + f10 + ",";
                }
            }
            return str;
        }

        public void printVPath(int i10) {
            String str = "";
            for (int i11 = 0; i11 < i10; i11++) {
                str = str + "    ";
            }
            nodesToString(this.mNodes);
        }

        public void setPathData(f.b[] bVarArr) {
            if (androidx.core.graphics.f.canMorph(this.mNodes, bVarArr)) {
                androidx.core.graphics.f.updateNodes(this.mNodes, bVarArr);
            } else {
                this.mNodes = androidx.core.graphics.f.deepCopyNodes(bVarArr);
            }
        }

        public void toPath(Path path) {
            path.reset();
            f.b[] bVarArr = this.mNodes;
            if (bVarArr != null) {
                f.b.nodesToPath(bVarArr, path);
            }
        }

        public f(f fVar) {
            super();
            this.mNodes = null;
            this.f15479b = 0;
            this.f15478a = fVar.f15478a;
            this.f15480c = fVar.f15480c;
            this.mNodes = androidx.core.graphics.f.deepCopyNodes(fVar.mNodes);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        Drawable drawable = this.f15442a;
        if (drawable != null) {
            w4.a.inflate(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        C0232h c0232h = this.f15444b;
        c0232h.f15499b = new g();
        TypedArray typedArrayObtainAttributes = k.obtainAttributes(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f15418a);
        g(typedArrayObtainAttributes, xmlPullParser, theme);
        typedArrayObtainAttributes.recycle();
        c0232h.f15498a = getChangingConfigurations();
        c0232h.f15508k = true;
        c(resources, xmlPullParser, attributeSet, theme);
        this.f15445c = h(this.f15445c, c0232h.f15500c, c0232h.f15501d);
    }

    public h(C0232h c0232h) {
        this.f15448f = true;
        this.f15450h = new float[9];
        this.f15451i = new Matrix();
        this.f15452j = new Rect();
        this.f15444b = c0232h;
        this.f15445c = h(this.f15445c, c0232h.f15500c, c0232h.f15501d);
    }

    public static class c extends f {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int[] f15453d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public v4.d f15454e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f15455f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public v4.d f15456g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f15457h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f15458i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f15459j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f15460k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public float f15461l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public Paint.Cap f15462m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public Paint.Join f15463n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public float f15464o;

        public c() {
            this.f15455f = 0.0f;
            this.f15457h = 1.0f;
            this.f15458i = 1.0f;
            this.f15459j = 0.0f;
            this.f15460k = 1.0f;
            this.f15461l = 0.0f;
            this.f15462m = Paint.Cap.BUTT;
            this.f15463n = Paint.Join.MITER;
            this.f15464o = 4.0f;
        }

        public final Paint.Cap a(int i10, Paint.Cap cap) {
            return i10 != 0 ? i10 != 1 ? i10 != 2 ? cap : Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        }

        @Override // androidx.vectordrawable.graphics.drawable.h.f
        public void applyTheme(Resources.Theme theme) {
        }

        public final Paint.Join b(int i10, Paint.Join join) {
            return i10 != 0 ? i10 != 1 ? i10 != 2 ? join : Paint.Join.BEVEL : Paint.Join.ROUND : Paint.Join.MITER;
        }

        public final void c(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
            this.f15453d = null;
            if (k.hasAttribute(xmlPullParser, "pathData")) {
                String string = typedArray.getString(0);
                if (string != null) {
                    this.f15478a = string;
                }
                String string2 = typedArray.getString(2);
                if (string2 != null) {
                    this.mNodes = androidx.core.graphics.f.createNodesFromPathData(string2);
                }
                this.f15456g = k.getNamedComplexColor(typedArray, xmlPullParser, theme, "fillColor", 1, 0);
                this.f15458i = k.getNamedFloat(typedArray, xmlPullParser, "fillAlpha", 12, this.f15458i);
                this.f15462m = a(k.getNamedInt(typedArray, xmlPullParser, "strokeLineCap", 8, -1), this.f15462m);
                this.f15463n = b(k.getNamedInt(typedArray, xmlPullParser, "strokeLineJoin", 9, -1), this.f15463n);
                this.f15464o = k.getNamedFloat(typedArray, xmlPullParser, "strokeMiterLimit", 10, this.f15464o);
                this.f15454e = k.getNamedComplexColor(typedArray, xmlPullParser, theme, "strokeColor", 3, 0);
                this.f15457h = k.getNamedFloat(typedArray, xmlPullParser, "strokeAlpha", 11, this.f15457h);
                this.f15455f = k.getNamedFloat(typedArray, xmlPullParser, "strokeWidth", 4, this.f15455f);
                this.f15460k = k.getNamedFloat(typedArray, xmlPullParser, "trimPathEnd", 6, this.f15460k);
                this.f15461l = k.getNamedFloat(typedArray, xmlPullParser, "trimPathOffset", 7, this.f15461l);
                this.f15459j = k.getNamedFloat(typedArray, xmlPullParser, "trimPathStart", 5, this.f15459j);
                this.f15479b = k.getNamedInt(typedArray, xmlPullParser, "fillType", 13, this.f15479b);
            }
        }

        @Override // androidx.vectordrawable.graphics.drawable.h.f
        public boolean canApplyTheme() {
            return this.f15453d != null;
        }

        public float getFillAlpha() {
            return this.f15458i;
        }

        public int getFillColor() {
            return this.f15456g.getColor();
        }

        public float getStrokeAlpha() {
            return this.f15457h;
        }

        public int getStrokeColor() {
            return this.f15454e.getColor();
        }

        public float getStrokeWidth() {
            return this.f15455f;
        }

        public float getTrimPathEnd() {
            return this.f15460k;
        }

        public float getTrimPathOffset() {
            return this.f15461l;
        }

        public float getTrimPathStart() {
            return this.f15459j;
        }

        public void inflate(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray typedArrayObtainAttributes = k.obtainAttributes(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f15420c);
            c(typedArrayObtainAttributes, xmlPullParser, theme);
            typedArrayObtainAttributes.recycle();
        }

        @Override // androidx.vectordrawable.graphics.drawable.h.e
        public boolean isStateful() {
            return this.f15456g.isStateful() || this.f15454e.isStateful();
        }

        @Override // androidx.vectordrawable.graphics.drawable.h.e
        public boolean onStateChanged(int[] iArr) {
            return this.f15454e.onStateChanged(iArr) | this.f15456g.onStateChanged(iArr);
        }

        public void setFillAlpha(float f10) {
            this.f15458i = f10;
        }

        public void setFillColor(int i10) {
            this.f15456g.setColor(i10);
        }

        public void setStrokeAlpha(float f10) {
            this.f15457h = f10;
        }

        public void setStrokeColor(int i10) {
            this.f15454e.setColor(i10);
        }

        public void setStrokeWidth(float f10) {
            this.f15455f = f10;
        }

        public void setTrimPathEnd(float f10) {
            this.f15460k = f10;
        }

        public void setTrimPathOffset(float f10) {
            this.f15461l = f10;
        }

        public void setTrimPathStart(float f10) {
            this.f15459j = f10;
        }

        public c(c cVar) {
            super(cVar);
            this.f15455f = 0.0f;
            this.f15457h = 1.0f;
            this.f15458i = 1.0f;
            this.f15459j = 0.0f;
            this.f15460k = 1.0f;
            this.f15461l = 0.0f;
            this.f15462m = Paint.Cap.BUTT;
            this.f15463n = Paint.Join.MITER;
            this.f15464o = 4.0f;
            this.f15453d = cVar.f15453d;
            this.f15454e = cVar.f15454e;
            this.f15455f = cVar.f15455f;
            this.f15457h = cVar.f15457h;
            this.f15456g = cVar.f15456g;
            this.f15479b = cVar.f15479b;
            this.f15458i = cVar.f15458i;
            this.f15459j = cVar.f15459j;
            this.f15460k = cVar.f15460k;
            this.f15461l = cVar.f15461l;
            this.f15462m = cVar.f15462m;
            this.f15463n = cVar.f15463n;
            this.f15464o = cVar.f15464o;
        }
    }

    public static class g {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final Matrix f15481q = new Matrix();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Path f15482a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Path f15483b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Matrix f15484c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Paint f15485d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Paint f15486e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public PathMeasure f15487f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f15488g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final d f15489h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f15490i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f15491j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f15492k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public float f15493l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f15494m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public String f15495n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public Boolean f15496o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final androidx.collection.a f15497p;

        public g() {
            this.f15484c = new Matrix();
            this.f15490i = 0.0f;
            this.f15491j = 0.0f;
            this.f15492k = 0.0f;
            this.f15493l = 0.0f;
            this.f15494m = 255;
            this.f15495n = null;
            this.f15496o = null;
            this.f15497p = new androidx.collection.a();
            this.f15489h = new d();
            this.f15482a = new Path();
            this.f15483b = new Path();
        }

        public static float a(float f10, float f11, float f12, float f13) {
            return (f10 * f13) - (f11 * f12);
        }

        public final void b(d dVar, Matrix matrix, Canvas canvas, int i10, int i11, ColorFilter colorFilter) {
            d dVar2 = dVar;
            dVar2.f15465a.set(matrix);
            dVar2.f15465a.preConcat(dVar2.f15474j);
            canvas.save();
            int i12 = 0;
            while (i12 < dVar2.f15466b.size()) {
                e eVar = (e) dVar2.f15466b.get(i12);
                if (eVar instanceof d) {
                    b((d) eVar, dVar2.f15465a, canvas, i10, i11, colorFilter);
                } else if (eVar instanceof f) {
                    c(dVar2, (f) eVar, canvas, i10, i11, colorFilter);
                }
                i12++;
                dVar2 = dVar;
            }
            canvas.restore();
        }

        public final void c(d dVar, f fVar, Canvas canvas, int i10, int i11, ColorFilter colorFilter) {
            float f10 = i10 / this.f15492k;
            float f11 = i11 / this.f15493l;
            float fMin = Math.min(f10, f11);
            Matrix matrix = dVar.f15465a;
            this.f15484c.set(matrix);
            this.f15484c.postScale(f10, f11);
            float fD = d(matrix);
            if (fD == 0.0f) {
                return;
            }
            fVar.toPath(this.f15482a);
            Path path = this.f15482a;
            this.f15483b.reset();
            if (fVar.isClipPath()) {
                this.f15483b.setFillType(fVar.f15479b == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                this.f15483b.addPath(path, this.f15484c);
                canvas.clipPath(this.f15483b);
                return;
            }
            c cVar = (c) fVar;
            float f12 = cVar.f15459j;
            if (f12 != 0.0f || cVar.f15460k != 1.0f) {
                float f13 = cVar.f15461l;
                float f14 = (f12 + f13) % 1.0f;
                float f15 = (cVar.f15460k + f13) % 1.0f;
                if (this.f15487f == null) {
                    this.f15487f = new PathMeasure();
                }
                this.f15487f.setPath(this.f15482a, false);
                float length = this.f15487f.getLength();
                float f16 = f14 * length;
                float f17 = f15 * length;
                path.reset();
                if (f16 > f17) {
                    this.f15487f.getSegment(f16, length, path, true);
                    this.f15487f.getSegment(0.0f, f17, path, true);
                } else {
                    this.f15487f.getSegment(f16, f17, path, true);
                }
                path.rLineTo(0.0f, 0.0f);
            }
            this.f15483b.addPath(path, this.f15484c);
            if (cVar.f15456g.willDraw()) {
                v4.d dVar2 = cVar.f15456g;
                if (this.f15486e == null) {
                    Paint paint = new Paint(1);
                    this.f15486e = paint;
                    paint.setStyle(Paint.Style.FILL);
                }
                Paint paint2 = this.f15486e;
                if (dVar2.isGradient()) {
                    Shader shader = dVar2.getShader();
                    shader.setLocalMatrix(this.f15484c);
                    paint2.setShader(shader);
                    paint2.setAlpha(Math.round(cVar.f15458i * 255.0f));
                } else {
                    paint2.setShader(null);
                    paint2.setAlpha(255);
                    paint2.setColor(h.a(dVar2.getColor(), cVar.f15458i));
                }
                paint2.setColorFilter(colorFilter);
                this.f15483b.setFillType(cVar.f15479b == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                canvas.drawPath(this.f15483b, paint2);
            }
            if (cVar.f15454e.willDraw()) {
                v4.d dVar3 = cVar.f15454e;
                if (this.f15485d == null) {
                    Paint paint3 = new Paint(1);
                    this.f15485d = paint3;
                    paint3.setStyle(Paint.Style.STROKE);
                }
                Paint paint4 = this.f15485d;
                Paint.Join join = cVar.f15463n;
                if (join != null) {
                    paint4.setStrokeJoin(join);
                }
                Paint.Cap cap = cVar.f15462m;
                if (cap != null) {
                    paint4.setStrokeCap(cap);
                }
                paint4.setStrokeMiter(cVar.f15464o);
                if (dVar3.isGradient()) {
                    Shader shader2 = dVar3.getShader();
                    shader2.setLocalMatrix(this.f15484c);
                    paint4.setShader(shader2);
                    paint4.setAlpha(Math.round(cVar.f15457h * 255.0f));
                } else {
                    paint4.setShader(null);
                    paint4.setAlpha(255);
                    paint4.setColor(h.a(dVar3.getColor(), cVar.f15457h));
                }
                paint4.setColorFilter(colorFilter);
                paint4.setStrokeWidth(cVar.f15455f * fMin * fD);
                canvas.drawPath(this.f15483b, paint4);
            }
        }

        public final float d(Matrix matrix) {
            float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
            matrix.mapVectors(fArr);
            float fHypot = (float) Math.hypot(fArr[0], fArr[1]);
            float fHypot2 = (float) Math.hypot(fArr[2], fArr[3]);
            float fA = a(fArr[0], fArr[1], fArr[2], fArr[3]);
            float fMax = Math.max(fHypot, fHypot2);
            if (fMax > 0.0f) {
                return Math.abs(fA) / fMax;
            }
            return 0.0f;
        }

        public void draw(Canvas canvas, int i10, int i11, ColorFilter colorFilter) {
            b(this.f15489h, f15481q, canvas, i10, i11, colorFilter);
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public int getRootAlpha() {
            return this.f15494m;
        }

        public boolean isStateful() {
            if (this.f15496o == null) {
                this.f15496o = Boolean.valueOf(this.f15489h.isStateful());
            }
            return this.f15496o.booleanValue();
        }

        public boolean onStateChanged(int[] iArr) {
            return this.f15489h.onStateChanged(iArr);
        }

        public void setAlpha(float f10) {
            setRootAlpha((int) (f10 * 255.0f));
        }

        public void setRootAlpha(int i10) {
            this.f15494m = i10;
        }

        public g(g gVar) {
            this.f15484c = new Matrix();
            this.f15490i = 0.0f;
            this.f15491j = 0.0f;
            this.f15492k = 0.0f;
            this.f15493l = 0.0f;
            this.f15494m = 255;
            this.f15495n = null;
            this.f15496o = null;
            androidx.collection.a aVar = new androidx.collection.a();
            this.f15497p = aVar;
            this.f15489h = new d(gVar.f15489h, aVar);
            this.f15482a = new Path(gVar.f15482a);
            this.f15483b = new Path(gVar.f15483b);
            this.f15490i = gVar.f15490i;
            this.f15491j = gVar.f15491j;
            this.f15492k = gVar.f15492k;
            this.f15493l = gVar.f15493l;
            this.f15488g = gVar.f15488g;
            this.f15494m = gVar.f15494m;
            this.f15495n = gVar.f15495n;
            String str = gVar.f15495n;
            if (str != null) {
                aVar.put(str, this);
            }
            this.f15496o = gVar.f15496o;
        }
    }

    public static class d extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Matrix f15465a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList f15466b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f15467c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f15468d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f15469e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f15470f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f15471g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f15472h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f15473i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final Matrix f15474j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f15475k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int[] f15476l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public String f15477m;

        public d(d dVar, androidx.collection.a aVar) {
            f bVar;
            super();
            this.f15465a = new Matrix();
            this.f15466b = new ArrayList();
            this.f15467c = 0.0f;
            this.f15468d = 0.0f;
            this.f15469e = 0.0f;
            this.f15470f = 1.0f;
            this.f15471g = 1.0f;
            this.f15472h = 0.0f;
            this.f15473i = 0.0f;
            Matrix matrix = new Matrix();
            this.f15474j = matrix;
            this.f15477m = null;
            this.f15467c = dVar.f15467c;
            this.f15468d = dVar.f15468d;
            this.f15469e = dVar.f15469e;
            this.f15470f = dVar.f15470f;
            this.f15471g = dVar.f15471g;
            this.f15472h = dVar.f15472h;
            this.f15473i = dVar.f15473i;
            this.f15476l = dVar.f15476l;
            String str = dVar.f15477m;
            this.f15477m = str;
            this.f15475k = dVar.f15475k;
            if (str != null) {
                aVar.put(str, this);
            }
            matrix.set(dVar.f15474j);
            ArrayList arrayList = dVar.f15466b;
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                Object obj = arrayList.get(i10);
                if (obj instanceof d) {
                    this.f15466b.add(new d((d) obj, aVar));
                } else {
                    if (obj instanceof c) {
                        bVar = new c((c) obj);
                    } else {
                        if (!(obj instanceof b)) {
                            throw new IllegalStateException("Unknown object in the tree!");
                        }
                        bVar = new b((b) obj);
                    }
                    this.f15466b.add(bVar);
                    Object obj2 = bVar.f15478a;
                    if (obj2 != null) {
                        aVar.put(obj2, bVar);
                    }
                }
            }
        }

        public final void a() {
            this.f15474j.reset();
            this.f15474j.postTranslate(-this.f15468d, -this.f15469e);
            this.f15474j.postScale(this.f15470f, this.f15471g);
            this.f15474j.postRotate(this.f15467c, 0.0f, 0.0f);
            this.f15474j.postTranslate(this.f15472h + this.f15468d, this.f15473i + this.f15469e);
        }

        public final void b(TypedArray typedArray, XmlPullParser xmlPullParser) {
            this.f15476l = null;
            this.f15467c = k.getNamedFloat(typedArray, xmlPullParser, "rotation", 5, this.f15467c);
            this.f15468d = typedArray.getFloat(1, this.f15468d);
            this.f15469e = typedArray.getFloat(2, this.f15469e);
            this.f15470f = k.getNamedFloat(typedArray, xmlPullParser, "scaleX", 3, this.f15470f);
            this.f15471g = k.getNamedFloat(typedArray, xmlPullParser, "scaleY", 4, this.f15471g);
            this.f15472h = k.getNamedFloat(typedArray, xmlPullParser, "translateX", 6, this.f15472h);
            this.f15473i = k.getNamedFloat(typedArray, xmlPullParser, "translateY", 7, this.f15473i);
            String string = typedArray.getString(0);
            if (string != null) {
                this.f15477m = string;
            }
            a();
        }

        public String getGroupName() {
            return this.f15477m;
        }

        public Matrix getLocalMatrix() {
            return this.f15474j;
        }

        public float getPivotX() {
            return this.f15468d;
        }

        public float getPivotY() {
            return this.f15469e;
        }

        public float getRotation() {
            return this.f15467c;
        }

        public float getScaleX() {
            return this.f15470f;
        }

        public float getScaleY() {
            return this.f15471g;
        }

        public float getTranslateX() {
            return this.f15472h;
        }

        public float getTranslateY() {
            return this.f15473i;
        }

        public void inflate(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray typedArrayObtainAttributes = k.obtainAttributes(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f15419b);
            b(typedArrayObtainAttributes, xmlPullParser);
            typedArrayObtainAttributes.recycle();
        }

        @Override // androidx.vectordrawable.graphics.drawable.h.e
        public boolean isStateful() {
            for (int i10 = 0; i10 < this.f15466b.size(); i10++) {
                if (((e) this.f15466b.get(i10)).isStateful()) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.vectordrawable.graphics.drawable.h.e
        public boolean onStateChanged(int[] iArr) {
            boolean zOnStateChanged = false;
            for (int i10 = 0; i10 < this.f15466b.size(); i10++) {
                zOnStateChanged |= ((e) this.f15466b.get(i10)).onStateChanged(iArr);
            }
            return zOnStateChanged;
        }

        public void setPivotX(float f10) {
            if (f10 != this.f15468d) {
                this.f15468d = f10;
                a();
            }
        }

        public void setPivotY(float f10) {
            if (f10 != this.f15469e) {
                this.f15469e = f10;
                a();
            }
        }

        public void setRotation(float f10) {
            if (f10 != this.f15467c) {
                this.f15467c = f10;
                a();
            }
        }

        public void setScaleX(float f10) {
            if (f10 != this.f15470f) {
                this.f15470f = f10;
                a();
            }
        }

        public void setScaleY(float f10) {
            if (f10 != this.f15471g) {
                this.f15471g = f10;
                a();
            }
        }

        public void setTranslateX(float f10) {
            if (f10 != this.f15472h) {
                this.f15472h = f10;
                a();
            }
        }

        public void setTranslateY(float f10) {
            if (f10 != this.f15473i) {
                this.f15473i = f10;
                a();
            }
        }

        public d() {
            super();
            this.f15465a = new Matrix();
            this.f15466b = new ArrayList();
            this.f15467c = 0.0f;
            this.f15468d = 0.0f;
            this.f15469e = 0.0f;
            this.f15470f = 1.0f;
            this.f15471g = 1.0f;
            this.f15472h = 0.0f;
            this.f15473i = 0.0f;
            this.f15474j = new Matrix();
            this.f15477m = null;
        }
    }
}
