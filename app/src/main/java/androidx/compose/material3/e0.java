package androidx.compose.material3;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class e0 {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f7413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f7414b;

    public /* synthetic */ e0(float f10, float f11, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11);
    }

    /* JADX INFO: renamed from: copy-YgX7TsA$default, reason: not valid java name */
    public static /* synthetic */ e0 m1594copyYgX7TsA$default(e0 e0Var, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = e0Var.f7413a;
        }
        if ((i10 & 2) != 0) {
            f11 = e0Var.f7414b;
        }
        return e0Var.m1597copyYgX7TsA(f10, f11);
    }

    /* JADX INFO: renamed from: component1-D9Ej5fM, reason: not valid java name */
    public final float m1595component1D9Ej5fM() {
        return this.f7413a;
    }

    /* JADX INFO: renamed from: component2-D9Ej5fM, reason: not valid java name */
    public final float m1596component2D9Ej5fM() {
        return this.f7414b;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-YgX7TsA, reason: not valid java name */
    public final e0 m1597copyYgX7TsA(float f10, float f11) {
        return new e0(f10, f11, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return o4.i.m5607equalsimpl0(this.f7413a, e0Var.f7413a) && o4.i.m5607equalsimpl0(this.f7414b, e0Var.f7414b);
    }

    /* JADX INFO: renamed from: getCaretHeight-D9Ej5fM, reason: not valid java name */
    public final float m1598getCaretHeightD9Ej5fM() {
        return this.f7413a;
    }

    /* JADX INFO: renamed from: getCaretWidth-D9Ej5fM, reason: not valid java name */
    public final float m1599getCaretWidthD9Ej5fM() {
        return this.f7414b;
    }

    public int hashCode() {
        return (o4.i.m5608hashCodeimpl(this.f7413a) * 31) + o4.i.m5608hashCodeimpl(this.f7414b);
    }

    @NotNull
    public String toString() {
        return "CaretProperties(caretHeight=" + ((Object) o4.i.m5613toStringimpl(this.f7413a)) + ", caretWidth=" + ((Object) o4.i.m5613toStringimpl(this.f7414b)) + ')';
    }

    public e0(float f10, float f11) {
        this.f7413a = f10;
        this.f7414b = f11;
    }
}
