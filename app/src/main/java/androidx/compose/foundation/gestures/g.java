package androidx.compose.foundation.gestures;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface g {

    @NotNull
    public static final a Companion = a.f4984a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f4984a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final androidx.compose.animation.core.f f4985b = androidx.compose.animation.core.g.spring$default(0.0f, 0.0f, null, 7, null);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final g f4986c = new C0057a();

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.g$a$a, reason: collision with other inner class name */
        public static final class C0057a implements g {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final androidx.compose.animation.core.f f4987a = a.f4984a.getDefaultScrollAnimationSpec();

            @Override // androidx.compose.foundation.gestures.g
            public float calculateScrollDistance(float f10, float f11, float f12) {
                float f13 = f11 + f10;
                if (f10 >= 0.0f && f13 <= f12) {
                    return 0.0f;
                }
                if (f10 < 0.0f && f13 > f12) {
                    return 0.0f;
                }
                float f14 = f13 - f12;
                return Math.abs(f10) < Math.abs(f14) ? f10 : f14;
            }

            @Override // androidx.compose.foundation.gestures.g
            @NotNull
            public androidx.compose.animation.core.f getScrollAnimationSpec() {
                return this.f4987a;
            }
        }

        @NotNull
        public final g getDefaultBringIntoViewSpec$foundation_release() {
            return f4986c;
        }

        @NotNull
        public final androidx.compose.animation.core.f getDefaultScrollAnimationSpec() {
            return f4985b;
        }
    }

    float calculateScrollDistance(float f10, float f11, float f12);

    @NotNull
    androidx.compose.animation.core.f getScrollAnimationSpec();
}
