package app.cash.sqldelight.async.coroutines;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.e;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import pb.d;
import v6.b;
import v6.c;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"R", "Lv6/c;", "it", "Lv6/b;", "invoke", "(Lv6/c;)Lv6/b;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class DriverExtensionsKt$awaitQuery$2 extends Lambda implements Function1<c, b> {
    final /* synthetic */ Function2<c, e<Object>, Object> $mapper;

    /* JADX INFO: renamed from: app.cash.sqldelight.async.coroutines.DriverExtensionsKt$awaitQuery$2$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\u008a@"}, d2 = {"<anonymous>", "R"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @d(c = "app.cash.sqldelight.async.coroutines.DriverExtensionsKt$awaitQuery$2$1", f = "DriverExtensions.kt", i = {}, l = {15}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<e<Object>, Object> {
        final /* synthetic */ c $it;
        final /* synthetic */ Function2<c, e<Object>, Object> $mapper;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Function2<? super c, ? super e<Object>, ? extends Object> function2, c cVar, e<? super AnonymousClass1> eVar) {
            super(1, eVar);
            this.$mapper = function2;
            this.$it = cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final e<Unit> create(@NotNull e<?> eVar) {
            return new AnonymousClass1(this.$mapper, this.$it, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l.throwOnFailure(obj);
                return obj;
            }
            l.throwOnFailure(obj);
            Function2<c, e<Object>, Object> function2 = this.$mapper;
            c cVar = this.$it;
            this.label = 1;
            Object objInvoke = function2.invoke(cVar, this);
            return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(e<Object> eVar) {
            return ((AnonymousClass1) create(eVar)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DriverExtensionsKt$awaitQuery$2(Function2<? super c, ? super e<Object>, ? extends Object> function2) {
        super(1);
        this.$mapper = function2;
    }

    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final b invoke(@NotNull c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return b.a.m6786boximpl(b.a.m6787constructorimpl(new AnonymousClass1(this.$mapper, it, null)));
    }
}
