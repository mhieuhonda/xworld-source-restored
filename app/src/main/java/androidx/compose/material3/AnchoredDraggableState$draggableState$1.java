package androidx.compose.material3;

import androidx.compose.foundation.MutatePriority;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class AnchoredDraggableState$draggableState$1 implements androidx.compose.foundation.gestures.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f6760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AnchoredDraggableState f6761b;

    public static final class a implements androidx.compose.foundation.gestures.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AnchoredDraggableState f6762a;

        public a(AnchoredDraggableState anchoredDraggableState) {
            this.f6762a = anchoredDraggableState;
        }

        @Override // androidx.compose.foundation.gestures.j
        public void dragBy(float f10) {
            f.a(this.f6762a.f6758o, this.f6762a.newOffsetForDelta$material3_release(f10), 0.0f, 2, null);
        }
    }

    public AnchoredDraggableState$draggableState$1(AnchoredDraggableState anchoredDraggableState) {
        this.f6761b = anchoredDraggableState;
        this.f6760a = new a(anchoredDraggableState);
    }

    @Override // androidx.compose.foundation.gestures.p
    public void dispatchRawDelta(float f10) {
        this.f6761b.dispatchRawDelta(f10);
    }

    @Override // androidx.compose.foundation.gestures.p
    public Object drag(@NotNull MutatePriority mutatePriority, @NotNull Function2<? super androidx.compose.foundation.gestures.j, ? super kotlin.coroutines.e<? super Unit>, ? extends Object> function2, @NotNull kotlin.coroutines.e<? super Unit> eVar) throws Throwable {
        Object objAnchoredDrag = this.f6761b.anchoredDrag(mutatePriority, new AnchoredDraggableState$draggableState$1$drag$2(this, function2, null), eVar);
        return objAnchoredDrag == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objAnchoredDrag : Unit.INSTANCE;
    }
}
