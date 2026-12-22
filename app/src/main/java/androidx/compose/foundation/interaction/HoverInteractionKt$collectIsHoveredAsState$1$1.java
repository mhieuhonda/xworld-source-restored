package androidx.compose.foundation.interaction;

import androidx.compose.runtime.s1;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@pb.d(c = "androidx.compose.foundation.interaction.HoverInteractionKt$collectIsHoveredAsState$1$1", f = "HoverInteraction.kt", i = {}, l = {69}, m = "invokeSuspend", n = {}, s = {})
public final class HoverInteractionKt$collectIsHoveredAsState$1$1 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super Unit>, Object> {
    final /* synthetic */ s1 $isHovered;
    final /* synthetic */ g $this_collectIsHoveredAsState;
    int label;

    public static final class a implements FlowCollector {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ List f5024a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ s1 f5025b;

        public a(List list, s1 s1Var) {
            this.f5024a = list;
            this.f5025b = s1Var;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public /* bridge */ /* synthetic */ Object emit(Object obj, kotlin.coroutines.e eVar) {
            return emit((f) obj, (kotlin.coroutines.e<? super Unit>) eVar);
        }

        public final Object emit(@NotNull f fVar, @NotNull kotlin.coroutines.e<? super Unit> eVar) {
            if (fVar instanceof d) {
                this.f5024a.add(fVar);
            } else if (fVar instanceof e) {
                this.f5024a.remove(((e) fVar).getEnter());
            }
            this.f5025b.setValue(pb.a.boxBoolean(!this.f5024a.isEmpty()));
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HoverInteractionKt$collectIsHoveredAsState$1$1(g gVar, s1 s1Var, kotlin.coroutines.e<? super HoverInteractionKt$collectIsHoveredAsState$1$1> eVar) {
        super(2, eVar);
        this.$this_collectIsHoveredAsState = gVar;
        this.$isHovered = s1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.e<Unit> create(Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        return new HoverInteractionKt$collectIsHoveredAsState$1$1(this.$this_collectIsHoveredAsState, this.$isHovered, eVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            kotlin.l.throwOnFailure(obj);
            ArrayList arrayList = new ArrayList();
            Flow<f> interactions = this.$this_collectIsHoveredAsState.getInteractions();
            a aVar = new a(arrayList, this.$isHovered);
            this.label = 1;
            if (interactions.collect(aVar, this) == coroutine_suspended) {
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

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(@NotNull CoroutineScope coroutineScope, kotlin.coroutines.e<? super Unit> eVar) {
        return ((HoverInteractionKt$collectIsHoveredAsState$1$1) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
    }
}
