package androidx.constraintlayout.motion.widget;

import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j extends e {
    protected static final float SELECTION_SLOPE = 20.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11665e = e.UNSET;

    @Override // androidx.constraintlayout.motion.widget.e
    public void getAttributeNames(HashSet hashSet) {
    }

    public abstract boolean intersects(int i10, int i11, RectF rectF, RectF rectF2, float f10, float f11);

    public abstract void positionAttributes(View view, RectF rectF, RectF rectF2, float f10, float f11, String[] strArr, float[] fArr);
}
