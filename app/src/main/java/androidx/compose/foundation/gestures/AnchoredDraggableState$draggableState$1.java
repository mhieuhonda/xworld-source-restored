package androidx.compose.foundation.gestures;

import androidx.compose.foundation.MutatePriority;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class AnchoredDraggableState$draggableState$1 implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f4836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AnchoredDraggableState f4837b;

    public static final class a implements j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AnchoredDraggableState f4838a;

        public a(AnchoredDraggableState anchoredDraggableState) {
            this.f4838a = anchoredDraggableState;
        }

        @Override // androidx.compose.foundation.gestures.j
        public void dragBy(float f10) {
            b.a(this.f4838a.f4834o, this.f4838a.newOffsetForDelta$foundation_release(f10), 0.0f, 2, null);
        }
    }

    public AnchoredDraggableState$draggableState$1(AnchoredDraggableState anchoredDraggableState) {
        this.f4837b = anchoredDraggableState;
        this.f4836a = new a(anchoredDraggableState);
    }

    @Override // androidx.compose.foundation.gestures.p
    public void dispatchRawDelta(float f10) {
        this.f4837b.dispatchRawDelta(f10);
    }

    @Override // androidx.compose.foundation.gestures.p
    public Object drag(@NotNull MutatePriority mutatePriority, @NotNull Function2<? super j, ? super kotlin.coroutines.e<? super Unit>, ? extends Object> function2, @NotNull kotlin.coroutines.e<? super Unit> eVar) throws Throwable {
        Object objAnchoredDrag = this.f4837b.anchoredDrag(mutatePriority, new AnchoredDraggableState$draggableState$1$drag$2(this, function2, null), eVar);
        return objAnchoredDrag == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objAnchoredDrag : Unit.INSTANCE;
    }
}
