package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class v implements d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f5312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f5313b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f5314c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f5315d;

    public /* synthetic */ v(float f10, float f11, float f12, float f13, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, f12, f13);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return o4.i.m5607equalsimpl0(this.f5312a, vVar.f5312a) && o4.i.m5607equalsimpl0(this.f5313b, vVar.f5313b) && o4.i.m5607equalsimpl0(this.f5314c, vVar.f5314c) && o4.i.m5607equalsimpl0(this.f5315d, vVar.f5315d);
    }

    @Override // androidx.compose.foundation.layout.d1
    public int getBottom(@NotNull o4.e eVar) {
        return eVar.mo23roundToPx0680j_4(this.f5315d);
    }

    @Override // androidx.compose.foundation.layout.d1
    public int getLeft(@NotNull o4.e eVar, @NotNull LayoutDirection layoutDirection) {
        return eVar.mo23roundToPx0680j_4(this.f5312a);
    }

    @Override // androidx.compose.foundation.layout.d1
    public int getRight(@NotNull o4.e eVar, @NotNull LayoutDirection layoutDirection) {
        return eVar.mo23roundToPx0680j_4(this.f5314c);
    }

    @Override // androidx.compose.foundation.layout.d1
    public int getTop(@NotNull o4.e eVar) {
        return eVar.mo23roundToPx0680j_4(this.f5313b);
    }

    public int hashCode() {
        return (((((o4.i.m5608hashCodeimpl(this.f5312a) * 31) + o4.i.m5608hashCodeimpl(this.f5313b)) * 31) + o4.i.m5608hashCodeimpl(this.f5314c)) * 31) + o4.i.m5608hashCodeimpl(this.f5315d);
    }

    @NotNull
    public String toString() {
        return "Insets(left=" + ((Object) o4.i.m5613toStringimpl(this.f5312a)) + ", top=" + ((Object) o4.i.m5613toStringimpl(this.f5313b)) + ", right=" + ((Object) o4.i.m5613toStringimpl(this.f5314c)) + ", bottom=" + ((Object) o4.i.m5613toStringimpl(this.f5315d)) + ')';
    }

    public v(float f10, float f11, float f12, float f13) {
        this.f5312a = f10;
        this.f5313b = f11;
        this.f5314c = f12;
        this.f5315d = f13;
    }
}
