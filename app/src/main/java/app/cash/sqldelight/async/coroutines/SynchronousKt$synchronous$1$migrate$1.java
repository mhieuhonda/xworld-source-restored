package app.cash.sqldelight.async.coroutines;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.e;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import pb.d;
import v6.a;
import v6.b;
import v6.f;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@d(c = "app.cash.sqldelight.async.coroutines.SynchronousKt$synchronous$1$migrate$1", f = "Synchronous.kt", i = {}, l = {24}, m = "invokeSuspend", n = {}, s = {})
final class SynchronousKt$synchronous$1$migrate$1 extends SuspendLambda implements Function2<CoroutineScope, e<? super Unit>, Object> {
    final /* synthetic */ a[] $callbacks;
    final /* synthetic */ v6.d $driver;
    final /* synthetic */ long $newVersion;
    final /* synthetic */ long $oldVersion;
    final /* synthetic */ f $this_synchronous;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SynchronousKt$synchronous$1$migrate$1(f fVar, v6.d dVar, long j10, long j11, a[] aVarArr, e<? super SynchronousKt$synchronous$1$migrate$1> eVar) {
        super(2, eVar);
        this.$this_synchronous = fVar;
        this.$driver = dVar;
        this.$oldVersion = j10;
        this.$newVersion = j11;
        this.$callbacks = aVarArr;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final e<Unit> create(Object obj, @NotNull e<?> eVar) {
        return new SynchronousKt$synchronous$1$migrate$1(this.$this_synchronous, this.$driver, this.$oldVersion, this.$newVersion, this.$callbacks, eVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            l.throwOnFailure(obj);
            f fVar = this.$this_synchronous;
            v6.d dVar = this.$driver;
            long j10 = this.$oldVersion;
            long j11 = this.$newVersion;
            a[] aVarArr = this.$callbacks;
            Function1 function1M6793unboximpl = ((b.a) fVar.migrate(dVar, j10, j11, (a[]) Arrays.copyOf(aVarArr, aVarArr.length))).m6793unboximpl();
            this.label = 1;
            if (b.a.m6785awaitimpl(function1M6793unboximpl, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(@NotNull CoroutineScope coroutineScope, e<? super Unit> eVar) {
        return ((SynchronousKt$synchronous$1$migrate$1) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
    }
}
