package a4;

import androidx.compose.ui.graphics.c6;
import androidx.compose.ui.graphics.d5;
import androidx.compose.ui.graphics.d6;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class o extends j {
    public static final float DefaultMiter = 4.0f;
    public static final float HairlineWidth = 0.0f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f157b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f158c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f159d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d5 f160e;

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f154f = c6.Companion.m2382getButtKaPHkGw();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f155g = d6.Companion.m2435getMiterLxFBmk8();

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getDefaultCap-KaPHkGw, reason: not valid java name */
        public final int m63getDefaultCapKaPHkGw() {
            return o.f154f;
        }

        /* JADX INFO: renamed from: getDefaultJoin-LxFBmk8, reason: not valid java name */
        public final int m64getDefaultJoinLxFBmk8() {
            return o.f155g;
        }

        public a() {
        }
    }

    public /* synthetic */ o(float f10, float f11, int i10, int i11, d5 d5Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, i10, i11, d5Var);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f156a == oVar.f156a && this.f157b == oVar.f157b && c6.m2378equalsimpl0(this.f158c, oVar.f158c) && d6.m2430equalsimpl0(this.f159d, oVar.f159d) && Intrinsics.areEqual(this.f160e, oVar.f160e);
    }

    /* JADX INFO: renamed from: getCap-KaPHkGw, reason: not valid java name */
    public final int m61getCapKaPHkGw() {
        return this.f158c;
    }

    /* JADX INFO: renamed from: getJoin-LxFBmk8, reason: not valid java name */
    public final int m62getJoinLxFBmk8() {
        return this.f159d;
    }

    public final float getMiter() {
        return this.f157b;
    }

    public final d5 getPathEffect() {
        return this.f160e;
    }

    public final float getWidth() {
        return this.f156a;
    }

    public int hashCode() {
        int iFloatToIntBits = ((((((Float.floatToIntBits(this.f156a) * 31) + Float.floatToIntBits(this.f157b)) * 31) + c6.m2379hashCodeimpl(this.f158c)) * 31) + d6.m2431hashCodeimpl(this.f159d)) * 31;
        d5 d5Var = this.f160e;
        return iFloatToIntBits + (d5Var != null ? d5Var.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Stroke(width=" + this.f156a + ", miter=" + this.f157b + ", cap=" + ((Object) c6.m2380toStringimpl(this.f158c)) + ", join=" + ((Object) d6.m2432toStringimpl(this.f159d)) + ", pathEffect=" + this.f160e + ')';
    }

    public /* synthetic */ o(float f10, float f11, int i10, int i11, d5 d5Var, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 0.0f : f10, (i12 & 2) != 0 ? 4.0f : f11, (i12 & 4) != 0 ? f154f : i10, (i12 & 8) != 0 ? f155g : i11, (i12 & 16) != 0 ? null : d5Var, null);
    }

    public o(float f10, float f11, int i10, int i11, d5 d5Var) {
        super(null);
        this.f156a = f10;
        this.f157b = f11;
        this.f158c = i10;
        this.f159d = i11;
        this.f160e = d5Var;
    }
}
