package androidx.transition;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes3.dex */
public class i extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Path f15335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path f15336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matrix f15337c;

    public i() {
        Path path = new Path();
        this.f15336b = path;
        this.f15337c = new Matrix();
        path.lineTo(1.0f, 0.0f);
        this.f15335a = path;
    }

    public static float a(float f10, float f11) {
        return (float) Math.sqrt((f10 * f10) + (f11 * f11));
    }

    @Override // androidx.transition.h
    @NonNull
    public Path getPath(float f10, float f11, float f12, float f13) {
        float f14 = f12 - f10;
        float f15 = f13 - f11;
        float fA = a(f14, f15);
        double dAtan2 = Math.atan2(f15, f14);
        this.f15337c.setScale(fA, fA);
        this.f15337c.postRotate((float) Math.toDegrees(dAtan2));
        this.f15337c.postTranslate(f10, f11);
        Path path = new Path();
        this.f15336b.transform(this.f15337c, path);
        return path;
    }

    public Path getPatternPath() {
        return this.f15335a;
    }

    public void setPatternPath(Path path) {
        PathMeasure pathMeasure = new PathMeasure(path, false);
        float[] fArr = new float[2];
        pathMeasure.getPosTan(pathMeasure.getLength(), fArr, null);
        float f10 = fArr[0];
        float f11 = fArr[1];
        pathMeasure.getPosTan(0.0f, fArr, null);
        float f12 = fArr[0];
        float f13 = fArr[1];
        if (f12 == f10 && f13 == f11) {
            throw new IllegalArgumentException("pattern must not end at the starting point");
        }
        this.f15337c.setTranslate(-f12, -f13);
        float f14 = f10 - f12;
        float f15 = f11 - f13;
        float fA = 1.0f / a(f14, f15);
        this.f15337c.postScale(fA, fA);
        this.f15337c.postRotate((float) Math.toDegrees(-Math.atan2(f15, f14)));
        path.transform(this.f15337c, this.f15336b);
        this.f15335a = path;
    }

    @SuppressLint({"RestrictedApi"})
    public i(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        this.f15336b = new Path();
        this.f15337c = new Matrix();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m.f15359k);
        try {
            String namedString = v4.k.getNamedString(typedArrayObtainStyledAttributes, (XmlPullParser) attributeSet, "patternPathData", 0);
            if (namedString != null) {
                setPatternPath(androidx.core.graphics.f.createPathFromPathData(namedString));
                return;
            }
            throw new RuntimeException("pathData must be supplied for patternPathMotion");
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public i(Path path) {
        this.f15336b = new Path();
        this.f15337c = new Matrix();
        setPatternPath(path);
    }
}
