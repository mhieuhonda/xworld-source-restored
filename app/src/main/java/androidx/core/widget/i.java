package androidx.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.EdgeEffect;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EdgeEffect f12836a;

    public static class a {
        public static void a(EdgeEffect edgeEffect, float f10, float f11) {
            edgeEffect.onPull(f10, f11);
        }
    }

    public static class b {
        public static EdgeEffect create(Context context, AttributeSet attributeSet) {
            try {
                return new EdgeEffect(context, attributeSet);
            } catch (Throwable unused) {
                return new EdgeEffect(context);
            }
        }

        public static float getDistance(EdgeEffect edgeEffect) {
            try {
                return edgeEffect.getDistance();
            } catch (Throwable unused) {
                return 0.0f;
            }
        }

        public static float onPullDistance(EdgeEffect edgeEffect, float f10, float f11) {
            try {
                return edgeEffect.onPullDistance(f10, f11);
            } catch (Throwable unused) {
                edgeEffect.onPull(f10, f11);
                return 0.0f;
            }
        }
    }

    @Deprecated
    public i(Context context) {
        this.f12836a = new EdgeEffect(context);
    }

    @NonNull
    public static EdgeEffect create(@NonNull Context context, AttributeSet attributeSet) {
        return Build.VERSION.SDK_INT >= 31 ? b.create(context, attributeSet) : new EdgeEffect(context);
    }

    public static float getDistance(@NonNull EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return b.getDistance(edgeEffect);
        }
        return 0.0f;
    }

    public static float onPullDistance(@NonNull EdgeEffect edgeEffect, float f10, float f11) {
        if (Build.VERSION.SDK_INT >= 31) {
            return b.onPullDistance(edgeEffect, f10, f11);
        }
        onPull(edgeEffect, f10, f11);
        return f10;
    }

    @Deprecated
    public boolean draw(Canvas canvas) {
        return this.f12836a.draw(canvas);
    }

    @Deprecated
    public void finish() {
        this.f12836a.finish();
    }

    @Deprecated
    public boolean isFinished() {
        return this.f12836a.isFinished();
    }

    @Deprecated
    public boolean onAbsorb(int i10) {
        this.f12836a.onAbsorb(i10);
        return true;
    }

    @Deprecated
    public boolean onPull(float f10) {
        this.f12836a.onPull(f10);
        return true;
    }

    @Deprecated
    public boolean onRelease() {
        this.f12836a.onRelease();
        return this.f12836a.isFinished();
    }

    @Deprecated
    public void setSize(int i10, int i11) {
        this.f12836a.setSize(i10, i11);
    }

    @Deprecated
    public boolean onPull(float f10, float f11) {
        onPull(this.f12836a, f10, f11);
        return true;
    }

    public static void onPull(@NonNull EdgeEffect edgeEffect, float f10, float f11) {
        a.a(edgeEffect, f10, f11);
    }
}
