package rxhttp;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.e;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.l;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AwaitTransformKt {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: rxhttp.AwaitTransformKt$asFlow$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\n"}, d2 = {"<anonymous>", "", o5.a.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/flow/FlowCollector;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @pb.d(c = "rxhttp.AwaitTransformKt$asFlow$1", f = "AwaitTransform.kt", i = {}, l = {127, 127}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1<T> extends SuspendLambda implements Function2<FlowCollector<? super T>, e<? super Unit>, Object> {
        final /* synthetic */ rxhttp.wrapper.coroutines.a $this_asFlow;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(rxhttp.wrapper.coroutines.a aVar, e<? super AnonymousClass1> eVar) {
            super(2, eVar);
            this.$this_asFlow = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final e<Unit> create(Object obj, e<?> eVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_asFlow, eVar);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0040, code lost:
        
            if (r1.emit(r5, r4) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.l.throwOnFailure(r5)
                goto L43
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1a:
                java.lang.Object r1 = r4.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.l.throwOnFailure(r5)
                goto L37
            L22:
                kotlin.l.throwOnFailure(r5)
                java.lang.Object r5 = r4.L$0
                r1 = r5
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                rxhttp.wrapper.coroutines.a r5 = r4.$this_asFlow
                r4.L$0 = r1
                r4.label = r3
                java.lang.Object r5 = r5.await(r4)
                if (r5 != r0) goto L37
                goto L42
            L37:
                r3 = 0
                r4.L$0 = r3
                r4.label = r2
                java.lang.Object r5 = r1.emit(r5, r4)
                if (r5 != r0) goto L43
            L42:
                return r0
            L43:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: rxhttp.AwaitTransformKt.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super T> flowCollector, e<? super Unit> eVar) {
            return ((AnonymousClass1) create(flowCollector, eVar)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: rxhttp.AwaitTransformKt$async$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", o5.a.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @pb.d(c = "rxhttp.AwaitTransformKt$async$1", f = "AwaitTransform.kt", i = {}, l = {203}, m = "invokeSuspend", n = {}, s = {})
    public static final class C16721<T> extends SuspendLambda implements Function2<CoroutineScope, e<? super T>, Object> {
        final /* synthetic */ rxhttp.wrapper.coroutines.a $this_async;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16721(rxhttp.wrapper.coroutines.a aVar, e<? super C16721> eVar) {
            super(2, eVar);
            this.$this_async = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final e<Unit> create(Object obj, e<?> eVar) {
            return new C16721(this.$this_async, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l.throwOnFailure(obj);
                return obj;
            }
            l.throwOnFailure(obj);
            rxhttp.wrapper.coroutines.a aVar = this.$this_async;
            this.label = 1;
            Object objAwait = aVar.await(this);
            return objAwait == coroutine_suspended ? coroutine_suspended : objAwait;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, e<? super T> eVar) {
            return ((C16721) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: rxhttp.AwaitTransformKt$awaitResult$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @pb.d(c = "rxhttp.AwaitTransformKt", f = "AwaitTransform.kt", i = {}, l = {206}, m = "awaitResult", n = {}, s = {})
    public static final class C16731<T> extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C16731(e<? super C16731> eVar) {
            super(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            Object objAwaitResult = AwaitTransformKt.awaitResult((rxhttp.wrapper.coroutines.a) null, this);
            return objAwaitResult == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objAwaitResult : Result.m4918boximpl(objAwaitResult);
        }
    }

    /* JADX INFO: renamed from: rxhttp.AwaitTransformKt$awaitResult$3, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @pb.d(c = "rxhttp.AwaitTransformKt", f = "AwaitTransform.kt", i = {0}, l = {274}, m = "awaitResult", n = {"onSuccess"}, s = {"L$0"})
    public static final class AnonymousClass3<T> extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass3(e<? super AnonymousClass3> eVar) {
            super(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            Object objAwaitResult = AwaitTransformKt.awaitResult((rxhttp.wrapper.coroutines.a) null, (Function1) null, this);
            return objAwaitResult == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objAwaitResult : Result.m4918boximpl(objAwaitResult);
        }
    }

    /* JADX INFO: renamed from: rxhttp.AwaitTransformKt$awaitResult$4, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @pb.d(c = "rxhttp.AwaitTransformKt", f = "AwaitTransform.kt", i = {}, l = {eh.a.SMALL_FACTOR_LIMIT}, m = "awaitResult", n = {}, s = {})
    public static final class AnonymousClass4<T> extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass4(e<? super AnonymousClass4> eVar) {
            super(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            Object objAwaitResult = AwaitTransformKt.awaitResult((Deferred) null, this);
            return objAwaitResult == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objAwaitResult : Result.m4918boximpl(objAwaitResult);
        }
    }

    /* JADX INFO: renamed from: rxhttp.AwaitTransformKt$awaitResult$6, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @pb.d(c = "rxhttp.AwaitTransformKt", f = "AwaitTransform.kt", i = {0}, l = {274}, m = "awaitResult", n = {"onSuccess"}, s = {"L$0"})
    public static final class AnonymousClass6<T> extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass6(e<? super AnonymousClass6> eVar) {
            super(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            Object objAwaitResult = AwaitTransformKt.awaitResult((Deferred) null, (Function1) null, this);
            return objAwaitResult == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objAwaitResult : Result.m4918boximpl(objAwaitResult);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: rxhttp.AwaitTransformKt$delay$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\n"}, d2 = {"<anonymous>", o5.a.GPS_DIRECTION_TRUE}, k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAwaitTransform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AwaitTransform.kt\nrxhttp/AwaitTransformKt$delay$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,273:1\n1#2:274\n*E\n"})
    @pb.d(c = "rxhttp.AwaitTransformKt$delay$1", f = "AwaitTransform.kt", i = {}, l = {182, 182}, m = "invokeSuspend", n = {}, s = {})
    public static final class C16741<T> extends SuspendLambda implements Function1<e<? super T>, Object> {
        final /* synthetic */ rxhttp.wrapper.coroutines.a $this_delay;
        final /* synthetic */ long $timeMillis;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16741(rxhttp.wrapper.coroutines.a aVar, long j10, e<? super C16741> eVar) {
            super(1, eVar);
            this.$this_delay = aVar;
            this.$timeMillis = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final e<Unit> create(e<?> eVar) {
            return new C16741(this.$this_delay, this.$timeMillis, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                l.throwOnFailure(obj);
                rxhttp.wrapper.coroutines.a aVar = this.$this_delay;
                this.label = 1;
                obj = aVar.await(this);
                if (obj != coroutine_suspended) {
                }
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj2 = this.L$0;
                l.throwOnFailure(obj);
                return obj2;
            }
            l.throwOnFailure(obj);
            long j10 = this.$timeMillis;
            this.L$0 = obj;
            this.label = 2;
            return DelayKt.delay(j10, this) == coroutine_suspended ? coroutine_suspended : obj;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(e<? super T> eVar) {
            return ((C16741) create(eVar)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: rxhttp.AwaitTransformKt$flowOn$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\n"}, d2 = {"<anonymous>", o5.a.GPS_DIRECTION_TRUE}, k = 3, mv = {2, 1, 0}, xi = 48)
    @pb.d(c = "rxhttp.AwaitTransformKt$flowOn$1", f = "AwaitTransform.kt", i = {}, l = {120}, m = "invokeSuspend", n = {}, s = {})
    public static final class C16751<T> extends SuspendLambda implements Function1<e<? super T>, Object> {
        final /* synthetic */ CoroutineContext $context;
        final /* synthetic */ rxhttp.wrapper.coroutines.a $this_flowOn;
        int label;

        /* JADX INFO: renamed from: rxhttp.AwaitTransformKt$flowOn$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", o5.a.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @pb.d(c = "rxhttp.AwaitTransformKt$flowOn$1$1", f = "AwaitTransform.kt", i = {}, l = {120}, m = "invokeSuspend", n = {}, s = {})
        public static final class C06511 extends SuspendLambda implements Function2<CoroutineScope, e<? super T>, Object> {
            final /* synthetic */ rxhttp.wrapper.coroutines.a $this_flowOn;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C06511(rxhttp.wrapper.coroutines.a aVar, e<? super C06511> eVar) {
                super(2, eVar);
                this.$this_flowOn = aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final e<Unit> create(Object obj, e<?> eVar) {
                return new C06511(this.$this_flowOn, eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l.throwOnFailure(obj);
                    return obj;
                }
                l.throwOnFailure(obj);
                rxhttp.wrapper.coroutines.a aVar = this.$this_flowOn;
                this.label = 1;
                Object objAwait = aVar.await(this);
                return objAwait == coroutine_suspended ? coroutine_suspended : objAwait;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, e<? super T> eVar) {
                return ((C06511) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16751(CoroutineContext coroutineContext, rxhttp.wrapper.coroutines.a aVar, e<? super C16751> eVar) {
            super(1, eVar);
            this.$context = coroutineContext;
            this.$this_flowOn = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final e<Unit> create(e<?> eVar) {
            return new C16751(this.$context, this.$this_flowOn, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l.throwOnFailure(obj);
                return obj;
            }
            l.throwOnFailure(obj);
            CoroutineContext coroutineContext = this.$context;
            C06511 c06511 = new C06511(this.$this_flowOn, null);
            this.label = 1;
            Object objWithContext = BuildersKt.withContext(coroutineContext, c06511, this);
            return objWithContext == coroutine_suspended ? coroutine_suspended : objWithContext;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(e<? super T> eVar) {
            return ((C16751) create(eVar)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: rxhttp.AwaitTransformKt$map$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\n"}, d2 = {"<anonymous>", "R"}, k = 3, mv = {2, 1, 0}, xi = 176)
    @pb.d(c = "rxhttp.AwaitTransformKt$map$1", f = "AwaitTransform.kt", i = {}, l = {167, 167}, m = "invokeSuspend", n = {}, s = {})
    public static final class C16761<R> extends SuspendLambda implements Function1<e<? super R>, Object> {
        final /* synthetic */ Function2<T, e<? super R>, Object> $map;
        final /* synthetic */ rxhttp.wrapper.coroutines.a $this_map;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C16761(Function2<? super T, ? super e<? super R>, ? extends Object> function2, rxhttp.wrapper.coroutines.a aVar, e<? super C16761> eVar) {
            super(1, eVar);
            this.$map = function2;
            this.$this_map = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final e<Unit> create(e<?> eVar) {
            return new C16761(this.$map, this.$this_map, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Function2 function2;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                l.throwOnFailure(obj);
                function2 = this.$map;
                rxhttp.wrapper.coroutines.a aVar = this.$this_map;
                this.L$0 = function2;
                this.label = 1;
                obj = aVar.await(this);
                if (obj != coroutine_suspended) {
                }
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l.throwOnFailure(obj);
                return obj;
            }
            function2 = (Function2) this.L$0;
            l.throwOnFailure(obj);
            this.L$0 = null;
            this.label = 2;
            Object objInvoke = function2.invoke(obj, this);
            return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
        }

        public final Object invokeSuspend$$forInline(Object obj) {
            Function2<T, e<? super R>, Object> function2 = this.$map;
            rxhttp.wrapper.coroutines.a aVar = this.$this_map;
            InlineMarker.mark(0);
            Object objAwait = aVar.await(this);
            InlineMarker.mark(1);
            return function2.invoke(objAwait, this);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(e<? super R> eVar) {
            return ((C16761) create(eVar)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: rxhttp.AwaitTransformKt$onEach$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\n"}, d2 = {"<anonymous>", o5.a.GPS_DIRECTION_TRUE}, k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nAwaitTransform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AwaitTransform.kt\nrxhttp/AwaitTransformKt$onEach$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,273:1\n1#2:274\n*E\n"})
    @pb.d(c = "rxhttp.AwaitTransformKt$onEach$1", f = "AwaitTransform.kt", i = {}, l = {173, 173}, m = "invokeSuspend", n = {}, s = {})
    public static final class C16771<T> extends SuspendLambda implements Function1<e<? super T>, Object> {
        final /* synthetic */ Function2<T, e<? super Unit>, Object> $each;
        final /* synthetic */ rxhttp.wrapper.coroutines.a $this_onEach;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C16771(rxhttp.wrapper.coroutines.a aVar, Function2<? super T, ? super e<? super Unit>, ? extends Object> function2, e<? super C16771> eVar) {
            super(1, eVar);
            this.$this_onEach = aVar;
            this.$each = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final e<Unit> create(e<?> eVar) {
            return new C16771(this.$this_onEach, this.$each, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                l.throwOnFailure(obj);
                rxhttp.wrapper.coroutines.a aVar = this.$this_onEach;
                this.label = 1;
                obj = aVar.await(this);
                if (obj != coroutine_suspended) {
                }
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj2 = this.L$0;
                l.throwOnFailure(obj);
                return obj2;
            }
            l.throwOnFailure(obj);
            Function2<T, e<? super Unit>, Object> function2 = this.$each;
            this.L$0 = obj;
            this.label = 2;
            return function2.invoke(obj, this) == coroutine_suspended ? coroutine_suspended : obj;
        }

        public final Object invokeSuspend$$forInline(Object obj) {
            rxhttp.wrapper.coroutines.a aVar = this.$this_onEach;
            InlineMarker.mark(0);
            Object objAwait = aVar.await(this);
            InlineMarker.mark(1);
            Function2<T, e<? super Unit>, Object> function2 = this.$each;
            InlineMarker.mark(3);
            function2.invoke(objAwait, null);
            Unit unit = Unit.INSTANCE;
            return objAwait;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(e<? super T> eVar) {
            return ((C16771) create(eVar)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: rxhttp.AwaitTransformKt$onErrorReturn$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\n"}, d2 = {"<anonymous>", o5.a.GPS_DIRECTION_TRUE}, k = 3, mv = {2, 1, 0}, xi = 176)
    @pb.d(c = "rxhttp.AwaitTransformKt$onErrorReturn$1", f = "AwaitTransform.kt", i = {}, l = {154, 157}, m = "invokeSuspend", n = {}, s = {})
    public static final class C16781<T> extends SuspendLambda implements Function1<e<? super T>, Object> {
        final /* synthetic */ Function2<Throwable, e<? super T>, Object> $map;
        final /* synthetic */ rxhttp.wrapper.coroutines.a $this_onErrorReturn;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C16781(rxhttp.wrapper.coroutines.a aVar, Function2<? super Throwable, ? super e<? super T>, ? extends Object> function2, e<? super C16781> eVar) {
            super(1, eVar);
            this.$this_onErrorReturn = aVar;
            this.$map = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final e<Unit> create(e<?> eVar) {
            return new C16781(this.$this_onErrorReturn, this.$map, eVar);
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x0040 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L20
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.l.throwOnFailure(r5)
                goto L41
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1a:
                kotlin.l.throwOnFailure(r5)     // Catch: java.lang.Throwable -> L1e
                return r5
            L1e:
                r5 = move-exception
                goto L2f
            L20:
                kotlin.l.throwOnFailure(r5)
                rxhttp.wrapper.coroutines.a r5 = r4.$this_onErrorReturn     // Catch: java.lang.Throwable -> L1e
                r4.label = r3     // Catch: java.lang.Throwable -> L1e
                java.lang.Object r5 = r5.await(r4)     // Catch: java.lang.Throwable -> L1e
                if (r5 != r0) goto L2e
                goto L40
            L2e:
                return r5
            L2f:
                kotlin.coroutines.CoroutineContext r1 = r4.get$context()
                rxhttp.AwaitTransformKt.throwCancellationCause(r5, r1)
                kotlin.jvm.functions.Function2<java.lang.Throwable, kotlin.coroutines.e<? super T>, java.lang.Object> r1 = r4.$map
                r4.label = r2
                java.lang.Object r5 = r1.invoke(r5, r4)
                if (r5 != r0) goto L41
            L40:
                return r0
            L41:
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: rxhttp.AwaitTransformKt.C16781.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invokeSuspend$$forInline(Object obj) {
            rxhttp.wrapper.coroutines.a aVar = this.$this_onErrorReturn;
            InlineMarker.mark(0);
            Object objAwait = aVar.await(this);
            InlineMarker.mark(1);
            return objAwait;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(e<? super T> eVar) {
            return ((C16781) create(eVar)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: rxhttp.AwaitTransformKt$onStart$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\n"}, d2 = {"<anonymous>", o5.a.GPS_DIRECTION_TRUE}, k = 3, mv = {2, 1, 0}, xi = 48)
    @pb.d(c = "rxhttp.AwaitTransformKt$onStart$1", f = "AwaitTransform.kt", i = {}, l = {64, 65}, m = "invokeSuspend", n = {}, s = {})
    public static final class C16791<T> extends SuspendLambda implements Function1<e<? super T>, Object> {
        final /* synthetic */ Function1<e<? super Unit>, Object> $action;
        final /* synthetic */ rxhttp.wrapper.coroutines.a $this_onStart;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C16791(Function1<? super e<? super Unit>, ? extends Object> function1, rxhttp.wrapper.coroutines.a aVar, e<? super C16791> eVar) {
            super(1, eVar);
            this.$action = function1;
            this.$this_onStart = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final e<Unit> create(e<?> eVar) {
            return new C16791(this.$action, this.$this_onStart, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                l.throwOnFailure(obj);
                Function1<e<? super Unit>, Object> function1 = this.$action;
                this.label = 1;
                if (function1.invoke(this) != coroutine_suspended) {
                }
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l.throwOnFailure(obj);
                return obj;
            }
            l.throwOnFailure(obj);
            rxhttp.wrapper.coroutines.a aVar = this.$this_onStart;
            this.label = 2;
            Object objAwait = aVar.await(this);
            return objAwait == coroutine_suspended ? coroutine_suspended : objAwait;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(e<? super T> eVar) {
            return ((C16791) create(eVar)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: rxhttp.AwaitTransformKt$repeat$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\n"}, d2 = {"<anonymous>", "", o5.a.GPS_DIRECTION_TRUE, "it"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @pb.d(c = "rxhttp.AwaitTransformKt$repeat$1", f = "AwaitTransform.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C16801 extends SuspendLambda implements Function2 {
        int label;

        public C16801(e<? super C16801> eVar) {
            super(2, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final e<Unit> create(Object obj, e<?> eVar) {
            return new C16801(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l.throwOnFailure(obj);
            return pb.a.boxBoolean(false);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, e eVar) {
            return ((C16801) create(obj, eVar)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: rxhttp.AwaitTransformKt$repeat$2, reason: invalid class name */
    public static final class AnonymousClass2 implements rxhttp.wrapper.coroutines.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f45335a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ rxhttp.wrapper.coroutines.a f45336b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Function2 f45337c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ long f45338d;

        public AnonymousClass2(long j10, rxhttp.wrapper.coroutines.a aVar, Function2 function2, long j11) {
            this.f45336b = aVar;
            this.f45337c = function2;
            this.f45338d = j11;
            this.f45335a = j10 != LongCompanionObject.MAX_VALUE ? j10 - 1 : LongCompanionObject.MAX_VALUE;
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x004f  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x0075  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x0080 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0081  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x008f  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x008c -> B:21:0x0047). Please report as a decompilation issue!!! */
        @Override // rxhttp.wrapper.coroutines.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object await(kotlin.coroutines.e<? super T> r13) {
            /*
                r12 = this;
                boolean r0 = r13 instanceof rxhttp.AwaitTransformKt$repeat$2$await$1
                if (r0 == 0) goto L13
                r0 = r13
                rxhttp.AwaitTransformKt$repeat$2$await$1 r0 = (rxhttp.AwaitTransformKt$repeat$2$await$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                rxhttp.AwaitTransformKt$repeat$2$await$1 r0 = new rxhttp.AwaitTransformKt$repeat$2$await$1
                r0.<init>(r12, r13)
            L18:
                java.lang.Object r13 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 4
                r4 = 3
                r5 = 2
                r6 = 1
                if (r2 == 0) goto L44
                if (r2 == r6) goto L40
                if (r2 == r5) goto L3a
                if (r2 == r4) goto L44
                if (r2 != r3) goto L32
                kotlin.l.throwOnFailure(r13)
                return r13
            L32:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r0)
                throw r13
            L3a:
                java.lang.Object r2 = r0.L$0
                kotlin.l.throwOnFailure(r13)
                goto L78
            L40:
                kotlin.l.throwOnFailure(r13)
                goto L68
            L44:
                kotlin.l.throwOnFailure(r13)
            L47:
                long r7 = r12.f45335a
                r9 = 0
                int r13 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
                if (r13 <= 0) goto L8f
                r9 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                int r13 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
                if (r13 == 0) goto L5d
                r9 = -1
                long r7 = r7 + r9
                r12.f45335a = r7
            L5d:
                rxhttp.wrapper.coroutines.a r13 = r12.f45336b
                r0.label = r6
                java.lang.Object r13 = r13.await(r0)
                if (r13 != r1) goto L68
                goto L99
            L68:
                kotlin.jvm.functions.Function2 r2 = r12.f45337c
                r0.L$0 = r13
                r0.label = r5
                java.lang.Object r2 = r2.invoke(r13, r0)
                if (r2 != r1) goto L75
                goto L99
            L75:
                r11 = r2
                r2 = r13
                r13 = r11
            L78:
                java.lang.Boolean r13 = (java.lang.Boolean) r13
                boolean r13 = r13.booleanValue()
                if (r13 == 0) goto L81
                return r2
            L81:
                long r7 = r12.f45338d
                r13 = 0
                r0.L$0 = r13
                r0.label = r4
                java.lang.Object r13 = kotlinx.coroutines.DelayKt.delay(r7, r0)
                if (r13 != r1) goto L47
                goto L99
            L8f:
                rxhttp.wrapper.coroutines.a r13 = r12.f45336b
                r0.label = r3
                java.lang.Object r13 = r13.await(r0)
                if (r13 != r1) goto L9a
            L99:
                return r1
            L9a:
                return r13
            */
            throw new UnsupportedOperationException("Method not decompiled: rxhttp.AwaitTransformKt.AnonymousClass2.await(kotlin.coroutines.e):java.lang.Object");
        }

        public final long getRemaining() {
            return this.f45335a;
        }

        public final void setRemaining(long j10) {
            this.f45335a = j10;
        }
    }

    /* JADX INFO: renamed from: rxhttp.AwaitTransformKt$retry$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @pb.d(c = "rxhttp.AwaitTransformKt$retry$1", f = "AwaitTransform.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C16811 extends SuspendLambda implements Function2<Throwable, e<? super Boolean>, Object> {
        int label;

        public C16811(e<? super C16811> eVar) {
            super(2, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final e<Unit> create(Object obj, e<?> eVar) {
            return new C16811(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l.throwOnFailure(obj);
            return pb.a.boxBoolean(true);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Throwable th2, e<? super Boolean> eVar) {
            return ((C16811) create(th2, eVar)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: rxhttp.AwaitTransformKt$retry$2, reason: invalid class name and case insensitive filesystem */
    public static final class C16822 implements rxhttp.wrapper.coroutines.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f45339a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ rxhttp.wrapper.coroutines.a f45340b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Function2 f45341c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ long f45342d;

        public C16822(long j10, rxhttp.wrapper.coroutines.a aVar, Function2 function2, long j11) {
            this.f45340b = aVar;
            this.f45341c = function2;
            this.f45342d = j11;
            this.f45339a = j10;
        }

        /* JADX WARN: Removed duplicated region for block: B:43:0x00ab A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:44:0x00ac A[PHI: r11
          0x00ac: PHI (r11v13 java.lang.Object) = (r11v12 java.lang.Object), (r11v1 java.lang.Object) binds: [B:42:0x00a9, B:14:0x002e] A[DONT_GENERATE, DONT_INLINE], RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // rxhttp.wrapper.coroutines.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object await(kotlin.coroutines.e<? super T> r11) throws java.lang.Throwable {
            /*
                r10 = this;
                boolean r0 = r11 instanceof rxhttp.AwaitTransformKt$retry$2$await$1
                if (r0 == 0) goto L13
                r0 = r11
                rxhttp.AwaitTransformKt$retry$2$await$1 r0 = (rxhttp.AwaitTransformKt$retry$2$await$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                rxhttp.AwaitTransformKt$retry$2$await$1 r0 = new rxhttp.AwaitTransformKt$retry$2$await$1
                r0.<init>(r10, r11)
            L18:
                java.lang.Object r11 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 4
                r4 = 3
                r5 = 2
                r6 = 1
                if (r2 == 0) goto L50
                if (r2 == r6) goto L49
                if (r2 == r5) goto L3f
                if (r2 == r4) goto L3b
                if (r2 != r3) goto L33
                kotlin.l.throwOnFailure(r11)
                goto Lac
            L33:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L3b:
                kotlin.l.throwOnFailure(r11)
                goto La3
            L3f:
                long r5 = r0.J$0
                java.lang.Object r2 = r0.L$0
                java.lang.Throwable r2 = (java.lang.Throwable) r2
                kotlin.l.throwOnFailure(r11)
                goto L87
            L49:
                kotlin.l.throwOnFailure(r11)     // Catch: java.lang.Throwable -> L4d
                return r11
            L4d:
                r11 = move-exception
                r2 = r11
                goto L5f
            L50:
                kotlin.l.throwOnFailure(r11)
                rxhttp.wrapper.coroutines.a r11 = r10.f45340b     // Catch: java.lang.Throwable -> L4d
                r0.label = r6     // Catch: java.lang.Throwable -> L4d
                java.lang.Object r11 = r11.await(r0)     // Catch: java.lang.Throwable -> L4d
                if (r11 != r1) goto L5e
                goto Lab
            L5e:
                return r11
            L5f:
                kotlin.coroutines.CoroutineContext r11 = r0.get$context()
                rxhttp.AwaitTransformKt.throwCancellationCause(r2, r11)
                long r6 = r10.f45339a
                r8 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                int r11 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
                if (r11 == 0) goto L77
                r8 = 1
                long r8 = r6 - r8
                r10.f45339a = r8
            L77:
                kotlin.jvm.functions.Function2 r11 = r10.f45341c
                r0.L$0 = r2
                r0.J$0 = r6
                r0.label = r5
                java.lang.Object r11 = r11.invoke(r2, r0)
                if (r11 != r1) goto L86
                goto Lab
            L86:
                r5 = r6
            L87:
                java.lang.Boolean r11 = (java.lang.Boolean) r11
                boolean r11 = r11.booleanValue()
                r7 = 0
                int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                if (r5 <= 0) goto Lad
                if (r11 == 0) goto Lad
                long r5 = r10.f45342d
                r11 = 0
                r0.L$0 = r11
                r0.label = r4
                java.lang.Object r11 = kotlinx.coroutines.DelayKt.delay(r5, r0)
                if (r11 != r1) goto La3
                goto Lab
            La3:
                r0.label = r3
                java.lang.Object r11 = r10.await(r0)
                if (r11 != r1) goto Lac
            Lab:
                return r1
            Lac:
                return r11
            Lad:
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: rxhttp.AwaitTransformKt.C16822.await(kotlin.coroutines.e):java.lang.Object");
        }

        public final long getRetryTime() {
            return this.f45339a;
        }

        public final void setRetryTime(long j10) {
            this.f45339a = j10;
        }
    }

    /* JADX INFO: renamed from: rxhttp.AwaitTransformKt$safeAwait$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @pb.d(c = "rxhttp.AwaitTransformKt", f = "AwaitTransform.kt", i = {0}, l = {240}, m = "safeAwait", n = {"onCatch"}, s = {"L$0"})
    public static final class C16831<T> extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C16831(e<? super C16831> eVar) {
            super(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AwaitTransformKt.safeAwait((Deferred) null, (Function1) null, this);
        }
    }

    /* JADX INFO: renamed from: rxhttp.AwaitTransformKt$safeAwait$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @pb.d(c = "rxhttp.AwaitTransformKt", f = "AwaitTransform.kt", i = {0}, l = {249}, m = "safeAwait", n = {"onCatch"}, s = {"L$0"})
    public static final class C16842<T> extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C16842(e<? super C16842> eVar) {
            super(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AwaitTransformKt.safeAwait((rxhttp.wrapper.coroutines.a) null, (Function1) null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: rxhttp.AwaitTransformKt$startDelay$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\n"}, d2 = {"<anonymous>", o5.a.GPS_DIRECTION_TRUE}, k = 3, mv = {2, 1, 0}, xi = 48)
    @pb.d(c = "rxhttp.AwaitTransformKt$startDelay$1", f = "AwaitTransform.kt", i = {}, l = {191, 192}, m = "invokeSuspend", n = {}, s = {})
    public static final class C16851<T> extends SuspendLambda implements Function1<e<? super T>, Object> {
        final /* synthetic */ rxhttp.wrapper.coroutines.a $this_startDelay;
        final /* synthetic */ long $timeMillis;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16851(long j10, rxhttp.wrapper.coroutines.a aVar, e<? super C16851> eVar) {
            super(1, eVar);
            this.$timeMillis = j10;
            this.$this_startDelay = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final e<Unit> create(e<?> eVar) {
            return new C16851(this.$timeMillis, this.$this_startDelay, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                l.throwOnFailure(obj);
                long j10 = this.$timeMillis;
                this.label = 1;
                if (DelayKt.delay(j10, this) != coroutine_suspended) {
                }
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l.throwOnFailure(obj);
                return obj;
            }
            l.throwOnFailure(obj);
            rxhttp.wrapper.coroutines.a aVar = this.$this_startDelay;
            this.label = 2;
            Object objAwait = aVar.await(this);
            return objAwait == coroutine_suspended ? coroutine_suspended : objAwait;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(e<? super T> eVar) {
            return ((C16851) create(eVar)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: rxhttp.AwaitTransformKt$timeout$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\n"}, d2 = {"<anonymous>", o5.a.GPS_DIRECTION_TRUE}, k = 3, mv = {2, 1, 0}, xi = 48)
    @pb.d(c = "rxhttp.AwaitTransformKt$timeout$1", f = "AwaitTransform.kt", i = {}, l = {139}, m = "invokeSuspend", n = {}, s = {})
    public static final class C16861<T> extends SuspendLambda implements Function1<e<? super T>, Object> {
        final /* synthetic */ rxhttp.wrapper.coroutines.a $this_timeout;
        final /* synthetic */ long $timeMillis;
        int label;

        /* JADX INFO: renamed from: rxhttp.AwaitTransformKt$timeout$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", o5.a.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @pb.d(c = "rxhttp.AwaitTransformKt$timeout$1$1", f = "AwaitTransform.kt", i = {}, l = {139}, m = "invokeSuspend", n = {}, s = {})
        public static final class C06521 extends SuspendLambda implements Function2<CoroutineScope, e<? super T>, Object> {
            final /* synthetic */ rxhttp.wrapper.coroutines.a $this_timeout;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C06521(rxhttp.wrapper.coroutines.a aVar, e<? super C06521> eVar) {
                super(2, eVar);
                this.$this_timeout = aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final e<Unit> create(Object obj, e<?> eVar) {
                return new C06521(this.$this_timeout, eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l.throwOnFailure(obj);
                    return obj;
                }
                l.throwOnFailure(obj);
                rxhttp.wrapper.coroutines.a aVar = this.$this_timeout;
                this.label = 1;
                Object objAwait = aVar.await(this);
                return objAwait == coroutine_suspended ? coroutine_suspended : objAwait;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, e<? super T> eVar) {
                return ((C06521) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16861(long j10, rxhttp.wrapper.coroutines.a aVar, e<? super C16861> eVar) {
            super(1, eVar);
            this.$timeMillis = j10;
            this.$this_timeout = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final e<Unit> create(e<?> eVar) {
            return new C16861(this.$timeMillis, this.$this_timeout, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l.throwOnFailure(obj);
                return obj;
            }
            l.throwOnFailure(obj);
            long j10 = this.$timeMillis;
            C06521 c06521 = new C06521(this.$this_timeout, null);
            this.label = 1;
            Object objWithTimeout = TimeoutKt.withTimeout(j10, c06521, this);
            return objWithTimeout == coroutine_suspended ? coroutine_suspended : objWithTimeout;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(e<? super T> eVar) {
            return ((C16861) create(eVar)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: rxhttp.AwaitTransformKt$tryAwait$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pb.d(c = "rxhttp.AwaitTransformKt", f = "AwaitTransform.kt", i = {0}, l = {219}, m = "tryAwait", n = {"onCatch"}, s = {"L$0"})
    public static final class C16871<T> extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C16871(e<? super C16871> eVar) {
            super(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AwaitTransformKt.tryAwait((Deferred) null, (Function1<? super Throwable, Unit>) null, this);
        }
    }

    /* JADX INFO: renamed from: rxhttp.AwaitTransformKt$tryAwait$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pb.d(c = "rxhttp.AwaitTransformKt", f = "AwaitTransform.kt", i = {0}, l = {230}, m = "tryAwait", n = {"onCatch"}, s = {"L$0"})
    public static final class C16882<T> extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C16882(e<? super C16882> eVar) {
            super(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AwaitTransformKt.tryAwait((rxhttp.wrapper.coroutines.a) null, (Function1<? super Throwable, Unit>) null, this);
        }
    }

    @NotNull
    public static final <T> Flow<T> asFlow(@NotNull rxhttp.wrapper.coroutines.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return FlowKt.flow(new AnonymousClass1(aVar, null));
    }

    @NotNull
    public static final <T> Deferred<T> async(@NotNull rxhttp.wrapper.coroutines.a aVar, @NotNull CoroutineScope scope, @NotNull CoroutineContext context, @NotNull CoroutineStart start) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(start, "start");
        return BuildersKt.async(scope, context, start, new C16721(aVar, null));
    }

    public static /* synthetic */ Deferred async$default(rxhttp.wrapper.coroutines.a aVar, CoroutineScope coroutineScope, CoroutineContext coroutineContext, CoroutineStart coroutineStart, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            coroutineContext = SupervisorKt.SupervisorJob((Job) coroutineScope.getCoroutineContext().get(Job.INSTANCE));
        }
        if ((i10 & 4) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        return async(aVar, coroutineScope, coroutineContext, coroutineStart);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> java.lang.Object awaitResult(@org.jetbrains.annotations.NotNull rxhttp.wrapper.coroutines.a r4, @org.jetbrains.annotations.NotNull kotlin.coroutines.e<? super kotlin.Result<? extends T>> r5) {
        /*
            boolean r0 = r5 instanceof rxhttp.AwaitTransformKt.C16731
            if (r0 == 0) goto L13
            r0 = r5
            rxhttp.AwaitTransformKt$awaitResult$1 r0 = (rxhttp.AwaitTransformKt.C16731) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            rxhttp.AwaitTransformKt$awaitResult$1 r0 = new rxhttp.AwaitTransformKt$awaitResult$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            kotlin.l.throwOnFailure(r5)     // Catch: java.lang.Throwable -> L29
            goto L41
        L29:
            r4 = move-exception
            goto L46
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            kotlin.l.throwOnFailure(r5)
            kotlin.Result$a r5 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L29
            r0.label = r3     // Catch: java.lang.Throwable -> L29
            java.lang.Object r5 = r4.await(r0)     // Catch: java.lang.Throwable -> L29
            if (r5 != r1) goto L41
            return r1
        L41:
            java.lang.Object r4 = kotlin.Result.m4919constructorimpl(r5)     // Catch: java.lang.Throwable -> L29
            return r4
        L46:
            kotlin.coroutines.CoroutineContext r5 = r0.get$context()
            throwCancellationCause(r4, r5)
            kotlin.Result$a r5 = kotlin.Result.INSTANCE
            java.lang.Object r4 = kotlin.l.createFailure(r4)
            java.lang.Object r4 = kotlin.Result.m4919constructorimpl(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: rxhttp.AwaitTransformKt.awaitResult(rxhttp.wrapper.coroutines.a, kotlin.coroutines.e):java.lang.Object");
    }

    @NotNull
    public static final <T> rxhttp.wrapper.coroutines.a delay(@NotNull rxhttp.wrapper.coroutines.a aVar, long j10) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return newAwait(new C16741(aVar, j10, null));
    }

    @NotNull
    public static final <T> rxhttp.wrapper.coroutines.a flowOn(@NotNull rxhttp.wrapper.coroutines.a aVar, @NotNull CoroutineContext context) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        return newAwait(new C16751(context, aVar, null));
    }

    public static final boolean isCancellationCause(@NotNull Throwable th2, @NotNull CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(th2, "<this>");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        Job job = (Job) coroutineContext.get(Job.INSTANCE);
        if (job == null || !job.isCancelled()) {
            return false;
        }
        return Intrinsics.areEqual(th2, job.getCancellationException());
    }

    @NotNull
    public static final <T, R> rxhttp.wrapper.coroutines.a map(@NotNull rxhttp.wrapper.coroutines.a aVar, @NotNull Function2<? super T, ? super e<? super R>, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(map, "map");
        return newAwait(new C16761(map, aVar, null));
    }

    @NotNull
    public static final <T> rxhttp.wrapper.coroutines.a newAwait(@NotNull Function1<? super e<? super T>, ? extends Object> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return new d(block);
    }

    @NotNull
    public static final <T> rxhttp.wrapper.coroutines.a onEach(@NotNull rxhttp.wrapper.coroutines.a aVar, @NotNull Function2<? super T, ? super e<? super Unit>, ? extends Object> each) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(each, "each");
        return newAwait(new C16771(aVar, each, null));
    }

    @NotNull
    public static final <T> rxhttp.wrapper.coroutines.a onErrorReturn(@NotNull rxhttp.wrapper.coroutines.a aVar, @NotNull Function2<? super Throwable, ? super e<? super T>, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(map, "map");
        return newAwait(new C16781(aVar, map, null));
    }

    @NotNull
    public static final <T> rxhttp.wrapper.coroutines.a onErrorReturnItem(@NotNull rxhttp.wrapper.coroutines.a aVar, T t10) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return newAwait(new AwaitTransformKt$onErrorReturnItem$$inlined$onErrorReturn$1(aVar, null, t10));
    }

    @NotNull
    public static final <T> rxhttp.wrapper.coroutines.a onStart(@NotNull rxhttp.wrapper.coroutines.a aVar, @NotNull Function1<? super e<? super Unit>, ? extends Object> action) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        return newAwait(new C16791(action, aVar, null));
    }

    @NotNull
    public static final <T> rxhttp.wrapper.coroutines.a repeat(@NotNull rxhttp.wrapper.coroutines.a aVar, long j10, long j11, @NotNull Function2<? super T, ? super e<? super Boolean>, ? extends Object> stop) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(stop, "stop");
        return new AnonymousClass2(j10, aVar, stop, j11);
    }

    public static /* synthetic */ rxhttp.wrapper.coroutines.a repeat$default(rxhttp.wrapper.coroutines.a aVar, long j10, long j11, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = LongCompanionObject.MAX_VALUE;
        }
        long j12 = j10;
        if ((i10 & 2) != 0) {
            j11 = 0;
        }
        long j13 = j11;
        if ((i10 & 4) != 0) {
            function2 = new C16801(null);
        }
        return repeat(aVar, j12, j13, function2);
    }

    public static final <T, R> Object resultCatching(T t10, @NotNull Function1<? super T, ? extends R> function1, @NotNull e<? super Result<? extends R>> eVar) {
        try {
            Result.Companion companion = Result.INSTANCE;
            return Result.m4919constructorimpl(function1.invoke(t10));
        } catch (Throwable th2) {
            throwCancellationCause(th2, eVar.get$context());
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m4919constructorimpl(l.createFailure(th2));
        }
    }

    @NotNull
    public static final <T> rxhttp.wrapper.coroutines.a retry(@NotNull rxhttp.wrapper.coroutines.a aVar, long j10, long j11, @NotNull Function2<? super Throwable, ? super e<? super Boolean>, ? extends Object> test) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(test, "test");
        return new C16822(j10, aVar, test, j11);
    }

    public static /* synthetic */ rxhttp.wrapper.coroutines.a retry$default(rxhttp.wrapper.coroutines.a aVar, long j10, long j11, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = LongCompanionObject.MAX_VALUE;
        }
        long j12 = j10;
        if ((i10 & 2) != 0) {
            j11 = 0;
        }
        long j13 = j11;
        if ((i10 & 4) != 0) {
            function2 = new C16811(null);
        }
        return retry(aVar, j12, j13, function2);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> java.lang.Object safeAwait(@org.jetbrains.annotations.NotNull kotlinx.coroutines.Deferred<? extends T> r4, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super java.lang.Throwable, ? extends T> r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.e<? super T> r6) {
        /*
            boolean r0 = r6 instanceof rxhttp.AwaitTransformKt.C16831
            if (r0 == 0) goto L13
            r0 = r6
            rxhttp.AwaitTransformKt$safeAwait$1 r0 = (rxhttp.AwaitTransformKt.C16831) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            rxhttp.AwaitTransformKt$safeAwait$1 r0 = new rxhttp.AwaitTransformKt$safeAwait$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r4 = r0.L$0
            r5 = r4
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            kotlin.l.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L2e
            return r6
        L2e:
            r4 = move-exception
            goto L47
        L30:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L38:
            kotlin.l.throwOnFailure(r6)
            r0.L$0 = r5     // Catch: java.lang.Throwable -> L2e
            r0.label = r3     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r4 = r4.await(r0)     // Catch: java.lang.Throwable -> L2e
            if (r4 != r1) goto L46
            return r1
        L46:
            return r4
        L47:
            kotlin.coroutines.CoroutineContext r6 = r0.get$context()
            throwCancellationCause(r4, r6)
            java.lang.Object r4 = r5.invoke(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: rxhttp.AwaitTransformKt.safeAwait(kotlinx.coroutines.Deferred, kotlin.jvm.functions.Function1, kotlin.coroutines.e):java.lang.Object");
    }

    @NotNull
    public static final <T> rxhttp.wrapper.coroutines.a startDelay(@NotNull rxhttp.wrapper.coroutines.a aVar, long j10) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return newAwait(new C16851(j10, aVar, null));
    }

    public static final void throwCancellationCause(@NotNull Throwable th2, @NotNull CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(th2, "<this>");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        if (isCancellationCause(th2, coroutineContext)) {
            throw th2;
        }
    }

    @NotNull
    public static final <T> rxhttp.wrapper.coroutines.a timeout(@NotNull rxhttp.wrapper.coroutines.a aVar, long j10) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return newAwait(new C16861(j10, aVar, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> java.lang.Object tryAwait(@org.jetbrains.annotations.NotNull kotlinx.coroutines.Deferred<? extends T> r4, kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.Unit> r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.e<? super T> r6) {
        /*
            boolean r0 = r6 instanceof rxhttp.AwaitTransformKt.C16871
            if (r0 == 0) goto L13
            r0 = r6
            rxhttp.AwaitTransformKt$tryAwait$1 r0 = (rxhttp.AwaitTransformKt.C16871) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            rxhttp.AwaitTransformKt$tryAwait$1 r0 = new rxhttp.AwaitTransformKt$tryAwait$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r4 = r0.L$0
            r5 = r4
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            kotlin.l.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L2e
            return r6
        L2e:
            r4 = move-exception
            goto L47
        L30:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L38:
            kotlin.l.throwOnFailure(r6)
            r0.L$0 = r5     // Catch: java.lang.Throwable -> L2e
            r0.label = r3     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r4 = r4.await(r0)     // Catch: java.lang.Throwable -> L2e
            if (r4 != r1) goto L46
            return r1
        L46:
            return r4
        L47:
            kotlin.coroutines.CoroutineContext r6 = r0.get$context()
            kotlinx.coroutines.JobKt.ensureActive(r6)
            kotlin.coroutines.CoroutineContext r6 = r0.get$context()
            throwCancellationCause(r4, r6)
            if (r5 == 0) goto L5a
            r5.invoke(r4)
        L5a:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: rxhttp.AwaitTransformKt.tryAwait(kotlinx.coroutines.Deferred, kotlin.jvm.functions.Function1, kotlin.coroutines.e):java.lang.Object");
    }

    public static /* synthetic */ Object tryAwait$default(Deferred deferred, Function1 function1, e eVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function1 = null;
        }
        return tryAwait(deferred, (Function1<? super Throwable, Unit>) function1, eVar);
    }

    public static /* synthetic */ Object tryAwait$default(rxhttp.wrapper.coroutines.a aVar, Function1 function1, e eVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function1 = null;
        }
        return tryAwait(aVar, (Function1<? super Throwable, Unit>) function1, eVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> java.lang.Object safeAwait(@org.jetbrains.annotations.NotNull rxhttp.wrapper.coroutines.a r4, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super java.lang.Throwable, ? extends T> r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.e<? super T> r6) {
        /*
            boolean r0 = r6 instanceof rxhttp.AwaitTransformKt.C16842
            if (r0 == 0) goto L13
            r0 = r6
            rxhttp.AwaitTransformKt$safeAwait$2 r0 = (rxhttp.AwaitTransformKt.C16842) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            rxhttp.AwaitTransformKt$safeAwait$2 r0 = new rxhttp.AwaitTransformKt$safeAwait$2
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r4 = r0.L$0
            r5 = r4
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            kotlin.l.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L2e
            return r6
        L2e:
            r4 = move-exception
            goto L47
        L30:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L38:
            kotlin.l.throwOnFailure(r6)
            r0.L$0 = r5     // Catch: java.lang.Throwable -> L2e
            r0.label = r3     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r4 = r4.await(r0)     // Catch: java.lang.Throwable -> L2e
            if (r4 != r1) goto L46
            return r1
        L46:
            return r4
        L47:
            kotlin.coroutines.CoroutineContext r6 = r0.get$context()
            throwCancellationCause(r4, r6)
            java.lang.Object r4 = r5.invoke(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: rxhttp.AwaitTransformKt.safeAwait(rxhttp.wrapper.coroutines.a, kotlin.jvm.functions.Function1, kotlin.coroutines.e):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> java.lang.Object tryAwait(@org.jetbrains.annotations.NotNull rxhttp.wrapper.coroutines.a r4, kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.Unit> r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.e<? super T> r6) {
        /*
            boolean r0 = r6 instanceof rxhttp.AwaitTransformKt.C16882
            if (r0 == 0) goto L13
            r0 = r6
            rxhttp.AwaitTransformKt$tryAwait$2 r0 = (rxhttp.AwaitTransformKt.C16882) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            rxhttp.AwaitTransformKt$tryAwait$2 r0 = new rxhttp.AwaitTransformKt$tryAwait$2
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r4 = r0.L$0
            r5 = r4
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            kotlin.l.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L2e
            return r6
        L2e:
            r4 = move-exception
            goto L47
        L30:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L38:
            kotlin.l.throwOnFailure(r6)
            r0.L$0 = r5     // Catch: java.lang.Throwable -> L2e
            r0.label = r3     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r4 = r4.await(r0)     // Catch: java.lang.Throwable -> L2e
            if (r4 != r1) goto L46
            return r1
        L46:
            return r4
        L47:
            kotlin.coroutines.CoroutineContext r6 = r0.get$context()
            throwCancellationCause(r4, r6)
            if (r5 == 0) goto L53
            r5.invoke(r4)
        L53:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: rxhttp.AwaitTransformKt.tryAwait(rxhttp.wrapper.coroutines.a, kotlin.jvm.functions.Function1, kotlin.coroutines.e):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> java.lang.Object awaitResult(@org.jetbrains.annotations.NotNull rxhttp.wrapper.coroutines.a r4, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super T, kotlin.Unit> r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.e<? super kotlin.Result<? extends T>> r6) {
        /*
            boolean r0 = r6 instanceof rxhttp.AwaitTransformKt.AnonymousClass3
            if (r0 == 0) goto L13
            r0 = r6
            rxhttp.AwaitTransformKt$awaitResult$3 r0 = (rxhttp.AwaitTransformKt.AnonymousClass3) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            rxhttp.AwaitTransformKt$awaitResult$3 r0 = new rxhttp.AwaitTransformKt$awaitResult$3
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r4 = r0.L$0
            r5 = r4
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            kotlin.l.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L2e
            goto L48
        L2e:
            r4 = move-exception
            goto L4d
        L30:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L38:
            kotlin.l.throwOnFailure(r6)
            kotlin.Result$a r6 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L2e
            r0.L$0 = r5     // Catch: java.lang.Throwable -> L2e
            r0.label = r3     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r6 = r4.await(r0)     // Catch: java.lang.Throwable -> L2e
            if (r6 != r1) goto L48
            return r1
        L48:
            java.lang.Object r4 = kotlin.Result.m4919constructorimpl(r6)     // Catch: java.lang.Throwable -> L2e
            goto L5e
        L4d:
            kotlin.coroutines.CoroutineContext r6 = r0.get$context()
            throwCancellationCause(r4, r6)
            kotlin.Result$a r6 = kotlin.Result.INSTANCE
            java.lang.Object r4 = kotlin.l.createFailure(r4)
            java.lang.Object r4 = kotlin.Result.m4919constructorimpl(r4)
        L5e:
            boolean r6 = kotlin.Result.m4926isSuccessimpl(r4)
            if (r6 == 0) goto L67
            r5.invoke(r4)
        L67:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: rxhttp.AwaitTransformKt.awaitResult(rxhttp.wrapper.coroutines.a, kotlin.jvm.functions.Function1, kotlin.coroutines.e):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> java.lang.Object awaitResult(@org.jetbrains.annotations.NotNull kotlinx.coroutines.Deferred<? extends T> r4, @org.jetbrains.annotations.NotNull kotlin.coroutines.e<? super kotlin.Result<? extends T>> r5) {
        /*
            boolean r0 = r5 instanceof rxhttp.AwaitTransformKt.AnonymousClass4
            if (r0 == 0) goto L13
            r0 = r5
            rxhttp.AwaitTransformKt$awaitResult$4 r0 = (rxhttp.AwaitTransformKt.AnonymousClass4) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            rxhttp.AwaitTransformKt$awaitResult$4 r0 = new rxhttp.AwaitTransformKt$awaitResult$4
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            kotlin.l.throwOnFailure(r5)     // Catch: java.lang.Throwable -> L29
            goto L41
        L29:
            r4 = move-exception
            goto L46
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            kotlin.l.throwOnFailure(r5)
            kotlin.Result$a r5 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L29
            r0.label = r3     // Catch: java.lang.Throwable -> L29
            java.lang.Object r5 = r4.await(r0)     // Catch: java.lang.Throwable -> L29
            if (r5 != r1) goto L41
            return r1
        L41:
            java.lang.Object r4 = kotlin.Result.m4919constructorimpl(r5)     // Catch: java.lang.Throwable -> L29
            return r4
        L46:
            kotlin.coroutines.CoroutineContext r5 = r0.get$context()
            throwCancellationCause(r4, r5)
            kotlin.Result$a r5 = kotlin.Result.INSTANCE
            java.lang.Object r4 = kotlin.l.createFailure(r4)
            java.lang.Object r4 = kotlin.Result.m4919constructorimpl(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: rxhttp.AwaitTransformKt.awaitResult(kotlinx.coroutines.Deferred, kotlin.coroutines.e):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> java.lang.Object awaitResult(@org.jetbrains.annotations.NotNull kotlinx.coroutines.Deferred<? extends T> r4, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super T, kotlin.Unit> r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.e<? super kotlin.Result<? extends T>> r6) {
        /*
            boolean r0 = r6 instanceof rxhttp.AwaitTransformKt.AnonymousClass6
            if (r0 == 0) goto L13
            r0 = r6
            rxhttp.AwaitTransformKt$awaitResult$6 r0 = (rxhttp.AwaitTransformKt.AnonymousClass6) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            rxhttp.AwaitTransformKt$awaitResult$6 r0 = new rxhttp.AwaitTransformKt$awaitResult$6
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r4 = r0.L$0
            r5 = r4
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            kotlin.l.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L2e
            goto L48
        L2e:
            r4 = move-exception
            goto L4d
        L30:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L38:
            kotlin.l.throwOnFailure(r6)
            kotlin.Result$a r6 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L2e
            r0.L$0 = r5     // Catch: java.lang.Throwable -> L2e
            r0.label = r3     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r6 = r4.await(r0)     // Catch: java.lang.Throwable -> L2e
            if (r6 != r1) goto L48
            return r1
        L48:
            java.lang.Object r4 = kotlin.Result.m4919constructorimpl(r6)     // Catch: java.lang.Throwable -> L2e
            goto L5e
        L4d:
            kotlin.coroutines.CoroutineContext r6 = r0.get$context()
            throwCancellationCause(r4, r6)
            kotlin.Result$a r6 = kotlin.Result.INSTANCE
            java.lang.Object r4 = kotlin.l.createFailure(r4)
            java.lang.Object r4 = kotlin.Result.m4919constructorimpl(r4)
        L5e:
            boolean r6 = kotlin.Result.m4926isSuccessimpl(r4)
            if (r6 == 0) goto L67
            r5.invoke(r4)
        L67:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: rxhttp.AwaitTransformKt.awaitResult(kotlinx.coroutines.Deferred, kotlin.jvm.functions.Function1, kotlin.coroutines.e):java.lang.Object");
    }
}
