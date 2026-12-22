package androidx.compose.animation;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class z implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f4595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function2 f4596b;

    public z(boolean z10, @NotNull Function2<? super o4.u, ? super o4.u, ? extends androidx.compose.animation.core.c0> function2) {
        this.f4595a = z10;
        this.f4596b = function2;
    }

    @Override // androidx.compose.animation.y
    @NotNull
    /* JADX INFO: renamed from: createAnimationSpec-TemP2vQ */
    public androidx.compose.animation.core.c0 mo306createAnimationSpecTemP2vQ(long j10, long j11) {
        return (androidx.compose.animation.core.c0) this.f4596b.invoke(o4.u.m5754boximpl(j10), o4.u.m5754boximpl(j11));
    }

    @Override // androidx.compose.animation.y
    public boolean getClip() {
        return this.f4595a;
    }

    @NotNull
    public final Function2<o4.u, o4.u, androidx.compose.animation.core.c0> getSizeAnimationSpec() {
        return this.f4596b;
    }

    public /* synthetic */ z(boolean z10, Function2 function2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? true : z10, function2);
    }
}
