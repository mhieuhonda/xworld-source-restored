package androidx.compose.foundation.gestures;

import androidx.compose.runtime.r3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\b\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "z", "Lz3/f;", "p", "r", "", "invoke-d-4ec7I", "(FJF)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class TransformableStateKt$rememberTransformableState$1$1 extends Lambda implements ub.n {
    final /* synthetic */ r3 $lambdaState;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransformableStateKt$rememberTransformableState$1$1(r3 r3Var) {
        super(3);
        this.$lambdaState = r3Var;
    }

    @Override // ub.n
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        m460invoked4ec7I(((Number) obj).floatValue(), ((z3.f) obj2).m6857unboximpl(), ((Number) obj3).floatValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke-d-4ec7I, reason: not valid java name */
    public final void m460invoked4ec7I(float f10, long j10, float f11) {
        ((ub.n) this.$lambdaState.getValue()).invoke(Float.valueOf(f10), z3.f.m6836boximpl(j10), Float.valueOf(f11));
    }
}
