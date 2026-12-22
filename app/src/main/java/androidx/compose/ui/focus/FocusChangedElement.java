package androidx.compose.ui.focus;

import androidx.compose.ui.node.s0;
import androidx.compose.ui.platform.y1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000f\u001a\u00020\u0005*\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001c\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J&\u0010\u0013\u001a\u00020\u00002\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0012¨\u0006#"}, d2 = {"Landroidx/compose/ui/focus/FocusChangedElement;", "Landroidx/compose/ui/node/s0;", "Landroidx/compose/ui/focus/c;", "Lkotlin/Function1;", "Landroidx/compose/ui/focus/v;", "", "onFocusChanged", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "create", "()Landroidx/compose/ui/focus/c;", "node", "update", "(Landroidx/compose/ui/focus/c;)V", "Landroidx/compose/ui/platform/y1;", "inspectableProperties", "(Landroidx/compose/ui/platform/y1;)V", "component1", "()Lkotlin/jvm/functions/Function1;", "copy", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/focus/FocusChangedElement;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Lkotlin/jvm/functions/Function1;", "getOnFocusChanged", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final /* data */ class FocusChangedElement extends s0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    public final Function1 onFocusChanged;

    public FocusChangedElement(@NotNull Function1<? super v, Unit> function1) {
        this.onFocusChanged = function1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FocusChangedElement copy$default(FocusChangedElement focusChangedElement, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function1 = focusChangedElement.onFocusChanged;
        }
        return focusChangedElement.copy(function1);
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
    public final Function1<v, Unit> component1() {
        return this.onFocusChanged;
    }

    @NotNull
    public final FocusChangedElement copy(@NotNull Function1<? super v, Unit> onFocusChanged) {
        return new FocusChangedElement(onFocusChanged);
    }

    @Override // androidx.compose.ui.node.s0
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FocusChangedElement) && Intrinsics.areEqual(this.onFocusChanged, ((FocusChangedElement) other).onFocusChanged);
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
    public final Function1<v, Unit> getOnFocusChanged() {
        return this.onFocusChanged;
    }

    @Override // androidx.compose.ui.node.s0
    public int hashCode() {
        return this.onFocusChanged.hashCode();
    }

    @Override // androidx.compose.ui.node.s0
    public void inspectableProperties(@NotNull y1 y1Var) {
        y1Var.setName("onFocusChanged");
        y1Var.getProperties().set("onFocusChanged", this.onFocusChanged);
    }

    @Override // androidx.compose.ui.node.s0, androidx.compose.ui.m.b, androidx.compose.ui.m
    @NotNull
    public /* bridge */ /* synthetic */ androidx.compose.ui.m then(@NotNull androidx.compose.ui.m mVar) {
        return androidx.compose.ui.l.a(this, mVar);
    }

    @NotNull
    public String toString() {
        return "FocusChangedElement(onFocusChanged=" + this.onFocusChanged + ')';
    }

    @Override // androidx.compose.ui.node.s0
    @NotNull
    public c create() {
        return new c(this.onFocusChanged);
    }

    @Override // androidx.compose.ui.node.s0
    public void update(@NotNull c node) {
        node.setOnFocusChanged(this.onFocusChanged);
    }
}
