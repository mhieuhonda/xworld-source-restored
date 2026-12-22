package androidx.compose.foundation.text2;

import androidx.compose.material3.n;
import androidx.compose.ui.focus.v;
import androidx.compose.ui.m;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.e;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import pb.d;

/* JADX INFO: loaded from: classes.dex */
public final class SecureTextFieldController {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f6422a = new a(new SecureTextFieldController$passwordRevealFilter$1(this));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.compose.foundation.text2.input.a f6423b = new androidx.compose.foundation.text2.input.a() { // from class: androidx.compose.foundation.text2.b
        @Override // androidx.compose.foundation.text2.input.a
        public final int transform(int i10, int i11) {
            return SecureTextFieldController.b(this.f6428a, i10, i11);
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f6424c = androidx.compose.ui.focus.b.onFocusChanged(m.Companion, new Function1<v, Unit>() { // from class: androidx.compose.foundation.text2.SecureTextFieldController$focusChangeModifier$1
        {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(v vVar) {
            invoke2(vVar);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull v vVar) {
            if (vVar.isFocused()) {
                return;
            }
            this.this$0.getPasswordRevealFilter().hide();
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Channel f6425d = ChannelKt.Channel$default(Integer.MAX_VALUE, null, null, 6, null);

    /* JADX INFO: renamed from: androidx.compose.foundation.text2.SecureTextFieldController$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @d(c = "androidx.compose.foundation.text2.SecureTextFieldController$1", f = "BasicSecureTextField.kt", i = {}, l = {lh.b.KyberPolyBytes}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, e<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: androidx.compose.foundation.text2.SecureTextFieldController$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "", "it"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @d(c = "androidx.compose.foundation.text2.SecureTextFieldController$1$1", f = "BasicSecureTextField.kt", i = {}, l = {385}, m = "invokeSuspend", n = {}, s = {})
        public static final class C00921 extends SuspendLambda implements Function2<Unit, e<? super Unit>, Object> {
            int label;
            final /* synthetic */ SecureTextFieldController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00921(SecureTextFieldController secureTextFieldController, e<? super C00921> eVar) {
                super(2, eVar);
                this.this$0 = secureTextFieldController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final e<Unit> create(Object obj, @NotNull e<?> eVar) {
                return new C00921(this.this$0, eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    l.throwOnFailure(obj);
                    this.label = 1;
                    if (DelayKt.delay(n.TooltipDuration, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l.throwOnFailure(obj);
                }
                this.this$0.getPasswordRevealFilter().hide();
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull Unit unit, e<? super Unit> eVar) {
                return ((C00921) create(unit, eVar)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public AnonymousClass1(e<? super AnonymousClass1> eVar) {
            super(2, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final e<Unit> create(Object obj, @NotNull e<?> eVar) {
            return SecureTextFieldController.this.new AnonymousClass1(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                l.throwOnFailure(obj);
                Flow flowConsumeAsFlow = FlowKt.consumeAsFlow(SecureTextFieldController.this.f6425d);
                C00921 c00921 = new C00921(SecureTextFieldController.this, null);
                this.label = 1;
                if (FlowKt.collectLatest(flowConsumeAsFlow, c00921, this) == coroutine_suspended) {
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
            return ((AnonymousClass1) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public SecureTextFieldController(@NotNull CoroutineScope coroutineScope) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass1(null), 3, null);
    }

    public static final int b(SecureTextFieldController secureTextFieldController, int i10, int i11) {
        if (i10 == secureTextFieldController.f6422a.getRevealCodepointIndex$foundation_release()) {
            return i11;
        }
        return 8226;
    }

    public final void c() {
        if (ChannelResult.m5231isSuccessimpl(this.f6425d.mo5207trySendJP2dKIU(Unit.INSTANCE))) {
            return;
        }
        this.f6422a.hide();
    }

    @NotNull
    public final androidx.compose.foundation.text2.input.a getCodepointTransformation() {
        return this.f6423b;
    }

    @NotNull
    public final m getFocusChangeModifier() {
        return this.f6424c;
    }

    @NotNull
    public final a getPasswordRevealFilter() {
        return this.f6422a;
    }
}
