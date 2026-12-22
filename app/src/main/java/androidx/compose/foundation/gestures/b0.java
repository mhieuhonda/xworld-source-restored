package androidx.compose.foundation.gestures;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class b0 {

    public static final class a extends b0 {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f4981a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f4982b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f4983c;

        public /* synthetic */ a(float f10, long j10, float f11, DefaultConstructorMarker defaultConstructorMarker) {
            this(f10, j10, f11);
        }

        /* JADX INFO: renamed from: getPanChange-F1C5BW0, reason: not valid java name */
        public final long m461getPanChangeF1C5BW0() {
            return this.f4982b;
        }

        public final float getRotationChange() {
            return this.f4983c;
        }

        public final float getZoomChange() {
            return this.f4981a;
        }

        public a(float f10, long j10, float f11) {
            super(null);
            this.f4981a = f10;
            this.f4982b = j10;
            this.f4983c = f11;
        }
    }

    public static final class b extends b0 {
        public static final int $stable = 0;

        @NotNull
        public static final b INSTANCE = new b();

        public b() {
            super(null);
        }
    }

    public static final class c extends b0 {
        public static final int $stable = 0;

        @NotNull
        public static final c INSTANCE = new c();

        public c() {
            super(null);
        }
    }

    public /* synthetic */ b0(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public b0() {
    }
}
