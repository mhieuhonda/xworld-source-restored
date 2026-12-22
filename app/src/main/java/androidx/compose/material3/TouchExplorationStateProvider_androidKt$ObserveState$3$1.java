package androidx.compose.material3;

import androidx.lifecycle.Lifecycle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/runtime/j0;", "Landroidx/compose/runtime/i0;", "invoke", "(Landroidx/compose/runtime/j0;)Landroidx/compose/runtime/i0;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nTouchExplorationStateProvider.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TouchExplorationStateProvider.android.kt\nandroidx/compose/material3/TouchExplorationStateProvider_androidKt$ObserveState$3$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,108:1\n64#2,5:109\n*S KotlinDebug\n*F\n+ 1 TouchExplorationStateProvider.android.kt\nandroidx/compose/material3/TouchExplorationStateProvider_androidKt$ObserveState$3$1\n*L\n72#1:109,5\n*E\n"})
public final class TouchExplorationStateProvider_androidKt$ObserveState$3$1 extends Lambda implements Function1<androidx.compose.runtime.j0, androidx.compose.runtime.i0> {
    final /* synthetic */ Function1<Lifecycle.Event, Unit> $handleEvent;
    final /* synthetic */ Function0<Unit> $onDispose;
    final /* synthetic */ Lifecycle $this_ObserveState;

    public static final class a implements androidx.compose.runtime.i0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function0 f7317a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Lifecycle f7318b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ androidx.lifecycle.w f7319c;

        public a(Function0 function0, Lifecycle lifecycle, androidx.lifecycle.w wVar) {
            this.f7317a = function0;
            this.f7318b = lifecycle;
            this.f7319c = wVar;
        }

        @Override // androidx.compose.runtime.i0
        public void dispose() {
            this.f7317a.invoke();
            this.f7318b.removeObserver(this.f7319c);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TouchExplorationStateProvider_androidKt$ObserveState$3$1(Lifecycle lifecycle, Function1<? super Lifecycle.Event, Unit> function1, Function0<Unit> function0) {
        super(1);
        this.$this_ObserveState = lifecycle;
        this.$handleEvent = function1;
        this.$onDispose = function0;
    }

    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final androidx.compose.runtime.i0 invoke(@NotNull androidx.compose.runtime.j0 j0Var) {
        final Function1<Lifecycle.Event, Unit> function1 = this.$handleEvent;
        androidx.lifecycle.w wVar = new androidx.lifecycle.w() { // from class: androidx.compose.material3.h4
            @Override // androidx.lifecycle.w
            public final void onStateChanged(androidx.lifecycle.a0 a0Var, Lifecycle.Event event) {
                function1.invoke(event);
            }
        };
        this.$this_ObserveState.addObserver(wVar);
        return new a(this.$onDispose, this.$this_ObserveState, wVar);
    }
}
