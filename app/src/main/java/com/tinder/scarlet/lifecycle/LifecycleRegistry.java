package com.tinder.scarlet.lifecycle;

import fa.c;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.FlowableTransformer;
import io.reactivex.Scheduler;
import io.reactivex.functions.BiPredicate;
import io.reactivex.processors.BehaviorProcessor;
import io.reactivex.processors.FlowableProcessor;
import io.reactivex.processors.PublishProcessor;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subscribers.DisposableSubscriber;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class LifecycleRegistry implements fa.c, gk.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FlowableProcessor f23576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FlowableProcessor f23577b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FlowableLifecycle f23578c;

    /* JADX INFO: renamed from: com.tinder.scarlet.lifecycle.LifecycleRegistry$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function2<c.a, c.a, Boolean> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(2, g.class, "isEquivalentTo", "isEquivalentTo(Lcom/tinder/scarlet/Lifecycle$State;Lcom/tinder/scarlet/Lifecycle$State;)Z", 1);
        }

        @Override // kotlin.jvm.functions.Function2
        @NotNull
        public final Boolean invoke(@NotNull c.a p02, @NotNull c.a p12) {
            Intrinsics.checkNotNullParameter(p02, "p0");
            Intrinsics.checkNotNullParameter(p12, "p1");
            return Boolean.valueOf(g.isEquivalentTo(p02, p12));
        }
    }

    /* JADX INFO: renamed from: com.tinder.scarlet.lifecycle.LifecycleRegistry$3, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function2<c.a, c.a, Boolean> {
        public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

        public AnonymousClass3() {
            super(2, g.class, "isEquivalentTo", "isEquivalentTo(Lcom/tinder/scarlet/Lifecycle$State;Lcom/tinder/scarlet/Lifecycle$State;)Z", 1);
        }

        @Override // kotlin.jvm.functions.Function2
        @NotNull
        public final Boolean invoke(@NotNull c.a p02, @NotNull c.a p12) {
            Intrinsics.checkNotNullParameter(p02, "p0");
            Intrinsics.checkNotNullParameter(p12, "p1");
            return Boolean.valueOf(g.isEquivalentTo(p02, p12));
        }
    }

    public final class a extends DisposableSubscriber {
        public a() {
        }

        @Override // io.reactivex.subscribers.DisposableSubscriber, io.reactivex.FlowableSubscriber, gk.c
        public void onComplete() {
            throw new IllegalStateException("Stream is terminated");
        }

        @Override // io.reactivex.subscribers.DisposableSubscriber, io.reactivex.FlowableSubscriber, gk.c
        /* JADX INFO: renamed from: onError */
        public void mo4856onError(@NotNull Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            throw new IllegalStateException("Stream is terminated", throwable);
        }

        @Override // io.reactivex.subscribers.DisposableSubscriber, io.reactivex.FlowableSubscriber, gk.c
        public void onNext(@NotNull c.a state) {
            Intrinsics.checkNotNullParameter(state, "state");
            LifecycleRegistry.this.f23577b.onNext(state);
            if (Intrinsics.areEqual(state, c.a.C0368a.INSTANCE)) {
                LifecycleRegistry.this.f23577b.onComplete();
                dispose();
            }
        }
    }

    public LifecycleRegistry(@NotNull FlowableProcessor<c.a> upstreamProcessor, @NotNull FlowableProcessor<c.a> downstreamProcessor, final long j10, @NotNull final Scheduler throttleScheduler) {
        Intrinsics.checkNotNullParameter(upstreamProcessor, "upstreamProcessor");
        Intrinsics.checkNotNullParameter(downstreamProcessor, "downstreamProcessor");
        Intrinsics.checkNotNullParameter(throttleScheduler, "throttleScheduler");
        this.f23576a = upstreamProcessor;
        this.f23577b = downstreamProcessor;
        Flowable<c.a> flowableOnBackpressureLatest = downstreamProcessor.onBackpressureLatest();
        Intrinsics.checkNotNullExpressionValue(flowableOnBackpressureLatest, "downstreamProcessor.onBackpressureLatest()");
        this.f23578c = new FlowableLifecycle(flowableOnBackpressureLatest, throttleScheduler);
        Flowable<c.a> flowableOnBackpressureLatest2 = upstreamProcessor.onBackpressureLatest();
        final AnonymousClass1 anonymousClass1 = AnonymousClass1.INSTANCE;
        Flowable<c.a> flowableDistinctUntilChanged = flowableOnBackpressureLatest2.distinctUntilChanged(new BiPredicate() { // from class: com.tinder.scarlet.lifecycle.d
            @Override // io.reactivex.functions.BiPredicate
            public final boolean test(Object obj, Object obj2) {
                return LifecycleRegistry.d(anonymousClass1, obj, obj2);
            }
        });
        final Function1<Flowable<c.a>, gk.b> function1 = new Function1<Flowable<c.a>, gk.b>() { // from class: com.tinder.scarlet.lifecycle.LifecycleRegistry.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final gk.b invoke(@NotNull Flowable<c.a> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                long j11 = j10;
                return j11 != 0 ? it.throttleWithTimeout(j11, TimeUnit.MILLISECONDS, throttleScheduler) : it;
            }
        };
        Flowable<R> flowableCompose = flowableDistinctUntilChanged.compose(new FlowableTransformer() { // from class: com.tinder.scarlet.lifecycle.e
            @Override // io.reactivex.FlowableTransformer
            public final gk.b apply(Flowable flowable) {
                return LifecycleRegistry.e(function1, flowable);
            }
        });
        final AnonymousClass3 anonymousClass3 = AnonymousClass3.INSTANCE;
        flowableCompose.distinctUntilChanged((BiPredicate<? super R, ? super R>) new BiPredicate() { // from class: com.tinder.scarlet.lifecycle.f
            @Override // io.reactivex.functions.BiPredicate
            public final boolean test(Object obj, Object obj2) {
                return LifecycleRegistry.f(anonymousClass3, obj, obj2);
            }
        }).subscribe((FlowableSubscriber) new a());
    }

    public static final boolean d(Function2 tmp0, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        return ((Boolean) tmp0.invoke(obj, obj2)).booleanValue();
    }

    public static final gk.b e(Function1 tmp0, Flowable p02) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        Intrinsics.checkNotNullParameter(p02, "p0");
        return (gk.b) tmp0.invoke(p02);
    }

    public static final boolean f(Function2 tmp0, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        return ((Boolean) tmp0.invoke(obj, obj2)).booleanValue();
    }

    @Override // fa.c
    @NotNull
    public fa.c combineWith(@NotNull fa.c... others) {
        Intrinsics.checkNotNullParameter(others, "others");
        return this.f23578c.combineWith(others);
    }

    @Override // gk.c
    public void onComplete() {
        this.f23576a.onNext(c.a.C0368a.INSTANCE);
    }

    @Override // gk.c
    /* JADX INFO: renamed from: onError */
    public void mo4856onError(Throwable th2) {
        this.f23576a.onNext(c.a.C0368a.INSTANCE);
    }

    @Override // gk.c
    public void onNext(c.a aVar) {
        this.f23576a.onNext(aVar);
    }

    @Override // gk.c
    public void onSubscribe(gk.d dVar) {
        this.f23576a.onSubscribe(dVar);
    }

    @Override // fa.c, gk.b
    public void subscribe(gk.c cVar) {
        this.f23578c.subscribe(cVar);
    }

    public /* synthetic */ LifecycleRegistry(long j10, Scheduler scheduler, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0L : j10, scheduler);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LifecycleRegistry(long j10, @NotNull Scheduler scheduler) {
        Intrinsics.checkNotNullParameter(scheduler, "scheduler");
        PublishProcessor publishProcessorCreate = PublishProcessor.create();
        Intrinsics.checkNotNullExpressionValue(publishProcessorCreate, "create()");
        BehaviorProcessor behaviorProcessorCreate = BehaviorProcessor.create();
        Intrinsics.checkNotNullExpressionValue(behaviorProcessorCreate, "create()");
        this(publishProcessorCreate, behaviorProcessorCreate, j10, scheduler);
    }

    public /* synthetic */ LifecycleRegistry(long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0L : j10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LifecycleRegistry(long j10) {
        Scheduler schedulerComputation = Schedulers.computation();
        Intrinsics.checkNotNullExpressionValue(schedulerComputation, "computation()");
        this(j10, schedulerComputation);
    }
}
