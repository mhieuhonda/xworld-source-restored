package com.tinder.scarlet.internal.connection;

import com.tinder.StateMachine;
import com.tinder.StateMachine$GraphBuilder.StateDefinitionBuilder;
import com.tinder.scarlet.internal.connection.Connection;
import com.tinder.scarlet.lifecycle.LifecycleRegistry;
import fa.b;
import fa.c;
import fa.d;
import fa.h;
import fa.j;
import fa.m;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.processors.PublishProcessor;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.i;
import kotlin.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import la.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class Connection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final StateManager f23524a;

    public static final class Factory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f23525a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final m.b f23526b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a f23527c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Scheduler f23528d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final i f23529e;

        public Factory(@NotNull c lifecycle, @NotNull m.b webSocketFactory, @NotNull a backoffStrategy, @NotNull Scheduler scheduler) {
            Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
            Intrinsics.checkNotNullParameter(webSocketFactory, "webSocketFactory");
            Intrinsics.checkNotNullParameter(backoffStrategy, "backoffStrategy");
            Intrinsics.checkNotNullParameter(scheduler, "scheduler");
            this.f23525a = lifecycle;
            this.f23526b = webSocketFactory;
            this.f23527c = backoffStrategy;
            this.f23528d = scheduler;
            this.f23529e = j.lazy(new Function0<LifecycleRegistry>() { // from class: com.tinder.scarlet.internal.connection.Connection$Factory$sharedLifecycle$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final LifecycleRegistry invoke() {
                    return this.this$0.a();
                }
            });
        }

        public final LifecycleRegistry a() {
            LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(0L, 1, null);
            this.f23525a.subscribe(lifecycleRegistry);
            return lifecycleRegistry;
        }

        public final c b() {
            return (c) this.f23529e.getValue();
        }

        @NotNull
        public final Connection create() {
            return new Connection(new StateManager(b(), this.f23526b, this.f23527c, this.f23528d));
        }
    }

    public static final class StateManager {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f23530a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final m.b f23531b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a f23532c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Scheduler f23533d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final ha.a f23534e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final PublishProcessor f23535f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final StateMachine f23536g;

        public StateManager(@NotNull c lifecycle, @NotNull m.b webSocketFactory, @NotNull a backoffStrategy, @NotNull Scheduler scheduler) {
            Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
            Intrinsics.checkNotNullParameter(webSocketFactory, "webSocketFactory");
            Intrinsics.checkNotNullParameter(backoffStrategy, "backoffStrategy");
            Intrinsics.checkNotNullParameter(scheduler, "scheduler");
            this.f23530a = lifecycle;
            this.f23531b = webSocketFactory;
            this.f23532c = backoffStrategy;
            this.f23533d = scheduler;
            this.f23534e = new ha.a(this);
            PublishProcessor publishProcessorCreate = PublishProcessor.create();
            Intrinsics.checkNotNullExpressionValue(publishProcessorCreate, "create<Event>()");
            this.f23535f = publishProcessorCreate;
            this.f23536g = StateMachine.Companion.create(new Function1<StateMachine.GraphBuilder, Unit>() { // from class: com.tinder.scarlet.internal.connection.Connection$StateManager$stateMachine$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(StateMachine.GraphBuilder graphBuilder) {
                    invoke2(graphBuilder);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull StateMachine.GraphBuilder create) {
                    Intrinsics.checkNotNullParameter(create, "$this$create");
                    final Connection.StateManager stateManager = this.this$0;
                    Function1<StateDefinitionBuilder, Unit> function1 = new Function1<StateDefinitionBuilder, Unit>() { // from class: com.tinder.scarlet.internal.connection.Connection$StateManager$stateMachine$1.1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(StateDefinitionBuilder stateDefinitionBuilder) {
                            invoke(stateDefinitionBuilder);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(@NotNull final StateDefinitionBuilder state) {
                            Intrinsics.checkNotNullParameter(state, "$this$state");
                            final Connection.StateManager stateManager2 = stateManager;
                            state.onEnter(new Function2<j.d, b, Unit>() { // from class: com.tinder.scarlet.internal.connection.Connection.StateManager.stateMachine.1.1.1
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(j.d dVar, b bVar) {
                                    invoke2(dVar, bVar);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(@NotNull j.d onEnter, @NotNull b it) {
                                    Intrinsics.checkNotNullParameter(onEnter, "$this$onEnter");
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    stateManager2.f();
                                }
                            });
                            StateMachine.Matcher matcherC = stateManager.c();
                            final Connection.StateManager stateManager3 = stateManager;
                            state.on(matcherC, new Function2<j.d, b.a.C0364a, StateMachine.b.a.C0337a>() { // from class: com.tinder.scarlet.internal.connection.Connection.StateManager.stateMachine.1.1.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                @NotNull
                                public final StateMachine.b.a.C0337a invoke(@NotNull j.d on2, @NotNull b.a.C0364a it) {
                                    Intrinsics.checkNotNullParameter(on2, "$this$on");
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    return StateMachine.GraphBuilder.StateDefinitionBuilder.transitionTo$default(state, on2, new j.b(stateManager3.e(), 0), null, 2, null);
                                }
                            });
                            StateMachine.Matcher matcherD = stateManager.d();
                            final Connection.StateManager stateManager4 = stateManager;
                            state.on(matcherD, new Function2<j.d, b.a.C0364a, StateMachine.b.a.C0337a>() { // from class: com.tinder.scarlet.internal.connection.Connection.StateManager.stateMachine.1.1.3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                @NotNull
                                public final StateMachine.b.a.C0337a invoke(@NotNull j.d on2, @NotNull b.a.C0364a it) {
                                    Intrinsics.checkNotNullParameter(on2, "$this$on");
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    stateManager4.f();
                                    return StateMachine.GraphBuilder.StateDefinitionBuilder.dontTransition$default(state, on2, null, 1, null);
                                }
                            });
                            state.on(StateMachine.Matcher.Companion.any(b.a.C0365b.class), new Function2<j.d, b.a.C0365b, StateMachine.b.a.C0337a>() { // from class: com.tinder.scarlet.internal.connection.Connection.StateManager.stateMachine.1.1.4
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                @NotNull
                                public final StateMachine.b.a.C0337a invoke(@NotNull j.d on2, @NotNull b.a.C0365b it) {
                                    Intrinsics.checkNotNullParameter(on2, "$this$on");
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    return StateMachine.GraphBuilder.StateDefinitionBuilder.transitionTo$default(state, on2, j.c.INSTANCE, null, 2, null);
                                }
                            });
                        }
                    };
                    StateMachine.Matcher.a aVar = StateMachine.Matcher.Companion;
                    create.state(aVar.any(j.d.class), function1);
                    final Connection.StateManager stateManager2 = this.this$0;
                    create.state(aVar.any(j.f.class), new Function1<StateDefinitionBuilder, Unit>() { // from class: com.tinder.scarlet.internal.connection.Connection$StateManager$stateMachine$1.2
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(StateDefinitionBuilder stateDefinitionBuilder) {
                            invoke(stateDefinitionBuilder);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(@NotNull final StateDefinitionBuilder state) {
                            Intrinsics.checkNotNullParameter(state, "$this$state");
                            final Connection.StateManager stateManager3 = stateManager2;
                            state.onEnter(new Function2<j.f, b, Unit>() { // from class: com.tinder.scarlet.internal.connection.Connection.StateManager.stateMachine.1.2.1
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(j.f fVar, b bVar) {
                                    invoke2(fVar, bVar);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(@NotNull j.f onEnter, @NotNull b it) {
                                    Intrinsics.checkNotNullParameter(onEnter, "$this$onEnter");
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    stateManager3.f();
                                }
                            });
                            final Connection.StateManager stateManager4 = stateManager2;
                            Function2<j.f, b.C0366b, StateMachine.b.a.C0337a> function2 = new Function2<j.f, b.C0366b, StateMachine.b.a.C0337a>() { // from class: com.tinder.scarlet.internal.connection.Connection.StateManager.stateMachine.1.2.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                @NotNull
                                public final StateMachine.b.a.C0337a invoke(@NotNull j.f on2, @NotNull b.C0366b it) {
                                    Intrinsics.checkNotNullParameter(on2, "$this$on");
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    return StateMachine.GraphBuilder.StateDefinitionBuilder.transitionTo$default(state, on2, new j.b(stateManager4.e(), on2.getRetryCount() + 1), null, 2, null);
                                }
                            };
                            StateMachine.Matcher.a aVar2 = StateMachine.Matcher.Companion;
                            state.on(aVar2.any(b.C0366b.class), function2);
                            StateMachine.Matcher matcherC = stateManager2.c();
                            final Connection.StateManager stateManager5 = stateManager2;
                            state.on(matcherC, new Function2<j.f, b.a.C0364a, StateMachine.b.a.C0337a>() { // from class: com.tinder.scarlet.internal.connection.Connection.StateManager.stateMachine.1.2.3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                @NotNull
                                public final StateMachine.b.a.C0337a invoke(@NotNull j.f on2, @NotNull b.a.C0364a it) {
                                    Intrinsics.checkNotNullParameter(on2, "$this$on");
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    stateManager5.f();
                                    return StateMachine.GraphBuilder.StateDefinitionBuilder.dontTransition$default(state, on2, null, 1, null);
                                }
                            });
                            StateMachine.Matcher matcherD = stateManager2.d();
                            final Connection.StateManager stateManager6 = stateManager2;
                            state.on(matcherD, new Function2<j.f, b.a.C0364a, StateMachine.b.a.C0337a>() { // from class: com.tinder.scarlet.internal.connection.Connection.StateManager.stateMachine.1.2.4
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                @NotNull
                                public final StateMachine.b.a.C0337a invoke(@NotNull j.f on2, @NotNull b.a.C0364a it) {
                                    Intrinsics.checkNotNullParameter(on2, "$this$on");
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    stateManager6.a(on2);
                                    return StateMachine.GraphBuilder.StateDefinitionBuilder.transitionTo$default(state, on2, j.d.INSTANCE, null, 2, null);
                                }
                            });
                            final Connection.StateManager stateManager7 = stateManager2;
                            state.on(aVar2.any(b.a.C0365b.class), new Function2<j.f, b.a.C0365b, StateMachine.b.a.C0337a>() { // from class: com.tinder.scarlet.internal.connection.Connection.StateManager.stateMachine.1.2.5
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                @NotNull
                                public final StateMachine.b.a.C0337a invoke(@NotNull j.f on2, @NotNull b.a.C0365b it) {
                                    Intrinsics.checkNotNullParameter(on2, "$this$on");
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    stateManager7.a(on2);
                                    return StateMachine.GraphBuilder.StateDefinitionBuilder.transitionTo$default(state, on2, j.c.INSTANCE, null, 2, null);
                                }
                            });
                        }
                    });
                    final Connection.StateManager stateManager3 = this.this$0;
                    create.state(aVar.any(j.b.class), new Function1<StateDefinitionBuilder, Unit>() { // from class: com.tinder.scarlet.internal.connection.Connection$StateManager$stateMachine$1.3
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(StateDefinitionBuilder stateDefinitionBuilder) {
                            invoke(stateDefinitionBuilder);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(@NotNull final StateDefinitionBuilder state) {
                            Intrinsics.checkNotNullParameter(state, "$this$state");
                            state.on(stateManager3.h(), new Function2<j.b, b.d.a, StateMachine.b.a.C0337a>() { // from class: com.tinder.scarlet.internal.connection.Connection.StateManager.stateMachine.1.3.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                @NotNull
                                public final StateMachine.b.a.C0337a invoke(@NotNull j.b on2, @NotNull b.d.a it) {
                                    Intrinsics.checkNotNullParameter(on2, "$this$on");
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    return StateMachine.GraphBuilder.StateDefinitionBuilder.transitionTo$default(state, on2, new j.a(on2.getSession$scarlet()), null, 2, null);
                                }
                            });
                            final Connection.StateManager stateManager4 = stateManager3;
                            state.on(StateMachine.Matcher.Companion.any(b.d.C0367b.class), new Function2<j.b, b.d.C0367b, StateMachine.b.a.C0337a>() { // from class: com.tinder.scarlet.internal.connection.Connection.StateManager.stateMachine.1.3.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                @NotNull
                                public final StateMachine.b.a.C0337a invoke(@NotNull j.b on2, @NotNull b.d.C0367b it) {
                                    Intrinsics.checkNotNullParameter(on2, "$this$on");
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    if (!stateManager4.f23532c.getShouldBackoff()) {
                                        return StateMachine.GraphBuilder.StateDefinitionBuilder.transitionTo$default(state, on2, j.d.INSTANCE, null, 2, null);
                                    }
                                    long jBackoffDurationMillisAt = stateManager4.f23532c.backoffDurationMillisAt(on2.getRetryCount());
                                    return StateMachine.GraphBuilder.StateDefinitionBuilder.transitionTo$default(state, on2, new j.f(stateManager4.g(jBackoffDurationMillisAt), on2.getRetryCount(), jBackoffDurationMillisAt), null, 2, null);
                                }
                            });
                        }
                    });
                    final Connection.StateManager stateManager4 = this.this$0;
                    create.state(aVar.any(j.a.class), new Function1<StateDefinitionBuilder, Unit>() { // from class: com.tinder.scarlet.internal.connection.Connection$StateManager$stateMachine$1.4
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(StateDefinitionBuilder stateDefinitionBuilder) {
                            invoke(stateDefinitionBuilder);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(@NotNull final StateDefinitionBuilder state) {
                            Intrinsics.checkNotNullParameter(state, "$this$state");
                            final Connection.StateManager stateManager5 = stateManager4;
                            state.onEnter(new Function2<j.a, b, Unit>() { // from class: com.tinder.scarlet.internal.connection.Connection.StateManager.stateMachine.1.4.1
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(j.a aVar2, b bVar) {
                                    invoke2(aVar2, bVar);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(@NotNull j.a onEnter, @NotNull b it) {
                                    Intrinsics.checkNotNullParameter(onEnter, "$this$onEnter");
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    stateManager5.f();
                                }
                            });
                            StateMachine.Matcher matcherC = stateManager4.c();
                            final Connection.StateManager stateManager6 = stateManager4;
                            state.on(matcherC, new Function2<j.a, b.a.C0364a, StateMachine.b.a.C0337a>() { // from class: com.tinder.scarlet.internal.connection.Connection.StateManager.stateMachine.1.4.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                @NotNull
                                public final StateMachine.b.a.C0337a invoke(@NotNull j.a on2, @NotNull b.a.C0364a it) {
                                    Intrinsics.checkNotNullParameter(on2, "$this$on");
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    stateManager6.f();
                                    return StateMachine.GraphBuilder.StateDefinitionBuilder.dontTransition$default(state, on2, null, 1, null);
                                }
                            });
                            StateMachine.Matcher matcherD = stateManager4.d();
                            final Connection.StateManager stateManager7 = stateManager4;
                            state.on(matcherD, new Function2<j.a, b.a.C0364a, StateMachine.b.a.C0337a>() { // from class: com.tinder.scarlet.internal.connection.Connection.StateManager.stateMachine.1.4.3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                @NotNull
                                public final StateMachine.b.a.C0337a invoke(@NotNull j.a on2, @NotNull b.a.C0364a it) {
                                    Intrinsics.checkNotNullParameter(on2, "$this$on");
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    stateManager7.b(on2, it.getState());
                                    return StateMachine.GraphBuilder.StateDefinitionBuilder.transitionTo$default(state, on2, j.e.INSTANCE, null, 2, null);
                                }
                            });
                            Function2<j.a, b.a.C0365b, StateMachine.b.a.C0337a> function2 = new Function2<j.a, b.a.C0365b, StateMachine.b.a.C0337a>() { // from class: com.tinder.scarlet.internal.connection.Connection.StateManager.stateMachine.1.4.4
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                @NotNull
                                public final StateMachine.b.a.C0337a invoke(@NotNull j.a on2, @NotNull b.a.C0365b it) {
                                    Intrinsics.checkNotNullParameter(on2, "$this$on");
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    on2.getSession$scarlet().getWebSocket().cancel();
                                    return StateMachine.GraphBuilder.StateDefinitionBuilder.transitionTo$default(state, on2, j.c.INSTANCE, null, 2, null);
                                }
                            };
                            StateMachine.Matcher.a aVar2 = StateMachine.Matcher.Companion;
                            state.on(aVar2.any(b.a.C0365b.class), function2);
                            final Connection.StateManager stateManager8 = stateManager4;
                            state.on(aVar2.any(b.d.C0367b.class), new Function2<j.a, b.d.C0367b, StateMachine.b.a.C0337a>() { // from class: com.tinder.scarlet.internal.connection.Connection.StateManager.stateMachine.1.4.5
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                @NotNull
                                public final StateMachine.b.a.C0337a invoke(@NotNull j.a on2, @NotNull b.d.C0367b it) {
                                    Intrinsics.checkNotNullParameter(on2, "$this$on");
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    if (!stateManager8.f23532c.getShouldBackoff()) {
                                        return StateMachine.GraphBuilder.StateDefinitionBuilder.transitionTo$default(state, on2, j.d.INSTANCE, null, 2, null);
                                    }
                                    long jBackoffDurationMillisAt = stateManager8.f23532c.backoffDurationMillisAt(0);
                                    return StateMachine.GraphBuilder.StateDefinitionBuilder.transitionTo$default(state, on2, new j.f(stateManager8.g(jBackoffDurationMillisAt), 0, jBackoffDurationMillisAt), null, 2, null);
                                }
                            });
                        }
                    });
                    create.state(aVar.any(j.e.class), new Function1<StateDefinitionBuilder, Unit>() { // from class: com.tinder.scarlet.internal.connection.Connection$StateManager$stateMachine$1.5
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(StateDefinitionBuilder stateDefinitionBuilder) {
                            invoke(stateDefinitionBuilder);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(@NotNull final StateDefinitionBuilder state) {
                            Intrinsics.checkNotNullParameter(state, "$this$state");
                            state.on(StateMachine.Matcher.Companion.any(b.d.C0367b.class), new Function2<j.e, b.d.C0367b, StateMachine.b.a.C0337a>() { // from class: com.tinder.scarlet.internal.connection.Connection.StateManager.stateMachine.1.5.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                @NotNull
                                public final StateMachine.b.a.C0337a invoke(@NotNull j.e on2, @NotNull b.d.C0367b it) {
                                    Intrinsics.checkNotNullParameter(on2, "$this$on");
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    return StateMachine.GraphBuilder.StateDefinitionBuilder.transitionTo$default(state, on2, j.d.INSTANCE, null, 2, null);
                                }
                            });
                        }
                    });
                    final Connection.StateManager stateManager5 = this.this$0;
                    create.state(aVar.any(j.c.class), new Function1<StateDefinitionBuilder, Unit>() { // from class: com.tinder.scarlet.internal.connection.Connection$StateManager$stateMachine$1.6
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(StateDefinitionBuilder stateDefinitionBuilder) {
                            invoke(stateDefinitionBuilder);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(@NotNull StateDefinitionBuilder state) {
                            Intrinsics.checkNotNullParameter(state, "$this$state");
                            final Connection.StateManager stateManager6 = stateManager5;
                            state.onEnter(new Function2<j.c, b, Unit>() { // from class: com.tinder.scarlet.internal.connection.Connection.StateManager.stateMachine.1.6.1
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(j.c cVar, b bVar) {
                                    invoke2(cVar, bVar);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(@NotNull j.c onEnter, @NotNull b it) {
                                    Intrinsics.checkNotNullParameter(onEnter, "$this$onEnter");
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    stateManager6.f23534e.dispose();
                                }
                            });
                        }
                    });
                    create.initialState(j.d.INSTANCE);
                    final Connection.StateManager stateManager6 = this.this$0;
                    create.onTransition(new Function1<StateMachine.c, Unit>() { // from class: com.tinder.scarlet.internal.connection.Connection$StateManager$stateMachine$1.7
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(StateMachine.c cVar) {
                            invoke2(cVar);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull StateMachine.c transition) {
                            Intrinsics.checkNotNullParameter(transition, "transition");
                            Connection.StateManager stateManager7 = stateManager6;
                            if (!(transition instanceof StateMachine.c.b) || Intrinsics.areEqual(transition.getFromState(), ((StateMachine.c.b) transition).getToState())) {
                                return;
                            }
                            stateManager7.f23535f.onNext(new b.c(stateManager7.getState()));
                        }
                    });
                }
            });
        }

        public final void a(j.f fVar) {
            fVar.getTimerDisposable$scarlet().dispose();
        }

        public final void b(j.a aVar, c.a aVar2) {
            if (aVar2 instanceof c.a.AbstractC0369c.b) {
                aVar.getSession$scarlet().getWebSocket().close(((c.a.AbstractC0369c.b) aVar2).getShutdownReason());
            } else if (Intrinsics.areEqual(aVar2, c.a.AbstractC0369c.C0370a.INSTANCE)) {
                aVar.getSession$scarlet().getWebSocket().cancel();
            }
        }

        public final StateMachine.Matcher c() {
            return StateMachine.Matcher.Companion.any(b.a.C0364a.class).where(new Function1<b.a.C0364a, Boolean>() { // from class: com.tinder.scarlet.internal.connection.Connection$StateManager$lifecycleStart$1
                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final Boolean invoke(@NotNull b.a.C0364a where) {
                    Intrinsics.checkNotNullParameter(where, "$this$where");
                    return Boolean.valueOf(Intrinsics.areEqual(where.getState(), c.a.b.INSTANCE));
                }
            });
        }

        public final StateMachine.Matcher d() {
            return StateMachine.Matcher.Companion.any(b.a.C0364a.class).where(new Function1<b.a.C0364a, Boolean>() { // from class: com.tinder.scarlet.internal.connection.Connection$StateManager$lifecycleStop$1
                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final Boolean invoke(@NotNull b.a.C0364a where) {
                    Intrinsics.checkNotNullParameter(where, "$this$where");
                    return Boolean.valueOf(where.getState() instanceof c.a.AbstractC0369c);
                }
            });
        }

        public final h e() {
            m mVarCreate = this.f23531b.create();
            ha.c cVar = new ha.c(this);
            Flowable.fromPublisher(mVarCreate.open()).observeOn(this.f23533d).cast(m.a.class).subscribe((FlowableSubscriber) cVar);
            return new h(mVarCreate, cVar);
        }

        public final void f() {
            this.f23534e.requestNext();
        }

        public final Disposable g(long j10) {
            ha.b bVar = new ha.b(this);
            Flowable.timer(j10, TimeUnit.MILLISECONDS, this.f23533d).onBackpressureBuffer().subscribe((FlowableSubscriber<? super Long>) bVar);
            return bVar;
        }

        @NotNull
        public final c getLifecycle() {
            return this.f23530a;
        }

        @NotNull
        public final fa.j getState() {
            return (fa.j) this.f23536g.getState();
        }

        public final StateMachine.Matcher h() {
            return StateMachine.Matcher.Companion.any(b.d.a.class).where(new Function1<b.d.a, Boolean>() { // from class: com.tinder.scarlet.internal.connection.Connection$StateManager$webSocketOpen$1
                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final Boolean invoke(@NotNull b.d.a where) {
                    Intrinsics.checkNotNullParameter(where, "$this$where");
                    return Boolean.valueOf(where.getEvent() instanceof m.a.d);
                }
            });
        }

        public final void handleEvent(@NotNull b event) {
            Intrinsics.checkNotNullParameter(event, "event");
            this.f23535f.onNext(event);
            this.f23536g.transition(event);
        }

        @NotNull
        public final Flowable<b> observeEvent() {
            Flowable flowableOnBackpressureBuffer = this.f23535f.onBackpressureBuffer();
            Intrinsics.checkNotNullExpressionValue(flowableOnBackpressureBuffer, "eventProcessor.onBackpressureBuffer()");
            return flowableOnBackpressureBuffer;
        }

        public final void subscribe() {
            this.f23530a.subscribe(this.f23534e);
        }
    }

    public Connection(@NotNull StateManager stateManager) {
        Intrinsics.checkNotNullParameter(stateManager, "stateManager");
        this.f23524a = stateManager;
    }

    @NotNull
    public final StateManager getStateManager() {
        return this.f23524a;
    }

    @NotNull
    public final Flowable<b> observeEvent() {
        return this.f23524a.observeEvent();
    }

    public final boolean send(@NotNull d message) {
        Intrinsics.checkNotNullParameter(message, "message");
        fa.j state = this.f23524a.getState();
        if (state instanceof j.a) {
            return ((j.a) state).getSession$scarlet().getWebSocket().send(message);
        }
        return false;
    }

    public final void startForever() {
        this.f23524a.subscribe();
    }
}
