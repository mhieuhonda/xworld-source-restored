package androidx.compose.material3;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class v3 {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f7744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f7745b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f7746c;

    public /* synthetic */ v3(float f10, float f11, float f12, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, f12);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v3)) {
            return false;
        }
        v3 v3Var = (v3) obj;
        return o4.i.m5607equalsimpl0(this.f7744a, v3Var.f7744a) && o4.i.m5607equalsimpl0(this.f7745b, v3Var.f7745b) && o4.i.m5607equalsimpl0(this.f7746c, v3Var.f7746c);
    }

    /* JADX INFO: renamed from: getContentWidth-D9Ej5fM, reason: not valid java name */
    public final float m1992getContentWidthD9Ej5fM() {
        return this.f7746c;
    }

    /* JADX INFO: renamed from: getLeft-D9Ej5fM, reason: not valid java name */
    public final float m1993getLeftD9Ej5fM() {
        return this.f7744a;
    }

    /* JADX INFO: renamed from: getRight-D9Ej5fM, reason: not valid java name */
    public final float m1994getRightD9Ej5fM() {
        return o4.i.m5602constructorimpl(this.f7744a + this.f7745b);
    }

    /* JADX INFO: renamed from: getWidth-D9Ej5fM, reason: not valid java name */
    public final float m1995getWidthD9Ej5fM() {
        return this.f7745b;
    }

    public int hashCode() {
        return (((o4.i.m5608hashCodeimpl(this.f7744a) * 31) + o4.i.m5608hashCodeimpl(this.f7745b)) * 31) + o4.i.m5608hashCodeimpl(this.f7746c);
    }

    @NotNull
    public String toString() {
        return "TabPosition(left=" + ((Object) o4.i.m5613toStringimpl(this.f7744a)) + ", right=" + ((Object) o4.i.m5613toStringimpl(m1994getRightD9Ej5fM())) + ", width=" + ((Object) o4.i.m5613toStringimpl(this.f7745b)) + ", contentWidth=" + ((Object) o4.i.m5613toStringimpl(this.f7746c)) + ')';
    }

    public v3(float f10, float f11, float f12) {
        this.f7744a = f10;
        this.f7745b = f11;
        this.f7746c = f12;
    }
}
