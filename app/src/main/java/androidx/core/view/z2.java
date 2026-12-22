package androidx.core.view;

import android.annotation.SuppressLint;
import android.view.WindowInsetsAnimationController;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class z2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f12765a;

    public static class a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WindowInsetsAnimationController f12766a;

        public a(WindowInsetsAnimationController windowInsetsAnimationController) {
            this.f12766a = windowInsetsAnimationController;
        }

        @Override // androidx.core.view.z2.b
        public void a(boolean z10) {
            this.f12766a.finish(z10);
        }

        @Override // androidx.core.view.z2.b
        public boolean b() {
            return this.f12766a.isCancelled();
        }

        @Override // androidx.core.view.z2.b
        public boolean c() {
            return this.f12766a.isFinished();
        }

        @Override // androidx.core.view.z2.b
        public float getCurrentAlpha() {
            return this.f12766a.getCurrentAlpha();
        }

        @Override // androidx.core.view.z2.b
        public float getCurrentFraction() {
            return this.f12766a.getCurrentFraction();
        }

        @Override // androidx.core.view.z2.b
        @NonNull
        public androidx.core.graphics.d getCurrentInsets() {
            return androidx.core.graphics.d.toCompatInsets(this.f12766a.getCurrentInsets());
        }

        @Override // androidx.core.view.z2.b
        @NonNull
        public androidx.core.graphics.d getHiddenStateInsets() {
            return androidx.core.graphics.d.toCompatInsets(this.f12766a.getHiddenStateInsets());
        }

        @Override // androidx.core.view.z2.b
        @NonNull
        public androidx.core.graphics.d getShownStateInsets() {
            return androidx.core.graphics.d.toCompatInsets(this.f12766a.getShownStateInsets());
        }

        @Override // androidx.core.view.z2.b
        @SuppressLint({"WrongConstant"})
        public int getTypes() {
            return this.f12766a.getTypes();
        }

        @Override // androidx.core.view.z2.b
        public void setInsetsAndAlpha(androidx.core.graphics.d dVar, float f10, float f11) {
            this.f12766a.setInsetsAndAlpha(dVar == null ? null : dVar.toPlatformInsets(), f10, f11);
        }
    }

    public static class b {
        public abstract void a(boolean z10);

        public abstract boolean b();

        public abstract boolean c();

        public float getCurrentAlpha() {
            return 0.0f;
        }

        public float getCurrentFraction() {
            return 0.0f;
        }

        @NonNull
        public androidx.core.graphics.d getCurrentInsets() {
            return androidx.core.graphics.d.NONE;
        }

        @NonNull
        public androidx.core.graphics.d getHiddenStateInsets() {
            return androidx.core.graphics.d.NONE;
        }

        @NonNull
        public androidx.core.graphics.d getShownStateInsets() {
            return androidx.core.graphics.d.NONE;
        }

        public int getTypes() {
            return 0;
        }

        public void setInsetsAndAlpha(androidx.core.graphics.d dVar, float f10, float f11) {
        }
    }

    public z2(WindowInsetsAnimationController windowInsetsAnimationController) {
        this.f12765a = new a(windowInsetsAnimationController);
    }

    public void finish(boolean z10) {
        this.f12765a.a(z10);
    }

    public float getCurrentAlpha() {
        return this.f12765a.getCurrentAlpha();
    }

    public float getCurrentFraction() {
        return this.f12765a.getCurrentFraction();
    }

    @NonNull
    public androidx.core.graphics.d getCurrentInsets() {
        return this.f12765a.getCurrentInsets();
    }

    @NonNull
    public androidx.core.graphics.d getHiddenStateInsets() {
        return this.f12765a.getHiddenStateInsets();
    }

    @NonNull
    public androidx.core.graphics.d getShownStateInsets() {
        return this.f12765a.getShownStateInsets();
    }

    public int getTypes() {
        return this.f12765a.getTypes();
    }

    public boolean isCancelled() {
        return this.f12765a.b();
    }

    public boolean isFinished() {
        return this.f12765a.c();
    }

    public boolean isReady() {
        return (isFinished() || isCancelled()) ? false : true;
    }

    public void setInsetsAndAlpha(androidx.core.graphics.d dVar, float f10, float f11) {
        this.f12765a.setInsetsAndAlpha(dVar, f10, f11);
    }
}
