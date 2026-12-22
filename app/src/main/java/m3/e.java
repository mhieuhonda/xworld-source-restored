package m3;

import androidx.compose.ui.graphics.a1;
import androidx.compose.ui.graphics.c5;
import androidx.compose.ui.graphics.x4;
import androidx.compose.ui.graphics.z5;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ub.n;
import z3.l;

/* JADX INFO: loaded from: classes.dex */
public final class e implements z5 {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f33050a;

    public e(@NotNull n nVar) {
        this.f33050a = nVar;
    }

    @Override // androidx.compose.ui.graphics.z5
    @NotNull
    /* JADX INFO: renamed from: createOutline-Pq9zytI */
    public x4 mo803createOutlinePq9zytI(long j10, @NotNull LayoutDirection layoutDirection, @NotNull o4.e eVar) {
        c5 c5VarPath = a1.Path();
        this.f33050a.invoke(c5VarPath, l.m6904boximpl(j10), layoutDirection);
        c5VarPath.close();
        return new x4.a(c5VarPath);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        e eVar = obj instanceof e ? (e) obj : null;
        return Intrinsics.areEqual(eVar != null ? eVar.f33050a : null, this.f33050a);
    }

    public int hashCode() {
        return this.f33050a.hashCode();
    }
}
