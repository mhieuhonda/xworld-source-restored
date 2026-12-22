package d5;

import android.graphics.Path;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: d5.a$a, reason: collision with other inner class name */
    public static class C0349a {
        public static Interpolator a(float f10, float f11) {
            return new PathInterpolator(f10, f11);
        }

        public static Interpolator b(float f10, float f11, float f12, float f13) {
            return new PathInterpolator(f10, f11, f12, f13);
        }

        public static Interpolator c(Path path) {
            return new PathInterpolator(path);
        }
    }

    @NonNull
    public static Interpolator create(@NonNull Path path) {
        return C0349a.c(path);
    }

    @NonNull
    public static Interpolator create(float f10, float f11) {
        return C0349a.a(f10, f11);
    }

    @NonNull
    public static Interpolator create(float f10, float f11, float f12, float f13) {
        return C0349a.b(f10, f11, f12, f13);
    }
}
