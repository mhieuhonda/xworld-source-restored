package androidx.compose.ui.text.style;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class n {
    public static final int $stable = 0;

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n f10731c = new n(1.0f, 0.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f10732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f10733b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getNone$ui_text_release$annotations() {
        }

        @NotNull
        public final n getNone$ui_text_release() {
            return n.f10731c;
        }

        public a() {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public n() {
        float f10 = 0.0f;
        this(f10, f10, 3, null);
    }

    public static /* synthetic */ n copy$default(n nVar, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = nVar.f10732a;
        }
        if ((i10 & 2) != 0) {
            f11 = nVar.f10733b;
        }
        return nVar.copy(f10, f11);
    }

    @NotNull
    public final n copy(float f10, float f11) {
        return new n(f10, f11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f10732a == nVar.f10732a && this.f10733b == nVar.f10733b;
    }

    public final float getScaleX() {
        return this.f10732a;
    }

    public final float getSkewX() {
        return this.f10733b;
    }

    public int hashCode() {
        return (Float.floatToIntBits(this.f10732a) * 31) + Float.floatToIntBits(this.f10733b);
    }

    @NotNull
    public String toString() {
        return "TextGeometricTransform(scaleX=" + this.f10732a + ", skewX=" + this.f10733b + ')';
    }

    public n(float f10, float f11) {
        this.f10732a = f10;
        this.f10733b = f11;
    }

    public /* synthetic */ n(float f10, float f11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 1.0f : f10, (i10 & 2) != 0 ? 0.0f : f11);
    }
}
