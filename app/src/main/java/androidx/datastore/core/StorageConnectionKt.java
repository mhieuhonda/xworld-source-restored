package androidx.datastore.core;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes3.dex */
public abstract class StorageConnectionKt {

    /* JADX INFO: renamed from: androidx.datastore.core.StorageConnectionKt$readData$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u008a@"}, d2 = {o5.a.GPS_DIRECTION_TRUE, "Landroidx/datastore/core/t;", "", "it", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @pb.d(c = "androidx.datastore.core.StorageConnectionKt$readData$2", f = "StorageConnection.kt", i = {}, l = {74}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements ub.n {
        private /* synthetic */ Object L$0;
        int label;

        public AnonymousClass2(kotlin.coroutines.e<? super AnonymousClass2> eVar) {
            super(3, eVar);
        }

        public final Object invoke(@NotNull t tVar, boolean z10, kotlin.coroutines.e<? super T> eVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(eVar);
            anonymousClass2.L$0 = tVar;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.l.throwOnFailure(obj);
                return obj;
            }
            kotlin.l.throwOnFailure(obj);
            t tVar = (t) this.L$0;
            this.label = 1;
            Object data = tVar.readData(this);
            return data == coroutine_suspended ? coroutine_suspended : data;
        }

        @Override // ub.n
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((t) obj, ((Boolean) obj2).booleanValue(), (kotlin.coroutines.e) obj3);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.core.StorageConnectionKt$writeData$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {o5.a.GPS_DIRECTION_TRUE, "Landroidx/datastore/core/c0;", "", "<anonymous>", "(Landroidx/datastore/core/c0;)V"}, k = 3, mv = {1, 8, 0})
    @pb.d(c = "androidx.datastore.core.StorageConnectionKt$writeData$2", f = "StorageConnection.kt", i = {}, l = {IjkMediaMeta.FF_PROFILE_H264_MAIN}, m = "invokeSuspend", n = {}, s = {})
    public static final class C09642 extends SuspendLambda implements Function2<c0, kotlin.coroutines.e<? super Unit>, Object> {
        final /* synthetic */ T $value;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C09642(T t10, kotlin.coroutines.e<? super C09642> eVar) {
            super(2, eVar);
            this.$value = t10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final kotlin.coroutines.e<Unit> create(Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
            C09642 c09642 = new C09642(this.$value, eVar);
            c09642.L$0 = obj;
            return c09642;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull c0 c0Var, kotlin.coroutines.e<? super Unit> eVar) {
            return ((C09642) create(c0Var, eVar)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                kotlin.l.throwOnFailure(obj);
                c0 c0Var = (c0) this.L$0;
                Object obj2 = this.$value;
                this.label = 1;
                if (c0Var.writeData(obj2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.l.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public static final <T> Object readData(@NotNull y yVar, @NotNull kotlin.coroutines.e<? super T> eVar) {
        return yVar.readScope(new AnonymousClass2(null), eVar);
    }

    public static final <T> Object writeData(@NotNull y yVar, T t10, @NotNull kotlin.coroutines.e<? super Unit> eVar) {
        Object objWriteScope = yVar.writeScope(new C09642(t10, null), eVar);
        return objWriteScope == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objWriteScope : Unit.INSTANCE;
    }
}
