package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import v4.h;

/* JADX INFO: loaded from: classes.dex */
public class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f1463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TypedArray f1464b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TypedValue f1465c;

    public static class a {
        public static int a(TypedArray typedArray) {
            return typedArray.getChangingConfigurations();
        }

        public static int b(TypedArray typedArray, int i10) {
            return typedArray.getType(i10);
        }
    }

    public m0(Context context, TypedArray typedArray) {
        this.f1463a = context;
        this.f1464b = typedArray;
    }

    public static m0 obtainStyledAttributes(Context context, AttributeSet attributeSet, int[] iArr) {
        return new m0(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public boolean getBoolean(int i10, boolean z10) {
        return this.f1464b.getBoolean(i10, z10);
    }

    public int getChangingConfigurations() {
        return a.a(this.f1464b);
    }

    public int getColor(int i10, int i11) {
        return this.f1464b.getColor(i10, i11);
    }

    public ColorStateList getColorStateList(int i10) {
        int resourceId;
        ColorStateList colorStateList;
        return (!this.f1464b.hasValue(i10) || (resourceId = this.f1464b.getResourceId(i10, 0)) == 0 || (colorStateList = o1.a.getColorStateList(this.f1463a, resourceId)) == null) ? this.f1464b.getColorStateList(i10) : colorStateList;
    }

    public float getDimension(int i10, float f10) {
        return this.f1464b.getDimension(i10, f10);
    }

    public int getDimensionPixelOffset(int i10, int i11) {
        return this.f1464b.getDimensionPixelOffset(i10, i11);
    }

    public int getDimensionPixelSize(int i10, int i11) {
        return this.f1464b.getDimensionPixelSize(i10, i11);
    }

    public Drawable getDrawable(int i10) {
        int resourceId;
        return (!this.f1464b.hasValue(i10) || (resourceId = this.f1464b.getResourceId(i10, 0)) == 0) ? this.f1464b.getDrawable(i10) : o1.a.getDrawable(this.f1463a, resourceId);
    }

    public Drawable getDrawableIfKnown(int i10) {
        int resourceId;
        if (!this.f1464b.hasValue(i10) || (resourceId = this.f1464b.getResourceId(i10, 0)) == 0) {
            return null;
        }
        return f.get().b(this.f1463a, resourceId, true);
    }

    public float getFloat(int i10, float f10) {
        return this.f1464b.getFloat(i10, f10);
    }

    public Typeface getFont(int i10, int i11, h.f fVar) {
        int resourceId = this.f1464b.getResourceId(i10, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f1465c == null) {
            this.f1465c = new TypedValue();
        }
        return v4.h.getFont(this.f1463a, resourceId, this.f1465c, i11, fVar);
    }

    public float getFraction(int i10, int i11, int i12, float f10) {
        return this.f1464b.getFraction(i10, i11, i12, f10);
    }

    public int getIndex(int i10) {
        return this.f1464b.getIndex(i10);
    }

    public int getIndexCount() {
        return this.f1464b.getIndexCount();
    }

    public int getInt(int i10, int i11) {
        return this.f1464b.getInt(i10, i11);
    }

    public int getInteger(int i10, int i11) {
        return this.f1464b.getInteger(i10, i11);
    }

    public int getLayoutDimension(int i10, String str) {
        return this.f1464b.getLayoutDimension(i10, str);
    }

    public String getNonResourceString(int i10) {
        return this.f1464b.getNonResourceString(i10);
    }

    public String getPositionDescription() {
        return this.f1464b.getPositionDescription();
    }

    public int getResourceId(int i10, int i11) {
        return this.f1464b.getResourceId(i10, i11);
    }

    public Resources getResources() {
        return this.f1464b.getResources();
    }

    public String getString(int i10) {
        return this.f1464b.getString(i10);
    }

    public CharSequence getText(int i10) {
        return this.f1464b.getText(i10);
    }

    public CharSequence[] getTextArray(int i10) {
        return this.f1464b.getTextArray(i10);
    }

    public int getType(int i10) {
        return a.b(this.f1464b, i10);
    }

    public boolean getValue(int i10, TypedValue typedValue) {
        return this.f1464b.getValue(i10, typedValue);
    }

    public TypedArray getWrappedTypeArray() {
        return this.f1464b;
    }

    public boolean hasValue(int i10) {
        return this.f1464b.hasValue(i10);
    }

    public int length() {
        return this.f1464b.length();
    }

    public TypedValue peekValue(int i10) {
        return this.f1464b.peekValue(i10);
    }

    public void recycle() {
        this.f1464b.recycle();
    }

    public static m0 obtainStyledAttributes(Context context, AttributeSet attributeSet, int[] iArr, int i10, int i11) {
        return new m0(context, context.obtainStyledAttributes(attributeSet, iArr, i10, i11));
    }

    public int getLayoutDimension(int i10, int i11) {
        return this.f1464b.getLayoutDimension(i10, i11);
    }

    public static m0 obtainStyledAttributes(Context context, int i10, int[] iArr) {
        return new m0(context, context.obtainStyledAttributes(i10, iArr));
    }
}
