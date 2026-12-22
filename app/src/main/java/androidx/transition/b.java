package androidx.transition;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes3.dex */
public class b extends h {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float f15265g = (float) Math.tan(Math.toRadians(35.0d));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f15266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f15267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f15268c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f15269d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f15270e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f15271f;

    public b() {
        this.f15266a = 0.0f;
        this.f15267b = 0.0f;
        this.f15268c = 70.0f;
        this.f15269d = 0.0f;
        this.f15270e = 0.0f;
        this.f15271f = f15265g;
    }

    public static float a(float f10) {
        if (f10 < 0.0f || f10 > 90.0f) {
            throw new IllegalArgumentException("Arc must be between 0 and 90 degrees");
        }
        return (float) Math.tan(Math.toRadians(f10 / 2.0f));
    }

    public float getMaximumAngle() {
        return this.f15268c;
    }

    public float getMinimumHorizontalAngle() {
        return this.f15266a;
    }

    public float getMinimumVerticalAngle() {
        return this.f15267b;
    }

    @Override // androidx.transition.h
    @NonNull
    public Path getPath(float f10, float f11, float f12, float f13) {
        float f14;
        float f15;
        float f16;
        Path path = new Path();
        path.moveTo(f10, f11);
        float f17 = f12 - f10;
        float f18 = f13 - f11;
        float f19 = (f17 * f17) + (f18 * f18);
        float f20 = (f10 + f12) / 2.0f;
        float f21 = (f11 + f13) / 2.0f;
        float f22 = 0.25f * f19;
        boolean z10 = f11 > f13;
        if (Math.abs(f17) < Math.abs(f18)) {
            float fAbs = Math.abs(f19 / (f18 * 2.0f));
            if (z10) {
                f15 = fAbs + f13;
                f14 = f12;
            } else {
                f15 = fAbs + f11;
                f14 = f10;
            }
            f16 = this.f15270e;
        } else {
            float f23 = f19 / (f17 * 2.0f);
            if (z10) {
                f15 = f11;
                f14 = f23 + f10;
            } else {
                f14 = f12 - f23;
                f15 = f13;
            }
            f16 = this.f15269d;
        }
        float f24 = f22 * f16 * f16;
        float f25 = f20 - f14;
        float f26 = f21 - f15;
        float f27 = (f25 * f25) + (f26 * f26);
        float f28 = this.f15271f;
        float f29 = f22 * f28 * f28;
        if (f27 >= f24) {
            f24 = f27 > f29 ? f29 : 0.0f;
        }
        if (f24 != 0.0f) {
            float fSqrt = (float) Math.sqrt(f24 / f27);
            f14 = ((f14 - f20) * fSqrt) + f20;
            f15 = f21 + (fSqrt * (f15 - f21));
        }
        path.cubicTo((f10 + f14) / 2.0f, (f11 + f15) / 2.0f, (f14 + f12) / 2.0f, (f15 + f13) / 2.0f, f12, f13);
        return path;
    }

    public void setMaximumAngle(float f10) {
        this.f15268c = f10;
        this.f15271f = a(f10);
    }

    public void setMinimumHorizontalAngle(float f10) {
        this.f15266a = f10;
        this.f15269d = a(f10);
    }

    public void setMinimumVerticalAngle(float f10) {
        this.f15267b = f10;
        this.f15270e = a(f10);
    }

    @SuppressLint({"RestrictedApi"})
    public b(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f15266a = 0.0f;
        this.f15267b = 0.0f;
        this.f15268c = 70.0f;
        this.f15269d = 0.0f;
        this.f15270e = 0.0f;
        this.f15271f = f15265g;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m.f15358j);
        XmlPullParser xmlPullParser = (XmlPullParser) attributeSet;
        setMinimumVerticalAngle(v4.k.getNamedFloat(typedArrayObtainStyledAttributes, xmlPullParser, "minimumVerticalAngle", 1, 0.0f));
        setMinimumHorizontalAngle(v4.k.getNamedFloat(typedArrayObtainStyledAttributes, xmlPullParser, "minimumHorizontalAngle", 0, 0.0f));
        setMaximumAngle(v4.k.getNamedFloat(typedArrayObtainStyledAttributes, xmlPullParser, "maximumAngle", 2, 70.0f));
        typedArrayObtainStyledAttributes.recycle();
    }
}
