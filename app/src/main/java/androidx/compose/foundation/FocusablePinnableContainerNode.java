package androidx.compose.foundation;

import androidx.compose.ui.layout.PinnableContainerKt;
import androidx.compose.ui.layout.g1;
import androidx.compose.ui.m;
import androidx.compose.ui.node.a1;
import androidx.compose.ui.node.b1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes.dex */
public final class FocusablePinnableContainerNode extends m.c implements androidx.compose.ui.node.e, a1 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public g1.a f4696n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f4697o;

    public final g1 a() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        b1.observeReads(this, new Function0<Unit>() { // from class: androidx.compose.foundation.FocusablePinnableContainerNode$retrievePinnableContainer$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.Object] */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                objectRef.element = androidx.compose.ui.node.f.currentValueOf(this, PinnableContainerKt.getLocalPinnableContainer());
            }
        });
        return (g1) objectRef.element;
    }

    @Override // androidx.compose.ui.node.a1
    public void onObservedReadsChanged() {
        g1 g1VarA = a();
        if (this.f4697o) {
            g1.a aVar = this.f4696n;
            if (aVar != null) {
                aVar.release();
            }
            this.f4696n = g1VarA != null ? g1VarA.pin() : null;
        }
    }

    @Override // androidx.compose.ui.m.c
    public void onReset() {
        g1.a aVar = this.f4696n;
        if (aVar != null) {
            aVar.release();
        }
        this.f4696n = null;
    }

    public final void setFocus(boolean z10) {
        if (z10) {
            g1 g1VarA = a();
            this.f4696n = g1VarA != null ? g1VarA.pin() : null;
        } else {
            g1.a aVar = this.f4696n;
            if (aVar != null) {
                aVar.release();
            }
            this.f4696n = null;
        }
        this.f4697o = z10;
    }
}
