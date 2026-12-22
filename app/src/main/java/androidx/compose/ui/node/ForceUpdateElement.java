package androidx.compose.ui.node;

import androidx.compose.ui.m;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0014\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u0001HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u001e\u0010\u000e\u001a\u00020\u00002\f\b\u0002\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0001HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001b\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00018\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\r¨\u0006\u001e"}, d2 = {"Landroidx/compose/ui/node/ForceUpdateElement;", "Landroidx/compose/ui/node/s0;", "Landroidx/compose/ui/m$c;", "original", "<init>", "(Landroidx/compose/ui/node/s0;)V", "create", "()Landroidx/compose/ui/m$c;", "node", "", "update", "(Landroidx/compose/ui/m$c;)V", "component1", "()Landroidx/compose/ui/node/s0;", "copy", "(Landroidx/compose/ui/node/s0;)Landroidx/compose/ui/node/ForceUpdateElement;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Landroidx/compose/ui/node/s0;", "getOriginal", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final /* data */ class ForceUpdateElement extends s0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    public final s0 original;

    public ForceUpdateElement(@NotNull s0 s0Var) {
        this.original = s0Var;
    }

    public static /* synthetic */ ForceUpdateElement copy$default(ForceUpdateElement forceUpdateElement, s0 s0Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            s0Var = forceUpdateElement.original;
        }
        return forceUpdateElement.copy(s0Var);
    }

    @Override // androidx.compose.ui.node.s0, androidx.compose.ui.m.b, androidx.compose.ui.m
    public /* bridge */ /* synthetic */ boolean all(@NotNull Function1 function1) {
        return androidx.compose.ui.n.a(this, function1);
    }

    @Override // androidx.compose.ui.node.s0, androidx.compose.ui.m.b, androidx.compose.ui.m
    public /* bridge */ /* synthetic */ boolean any(@NotNull Function1 function1) {
        return androidx.compose.ui.n.b(this, function1);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final s0 getOriginal() {
        return this.original;
    }

    @NotNull
    public final ForceUpdateElement copy(@NotNull s0 original) {
        return new ForceUpdateElement(original);
    }

    @Override // androidx.compose.ui.node.s0
    @NotNull
    public m.c create() {
        throw new IllegalStateException("Shouldn't be called");
    }

    @Override // androidx.compose.ui.node.s0
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ForceUpdateElement) && Intrinsics.areEqual(this.original, ((ForceUpdateElement) other).original);
    }

    @Override // androidx.compose.ui.node.s0, androidx.compose.ui.m.b, androidx.compose.ui.m
    public /* bridge */ /* synthetic */ Object foldIn(Object obj, @NotNull Function2 function2) {
        return androidx.compose.ui.n.c(this, obj, function2);
    }

    @Override // androidx.compose.ui.node.s0, androidx.compose.ui.m.b, androidx.compose.ui.m
    public /* bridge */ /* synthetic */ Object foldOut(Object obj, @NotNull Function2 function2) {
        return androidx.compose.ui.n.d(this, obj, function2);
    }

    @NotNull
    public final s0 getOriginal() {
        return this.original;
    }

    @Override // androidx.compose.ui.node.s0
    public int hashCode() {
        return this.original.hashCode();
    }

    @Override // androidx.compose.ui.node.s0, androidx.compose.ui.m.b, androidx.compose.ui.m
    @NotNull
    public /* bridge */ /* synthetic */ androidx.compose.ui.m then(@NotNull androidx.compose.ui.m mVar) {
        return androidx.compose.ui.l.a(this, mVar);
    }

    @NotNull
    public String toString() {
        return "ForceUpdateElement(original=" + this.original + ')';
    }

    @Override // androidx.compose.ui.node.s0
    public void update(@NotNull m.c node) {
        throw new IllegalStateException("Shouldn't be called");
    }
}
