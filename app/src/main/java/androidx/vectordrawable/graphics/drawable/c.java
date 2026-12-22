package androidx.vectordrawable.graphics.drawable;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import androidx.annotation.NonNull;
import androidx.constraintlayout.core.motion.utils.x;
import androidx.vectordrawable.graphics.drawable.b;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import v4.k;

/* JADX INFO: loaded from: classes3.dex */
public class c extends g implements androidx.vectordrawable.graphics.drawable.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C0231c f15425b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f15426c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArgbEvaluator f15427d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d f15428e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Animator.AnimatorListener f15429f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList f15430g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Drawable.Callback f15431h;

    public class a implements Drawable.Callback {
        public a() {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
            c.this.invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
            c.this.scheduleSelf(runnable, j10);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            c.this.unscheduleSelf(runnable);
        }
    }

    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ArrayList arrayList = new ArrayList(c.this.f15430g);
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((b.a) arrayList.get(i10)).onAnimationEnd(c.this);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            ArrayList arrayList = new ArrayList(c.this.f15430g);
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((b.a) arrayList.get(i10)).onAnimationStart(c.this);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.c$c, reason: collision with other inner class name */
    public static class C0231c extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f15434a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public h f15435b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public AnimatorSet f15436c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public ArrayList f15437d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public androidx.collection.a f15438e;

        public C0231c(Context context, C0231c c0231c, Drawable.Callback callback, Resources resources) {
            if (c0231c != null) {
                this.f15434a = c0231c.f15434a;
                h hVar = c0231c.f15435b;
                if (hVar != null) {
                    Drawable.ConstantState constantState = hVar.getConstantState();
                    if (resources != null) {
                        this.f15435b = (h) constantState.newDrawable(resources);
                    } else {
                        this.f15435b = (h) constantState.newDrawable();
                    }
                    h hVar2 = (h) this.f15435b.mutate();
                    this.f15435b = hVar2;
                    hVar2.setCallback(callback);
                    this.f15435b.setBounds(c0231c.f15435b.getBounds());
                    this.f15435b.f(false);
                }
                ArrayList arrayList = c0231c.f15437d;
                if (arrayList != null) {
                    int size = arrayList.size();
                    this.f15437d = new ArrayList(size);
                    this.f15438e = new androidx.collection.a(size);
                    for (int i10 = 0; i10 < size; i10++) {
                        Animator animator = (Animator) c0231c.f15437d.get(i10);
                        Animator animatorClone = animator.clone();
                        String str = (String) c0231c.f15438e.get(animator);
                        animatorClone.setTarget(this.f15435b.b(str));
                        this.f15437d.add(animatorClone);
                        this.f15438e.put(animatorClone, str);
                    }
                    setupAnimatorSet();
                }
            }
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f15434a;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }

        public void setupAnimatorSet() {
            if (this.f15436c == null) {
                this.f15436c = new AnimatorSet();
            }
            this.f15436c.playTogether(this.f15437d);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }
    }

    public c() {
        this(null, null, null);
    }

    public static void a(AnimatedVectorDrawable animatedVectorDrawable, b.a aVar) {
        animatedVectorDrawable.registerAnimationCallback(aVar.getPlatformCallback());
    }

    public static c create(@NonNull Context context, int i10) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            c cVar = new c(context);
            Drawable drawable = v4.h.getDrawable(context.getResources(), i10, context.getTheme());
            cVar.f15442a = drawable;
            drawable.setCallback(cVar.f15431h);
            cVar.f15428e = new d(cVar.f15442a.getConstantState());
            return cVar;
        }
        try {
            XmlResourceParser xml = context.getResources().getXml(i10);
            AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    break;
                }
            } while (next != 1);
            if (next == 2) {
                return createFromXmlInner(context, context.getResources(), xml, attributeSetAsAttributeSet, context.getTheme());
            }
            throw new XmlPullParserException("No start tag found");
        } catch (IOException e10) {
            Log.e("AnimatedVDCompat", "parser error", e10);
            return null;
        } catch (XmlPullParserException e11) {
            Log.e("AnimatedVDCompat", "parser error", e11);
            return null;
        }
    }

    public static c createFromXmlInner(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        c cVar = new c(context);
        cVar.inflate(resources, xmlPullParser, attributeSet, theme);
        return cVar;
    }

    public static boolean d(AnimatedVectorDrawable animatedVectorDrawable, b.a aVar) {
        return animatedVectorDrawable.unregisterAnimationCallback(aVar.getPlatformCallback());
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f15442a;
        if (drawable != null) {
            w4.a.applyTheme(drawable, theme);
        }
    }

    public final void b() {
        Animator.AnimatorListener animatorListener = this.f15429f;
        if (animatorListener != null) {
            this.f15425b.f15436c.removeListener(animatorListener);
            this.f15429f = null;
        }
    }

    public final void c(String str, Animator animator) {
        animator.setTarget(this.f15425b.f15435b.b(str));
        C0231c c0231c = this.f15425b;
        if (c0231c.f15437d == null) {
            c0231c.f15437d = new ArrayList();
            this.f15425b.f15438e = new androidx.collection.a();
        }
        this.f15425b.f15437d.add(animator);
        this.f15425b.f15438e.put(animator, str);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f15442a;
        if (drawable != null) {
            return w4.a.canApplyTheme(drawable);
        }
        return false;
    }

    @Override // androidx.vectordrawable.graphics.drawable.b
    public void clearAnimationCallbacks() {
        Drawable drawable = this.f15442a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).clearAnimationCallbacks();
            return;
        }
        b();
        ArrayList arrayList = this.f15430g;
        if (arrayList == null) {
            return;
        }
        arrayList.clear();
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f15442a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        this.f15425b.f15435b.draw(canvas);
        if (this.f15425b.f15436c.isStarted()) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f15442a;
        return drawable != null ? w4.a.getAlpha(drawable) : this.f15425b.f15435b.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f15442a;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f15425b.f15434a;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f15442a;
        return drawable != null ? w4.a.getColorFilter(drawable) : this.f15425b.f15435b.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f15442a == null || Build.VERSION.SDK_INT < 24) {
            return null;
        }
        return new d(this.f15442a.getConstantState());
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f15442a;
        return drawable != null ? drawable.getIntrinsicHeight() : this.f15425b.f15435b.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f15442a;
        return drawable != null ? drawable.getIntrinsicWidth() : this.f15425b.f15435b.getIntrinsicWidth();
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
        return drawable != null ? drawable.getOpacity() : this.f15425b.f15435b.getOpacity();
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        Drawable drawable = this.f15442a;
        if (drawable != null) {
            w4.a.inflate(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if ("animated-vector".equals(name)) {
                    TypedArray typedArrayObtainAttributes = k.obtainAttributes(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f15422e);
                    int resourceId = typedArrayObtainAttributes.getResourceId(0, 0);
                    if (resourceId != 0) {
                        h hVarCreate = h.create(resources, resourceId, theme);
                        hVarCreate.f(false);
                        hVarCreate.setCallback(this.f15431h);
                        h hVar = this.f15425b.f15435b;
                        if (hVar != null) {
                            hVar.setCallback(null);
                        }
                        this.f15425b.f15435b = hVarCreate;
                    }
                    typedArrayObtainAttributes.recycle();
                } else if (x.a.S_TARGET.equals(name)) {
                    TypedArray typedArrayObtainAttributes2 = resources.obtainAttributes(attributeSet, androidx.vectordrawable.graphics.drawable.a.f15423f);
                    String string = typedArrayObtainAttributes2.getString(0);
                    int resourceId2 = typedArrayObtainAttributes2.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.f15426c;
                        if (context == null) {
                            typedArrayObtainAttributes2.recycle();
                            throw new IllegalStateException("Context can't be null when inflating animators");
                        }
                        c(string, e.loadAnimator(context, resourceId2));
                    }
                    typedArrayObtainAttributes2.recycle();
                } else {
                    continue;
                }
            }
            eventType = xmlPullParser.next();
        }
        this.f15425b.setupAnimatorSet();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f15442a;
        return drawable != null ? w4.a.isAutoMirrored(drawable) : this.f15425b.f15435b.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        Drawable drawable = this.f15442a;
        return drawable != null ? ((AnimatedVectorDrawable) drawable).isRunning() : this.f15425b.f15436c.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.f15442a;
        return drawable != null ? drawable.isStateful() : this.f15425b.f15435b.isStateful();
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
        }
        return this;
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.f15442a;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.f15425b.f15435b.setBounds(rect);
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public boolean onLevelChange(int i10) {
        Drawable drawable = this.f15442a;
        return drawable != null ? drawable.setLevel(i10) : this.f15425b.f15435b.setLevel(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f15442a;
        return drawable != null ? drawable.setState(iArr) : this.f15425b.f15435b.setState(iArr);
    }

    @Override // androidx.vectordrawable.graphics.drawable.b
    public void registerAnimationCallback(@NonNull b.a aVar) {
        Drawable drawable = this.f15442a;
        if (drawable != null) {
            a((AnimatedVectorDrawable) drawable, aVar);
            return;
        }
        if (aVar == null) {
            return;
        }
        if (this.f15430g == null) {
            this.f15430g = new ArrayList();
        }
        if (this.f15430g.contains(aVar)) {
            return;
        }
        this.f15430g.add(aVar);
        if (this.f15429f == null) {
            this.f15429f = new b();
        }
        this.f15425b.f15436c.addListener(this.f15429f);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        Drawable drawable = this.f15442a;
        if (drawable != null) {
            drawable.setAlpha(i10);
        } else {
            this.f15425b.f15435b.setAlpha(i10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z10) {
        Drawable drawable = this.f15442a;
        if (drawable != null) {
            w4.a.setAutoMirrored(drawable, z10);
        } else {
            this.f15425b.f15435b.setAutoMirrored(z10);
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
            this.f15425b.f15435b.setTint(i10);
        }
    }

    @Override // android.graphics.drawable.Drawable, w4.e
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f15442a;
        if (drawable != null) {
            w4.a.setTintList(drawable, colorStateList);
        } else {
            this.f15425b.f15435b.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable, w4.e
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f15442a;
        if (drawable != null) {
            w4.a.setTintMode(drawable, mode);
        } else {
            this.f15425b.f15435b.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        Drawable drawable = this.f15442a;
        if (drawable != null) {
            return drawable.setVisible(z10, z11);
        }
        this.f15425b.f15435b.setVisible(z10, z11);
        return super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Drawable drawable = this.f15442a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
        } else {
            if (this.f15425b.f15436c.isStarted()) {
                return;
            }
            this.f15425b.f15436c.start();
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        Drawable drawable = this.f15442a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.f15425b.f15436c.end();
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.b
    public boolean unregisterAnimationCallback(@NonNull b.a aVar) {
        Drawable drawable = this.f15442a;
        if (drawable != null) {
            d((AnimatedVectorDrawable) drawable, aVar);
        }
        ArrayList arrayList = this.f15430g;
        if (arrayList == null || aVar == null) {
            return false;
        }
        boolean zRemove = arrayList.remove(aVar);
        if (this.f15430g.size() == 0) {
            b();
        }
        return zRemove;
    }

    public c(Context context) {
        this(context, null, null);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f15442a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f15425b.f15435b.setColorFilter(colorFilter);
        }
    }

    public static class d extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Drawable.ConstantState f15439a;

        public d(Drawable.ConstantState constantState) {
            this.f15439a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f15439a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f15439a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            c cVar = new c();
            Drawable drawableNewDrawable = this.f15439a.newDrawable();
            cVar.f15442a = drawableNewDrawable;
            drawableNewDrawable.setCallback(cVar.f15431h);
            return cVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            c cVar = new c();
            Drawable drawableNewDrawable = this.f15439a.newDrawable(resources);
            cVar.f15442a = drawableNewDrawable;
            drawableNewDrawable.setCallback(cVar.f15431h);
            return cVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            c cVar = new c();
            Drawable drawableNewDrawable = this.f15439a.newDrawable(resources, theme);
            cVar.f15442a = drawableNewDrawable;
            drawableNewDrawable.setCallback(cVar.f15431h);
            return cVar;
        }
    }

    public c(Context context, C0231c c0231c, Resources resources) {
        this.f15427d = null;
        this.f15429f = null;
        this.f15430g = null;
        a aVar = new a();
        this.f15431h = aVar;
        this.f15426c = context;
        if (c0231c != null) {
            this.f15425b = c0231c;
        } else {
            this.f15425b = new C0231c(context, c0231c, aVar, resources);
        }
    }

    public static void clearAnimationCallbacks(Drawable drawable) {
        if (drawable instanceof Animatable) {
            if (Build.VERSION.SDK_INT >= 24) {
                ((AnimatedVectorDrawable) drawable).clearAnimationCallbacks();
            } else {
                ((c) drawable).clearAnimationCallbacks();
            }
        }
    }

    public static boolean unregisterAnimationCallback(Drawable drawable, b.a aVar) {
        if (drawable == null || aVar == null || !(drawable instanceof Animatable)) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            return d((AnimatedVectorDrawable) drawable, aVar);
        }
        return ((c) drawable).unregisterAnimationCallback(aVar);
    }

    public static void registerAnimationCallback(Drawable drawable, b.a aVar) {
        if (drawable == null || aVar == null || !(drawable instanceof Animatable)) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            a((AnimatedVectorDrawable) drawable, aVar);
        } else {
            ((c) drawable).registerAnimationCallback(aVar);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        inflate(resources, xmlPullParser, attributeSet, null);
    }
}
