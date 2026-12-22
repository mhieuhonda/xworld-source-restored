package androidx.compose.ui.graphics.colorspace;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f8636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f8637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f8638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double f8639d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final double f8640e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final double f8641f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final double f8642g;

    public a0(double d10, double d11, double d12, double d13, double d14, double d15, double d16) {
        this.f8636a = d10;
        this.f8637b = d11;
        this.f8638c = d12;
        this.f8639d = d13;
        this.f8640e = d14;
        this.f8641f = d15;
        this.f8642g = d16;
        if (Double.isNaN(d11) || Double.isNaN(d12) || Double.isNaN(d13) || Double.isNaN(d14) || Double.isNaN(d15) || Double.isNaN(d16) || Double.isNaN(d10)) {
            throw new IllegalArgumentException("Parameters cannot be NaN");
        }
        if (d14 < androidx.camera.video.b.AUDIO_AMPLITUDE_NONE || d14 > 1.0d) {
            throw new IllegalArgumentException("Parameter d must be in the range [0..1], was " + d14);
        }
        if (d14 == androidx.camera.video.b.AUDIO_AMPLITUDE_NONE && (d11 == androidx.camera.video.b.AUDIO_AMPLITUDE_NONE || d10 == androidx.camera.video.b.AUDIO_AMPLITUDE_NONE)) {
            throw new IllegalArgumentException("Parameter a or g is zero, the transfer function is constant");
        }
        if (d14 >= 1.0d && d13 == androidx.camera.video.b.AUDIO_AMPLITUDE_NONE) {
            throw new IllegalArgumentException("Parameter c is zero, the transfer function is constant");
        }
        if ((d11 == androidx.camera.video.b.AUDIO_AMPLITUDE_NONE || d10 == androidx.camera.video.b.AUDIO_AMPLITUDE_NONE) && d13 == androidx.camera.video.b.AUDIO_AMPLITUDE_NONE) {
            throw new IllegalArgumentException("Parameter a or g is zero, and c is zero, the transfer function is constant");
        }
        if (d13 < androidx.camera.video.b.AUDIO_AMPLITUDE_NONE) {
            throw new IllegalArgumentException("The transfer function must be increasing");
        }
        if (d11 < androidx.camera.video.b.AUDIO_AMPLITUDE_NONE || d10 < androidx.camera.video.b.AUDIO_AMPLITUDE_NONE) {
            throw new IllegalArgumentException("The transfer function must be positive or increasing");
        }
    }

    public final double component1() {
        return this.f8636a;
    }

    public final double component2() {
        return this.f8637b;
    }

    public final double component3() {
        return this.f8638c;
    }

    public final double component4() {
        return this.f8639d;
    }

    public final double component5() {
        return this.f8640e;
    }

    public final double component6() {
        return this.f8641f;
    }

    public final double component7() {
        return this.f8642g;
    }

    @NotNull
    public final a0 copy(double d10, double d11, double d12, double d13, double d14, double d15, double d16) {
        return new a0(d10, d11, d12, d13, d14, d15, d16);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return Double.compare(this.f8636a, a0Var.f8636a) == 0 && Double.compare(this.f8637b, a0Var.f8637b) == 0 && Double.compare(this.f8638c, a0Var.f8638c) == 0 && Double.compare(this.f8639d, a0Var.f8639d) == 0 && Double.compare(this.f8640e, a0Var.f8640e) == 0 && Double.compare(this.f8641f, a0Var.f8641f) == 0 && Double.compare(this.f8642g, a0Var.f8642g) == 0;
    }

    public final double getA() {
        return this.f8637b;
    }

    public final double getB() {
        return this.f8638c;
    }

    public final double getC() {
        return this.f8639d;
    }

    public final double getD() {
        return this.f8640e;
    }

    public final double getE() {
        return this.f8641f;
    }

    public final double getF() {
        return this.f8642g;
    }

    public final double getGamma() {
        return this.f8636a;
    }

    public int hashCode() {
        return (((((((((((androidx.compose.animation.core.q.a(this.f8636a) * 31) + androidx.compose.animation.core.q.a(this.f8637b)) * 31) + androidx.compose.animation.core.q.a(this.f8638c)) * 31) + androidx.compose.animation.core.q.a(this.f8639d)) * 31) + androidx.compose.animation.core.q.a(this.f8640e)) * 31) + androidx.compose.animation.core.q.a(this.f8641f)) * 31) + androidx.compose.animation.core.q.a(this.f8642g);
    }

    @NotNull
    public String toString() {
        return "TransferParameters(gamma=" + this.f8636a + ", a=" + this.f8637b + ", b=" + this.f8638c + ", c=" + this.f8639d + ", d=" + this.f8640e + ", e=" + this.f8641f + ", f=" + this.f8642g + ')';
    }

    public /* synthetic */ a0(double d10, double d11, double d12, double d13, double d14, double d15, double d16, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(d10, d11, d12, d13, d14, (i10 & 32) != 0 ? 0.0d : d15, (i10 & 64) != 0 ? 0.0d : d16);
    }
}
