package androidx.compose.ui.graphics;

import android.graphics.ColorFilter;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class s4 extends c2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f8852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f8853c;

    public /* synthetic */ s4(long j10, long j11, ColorFilter colorFilter, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, colorFilter);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s4)) {
            return false;
        }
        s4 s4Var = (s4) obj;
        return b2.m2314equalsimpl0(this.f8852b, s4Var.f8852b) && b2.m2314equalsimpl0(this.f8853c, s4Var.f8853c);
    }

    /* JADX INFO: renamed from: getAdd-0d7_KjU, reason: not valid java name */
    public final long m2710getAdd0d7_KjU() {
        return this.f8853c;
    }

    /* JADX INFO: renamed from: getMultiply-0d7_KjU, reason: not valid java name */
    public final long m2711getMultiply0d7_KjU() {
        return this.f8852b;
    }

    public int hashCode() {
        return (b2.m2320hashCodeimpl(this.f8852b) * 31) + b2.m2320hashCodeimpl(this.f8853c);
    }

    @NotNull
    public String toString() {
        return "LightingColorFilter(multiply=" + ((Object) b2.m2321toStringimpl(this.f8852b)) + ", add=" + ((Object) b2.m2321toStringimpl(this.f8853c)) + ')';
    }

    public /* synthetic */ s4(long j10, long j11, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11);
    }

    public s4(long j10, long j11, ColorFilter colorFilter) {
        super(colorFilter);
        this.f8852b = j10;
        this.f8853c = j11;
    }

    public s4(long j10, long j11) {
        this(j10, j11, m0.m2650actualLightingColorFilterOWjLjI(j10, j11), null);
    }
}
