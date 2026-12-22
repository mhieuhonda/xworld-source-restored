package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/foundation/gestures/v;", "Lz3/f;", "it", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/v;Lz3/f;)V"}, k = 3, mv = {1, 8, 0})
@pb.d(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$NoPressGesture$1", f = "TapGestureDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class TapGestureDetectorKt$NoPressGesture$1 extends SuspendLambda implements ub.n {
    int label;

    public TapGestureDetectorKt$NoPressGesture$1(kotlin.coroutines.e<? super TapGestureDetectorKt$NoPressGesture$1> eVar) {
        super(3, eVar);
    }

    @Override // ub.n
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return m457invoked4ec7I((v) obj, ((z3.f) obj2).m6857unboximpl(), (kotlin.coroutines.e) obj3);
    }

    /* JADX INFO: renamed from: invoke-d-4ec7I, reason: not valid java name */
    public final Object m457invoked4ec7I(@NotNull v vVar, long j10, kotlin.coroutines.e<? super Unit> eVar) {
        return new TapGestureDetectorKt$NoPressGesture$1(eVar).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(@NotNull Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.l.throwOnFailure(obj);
        return Unit.INSTANCE;
    }
}
