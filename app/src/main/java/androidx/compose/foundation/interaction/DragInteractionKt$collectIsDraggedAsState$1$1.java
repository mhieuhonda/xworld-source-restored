package androidx.compose.foundation.interaction;

import androidx.compose.foundation.interaction.a;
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
@pb.d(c = "androidx.compose.foundation.interaction.DragInteractionKt$collectIsDraggedAsState$1$1", f = "DragInteraction.kt", i = {}, l = {84}, m = "invokeSuspend", n = {}, s = {})
final class DragInteractionKt$collectIsDraggedAsState$1$1 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super Unit>, Object> {
    final /* synthetic */ s1 $isDragged;
    final /* synthetic */ g $this_collectIsDraggedAsState;
    int label;

    public static final class a implements FlowCollector {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ List f5020a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ s1 f5021b;

        public a(List list, s1 s1Var) {
            this.f5020a = list;
            this.f5021b = s1Var;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public /* bridge */ /* synthetic */ Object emit(Object obj, kotlin.coroutines.e eVar) {
            return emit((f) obj, (kotlin.coroutines.e<? super Unit>) eVar);
        }

        public final Object emit(@NotNull f fVar, @NotNull kotlin.coroutines.e<? super Unit> eVar) {
            if (fVar instanceof a.b) {
                this.f5020a.add(fVar);
            } else if (fVar instanceof a.c) {
                this.f5020a.remove(((a.c) fVar).getStart());
            } else if (fVar instanceof a.C0058a) {
                this.f5020a.remove(((a.C0058a) fVar).getStart());
            }
            this.f5021b.setValue(pb.a.boxBoolean(!this.f5020a.isEmpty()));
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DragInteractionKt$collectIsDraggedAsState$1$1(g gVar, s1 s1Var, kotlin.coroutines.e<? super DragInteractionKt$collectIsDraggedAsState$1$1> eVar) {
        super(2, eVar);
        this.$this_collectIsDraggedAsState = gVar;
        this.$isDragged = s1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.e<Unit> create(Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        return new DragInteractionKt$collectIsDraggedAsState$1$1(this.$this_collectIsDraggedAsState, this.$isDragged, eVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            kotlin.l.throwOnFailure(obj);
            ArrayList arrayList = new ArrayList();
            Flow<f> interactions = this.$this_collectIsDraggedAsState.getInteractions();
            a aVar = new a(arrayList, this.$isDragged);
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
        return ((DragInteractionKt$collectIsDraggedAsState$1$1) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
    }
}
