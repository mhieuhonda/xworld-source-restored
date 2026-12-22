package m3;

import androidx.compose.ui.graphics.x4;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import z3.k;
import z3.m;

/* JADX INFO: loaded from: classes.dex */
public final class h extends a {
    public static final int $stable = 0;

    public h(@NotNull b bVar, @NotNull b bVar2, @NotNull b bVar3, @NotNull b bVar4) {
        super(bVar, bVar2, bVar3, bVar4);
    }

    @Override // m3.a
    @NotNull
    /* JADX INFO: renamed from: createOutline-LjSzlW0 */
    public x4 mo5283createOutlineLjSzlW0(long j10, float f10, float f11, float f12, float f13, @NotNull LayoutDirection layoutDirection) {
        if (f10 + f11 + f12 + f13 == 0.0f) {
            return new x4.b(m.m6937toRectuvyYCjk(j10));
        }
        z3.h hVarM6937toRectuvyYCjk = m.m6937toRectuvyYCjk(j10);
        LayoutDirection layoutDirection2 = LayoutDirection.Ltr;
        return new x4.c(k.m6899RoundRectZAM2FJo(hVarM6937toRectuvyYCjk, z3.b.CornerRadius$default(layoutDirection == layoutDirection2 ? f10 : f11, 0.0f, 2, null), z3.b.CornerRadius$default(layoutDirection == layoutDirection2 ? f11 : f10, 0.0f, 2, null), z3.b.CornerRadius$default(layoutDirection == layoutDirection2 ? f12 : f13, 0.0f, 2, null), z3.b.CornerRadius$default(layoutDirection == layoutDirection2 ? f13 : f12, 0.0f, 2, null)));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.areEqual(getTopStart(), hVar.getTopStart()) && Intrinsics.areEqual(getTopEnd(), hVar.getTopEnd()) && Intrinsics.areEqual(getBottomEnd(), hVar.getBottomEnd()) && Intrinsics.areEqual(getBottomStart(), hVar.getBottomStart());
    }

    public int hashCode() {
        return (((((getTopStart().hashCode() * 31) + getTopEnd().hashCode()) * 31) + getBottomEnd().hashCode()) * 31) + getBottomStart().hashCode();
    }

    @NotNull
    public String toString() {
        return "RoundedCornerShape(topStart = " + getTopStart() + ", topEnd = " + getTopEnd() + ", bottomEnd = " + getBottomEnd() + ", bottomStart = " + getBottomStart() + ')';
    }

    @Override // m3.a
    @NotNull
    public h copy(@NotNull b bVar, @NotNull b bVar2, @NotNull b bVar3, @NotNull b bVar4) {
        return new h(bVar, bVar2, bVar3, bVar4);
    }
}
