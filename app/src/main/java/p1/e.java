package p1;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.StateSet;
import androidx.annotation.NonNull;
import androidx.appcompat.resources.R$styleable;
import androidx.appcompat.widget.e0;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p1.b;
import v4.k;

/* JADX INFO: loaded from: classes.dex */
public class e extends b {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public a f37437m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f37438n;

    public static class a extends b.d {
        public int[][] J;

        public a(a aVar, e eVar, Resources resources) {
            super(aVar, eVar, resources);
            if (aVar != null) {
                this.J = aVar.J;
            } else {
                this.J = new int[c()][];
            }
        }

        @Override // p1.b.d
        public void e() {
            int[][] iArr = this.J;
            int[][] iArr2 = new int[iArr.length][];
            for (int length = iArr.length - 1; length >= 0; length--) {
                int[] iArr3 = this.J[length];
                iArr2[length] = iArr3 != null ? (int[]) iArr3.clone() : null;
            }
            this.J = iArr2;
        }

        @Override // p1.b.d
        public void growArray(int i10, int i11) {
            super.growArray(i10, i11);
            int[][] iArr = new int[i11][];
            System.arraycopy(this.J, 0, iArr, 0, i10);
            this.J = iArr;
        }

        public int i(int[] iArr, Drawable drawable) {
            int iAddChild = addChild(drawable);
            this.J[iAddChild] = iArr;
            return iAddChild;
        }

        public int j(int[] iArr) {
            int[][] iArr2 = this.J;
            int childCount = getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                if (StateSet.stateSetMatches(iArr2[i10], iArr)) {
                    return i10;
                }
            }
            return -1;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable() {
            return new e(this, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable(Resources resources) {
            return new e(this, resources);
        }
    }

    public e() {
        this(null, null);
    }

    private void l(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        a aVar = this.f37437m;
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            int next2 = xmlPullParser.next();
            if (next2 == 1) {
                return;
            }
            int depth2 = xmlPullParser.getDepth();
            if (depth2 < depth && next2 == 3) {
                return;
            }
            if (next2 == 2 && depth2 <= depth && xmlPullParser.getName().equals("item")) {
                TypedArray typedArrayObtainAttributes = k.obtainAttributes(resources, theme, attributeSet, R$styleable.StateListDrawableItem);
                int resourceId = typedArrayObtainAttributes.getResourceId(R$styleable.StateListDrawableItem_android_drawable, -1);
                Drawable drawable = resourceId > 0 ? e0.get().getDrawable(context, resourceId) : null;
                typedArrayObtainAttributes.recycle();
                int[] iArrK = k(attributeSet);
                if (drawable == null) {
                    do {
                        next = xmlPullParser.next();
                    } while (next == 4);
                    if (next != 2) {
                        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
                    }
                    drawable = q1.a.createFromXmlInner(resources, xmlPullParser, attributeSet, theme);
                }
                aVar.i(iArrK, drawable);
            }
        }
    }

    private void m(TypedArray typedArray) {
        a aVar = this.f37437m;
        aVar.f37401d |= q1.a.getChangingConfigurations(typedArray);
        aVar.f37406i = typedArray.getBoolean(R$styleable.StateListDrawable_android_variablePadding, aVar.f37406i);
        aVar.f37409l = typedArray.getBoolean(R$styleable.StateListDrawable_android_constantSize, aVar.f37409l);
        aVar.A = typedArray.getInt(R$styleable.StateListDrawable_android_enterFadeDuration, aVar.A);
        aVar.f37394B = typedArray.getInt(R$styleable.StateListDrawable_android_exitFadeDuration, aVar.f37394B);
        aVar.f37421x = typedArray.getBoolean(R$styleable.StateListDrawable_android_dither, aVar.f37421x);
    }

    public void addState(int[] iArr, Drawable drawable) {
        if (drawable != null) {
            this.f37437m.i(iArr, drawable);
            onStateChange(getState());
        }
    }

    @Override // p1.b, android.graphics.drawable.Drawable
    public void applyTheme(@NonNull Resources.Theme theme) {
        super.applyTheme(theme);
        onStateChange(getState());
    }

    @Override // p1.b
    public void h(b.d dVar) {
        super.h(dVar);
        if (dVar instanceof a) {
            this.f37437m = (a) dVar;
        }
    }

    public void inflate(@NonNull Context context, @NonNull Resources resources, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = k.obtainAttributes(resources, theme, attributeSet, R$styleable.StateListDrawable);
        setVisible(typedArrayObtainAttributes.getBoolean(R$styleable.StateListDrawable_android_visible, true), true);
        m(typedArrayObtainAttributes);
        i(resources);
        typedArrayObtainAttributes.recycle();
        l(context, resources, xmlPullParser, attributeSet, theme);
        onStateChange(getState());
    }

    @Override // p1.b, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // p1.b
    public a j() {
        return new a(this.f37437m, this, null);
    }

    public int[] k(AttributeSet attributeSet) {
        int attributeCount = attributeSet.getAttributeCount();
        int[] iArr = new int[attributeCount];
        int i10 = 0;
        for (int i11 = 0; i11 < attributeCount; i11++) {
            int attributeNameResource = attributeSet.getAttributeNameResource(i11);
            if (attributeNameResource != 0 && attributeNameResource != 16842960 && attributeNameResource != 16843161) {
                int i12 = i10 + 1;
                if (!attributeSet.getAttributeBooleanValue(i11, false)) {
                    attributeNameResource = -attributeNameResource;
                }
                iArr[i10] = attributeNameResource;
                i10 = i12;
            }
        }
        return StateSet.trimStateSet(iArr, i10);
    }

    @Override // p1.b, android.graphics.drawable.Drawable
    @NonNull
    public Drawable mutate() {
        if (!this.f37438n && super.mutate() == this) {
            this.f37437m.e();
            this.f37438n = true;
        }
        return this;
    }

    @Override // p1.b, android.graphics.drawable.Drawable
    public boolean onStateChange(@NonNull int[] iArr) {
        boolean zOnStateChange = super.onStateChange(iArr);
        int iJ = this.f37437m.j(iArr);
        if (iJ < 0) {
            iJ = this.f37437m.j(StateSet.WILD_CARD);
        }
        return g(iJ) || zOnStateChange;
    }

    public e(a aVar, Resources resources) {
        h(new a(aVar, this, resources));
        onStateChange(getState());
    }

    public e(a aVar) {
        if (aVar != null) {
            h(aVar);
        }
    }
}
