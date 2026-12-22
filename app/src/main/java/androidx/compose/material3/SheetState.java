package androidx.compose.material3;

import androidx.compose.runtime.saveable.SaverKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class SheetState {
    public static final int $stable = 0;

    @NotNull
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f7119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f7120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AnchoredDraggableState f7121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public o4.e f7122d;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final androidx.compose.runtime.saveable.d Saver(final boolean z10, @NotNull final Function1<? super SheetValue, Boolean> function1, @NotNull final o4.e eVar) {
            return SaverKt.Saver(new Function2<androidx.compose.runtime.saveable.e, SheetState, SheetValue>() { // from class: androidx.compose.material3.SheetState$Companion$Saver$1
                @Override // kotlin.jvm.functions.Function2
                public final SheetValue invoke(@NotNull androidx.compose.runtime.saveable.e eVar2, @NotNull SheetState sheetState) {
                    return sheetState.getCurrentValue();
                }
            }, new Function1<SheetValue, SheetState>() { // from class: androidx.compose.material3.SheetState$Companion$Saver$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final SheetState invoke(@NotNull SheetValue sheetValue) {
                    return new SheetState(z10, eVar, sheetValue, function1, false, 16, null);
                }
            });
        }

        public Companion() {
        }

        @NotNull
        public final androidx.compose.runtime.saveable.d Saver(final boolean z10, @NotNull final Function1<? super SheetValue, Boolean> function1) {
            return SaverKt.Saver(new Function2<androidx.compose.runtime.saveable.e, SheetState, SheetValue>() { // from class: androidx.compose.material3.SheetState$Companion$Saver$3
                @Override // kotlin.jvm.functions.Function2
                public final SheetValue invoke(@NotNull androidx.compose.runtime.saveable.e eVar, @NotNull SheetState sheetState) {
                    return sheetState.getCurrentValue();
                }
            }, new Function1<SheetValue, SheetState>() { // from class: androidx.compose.material3.SheetState$Companion$Saver$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final SheetState invoke(@NotNull SheetValue sheetValue) {
                    return new SheetState(z10, sheetValue, function1, false, 8, null);
                }
            });
        }
    }

    public SheetState(boolean z10, @NotNull SheetValue sheetValue, @NotNull Function1<? super SheetValue, Boolean> function1, boolean z11) {
        this.f7119a = z10;
        this.f7120b = z11;
        if (z10 && sheetValue == SheetValue.PartiallyExpanded) {
            throw new IllegalArgumentException("The initial value must not be set to PartiallyExpanded if skipPartiallyExpanded is set to true.");
        }
        if (z11 && sheetValue == SheetValue.Hidden) {
            throw new IllegalArgumentException("The initial value must not be set to Hidden if skipHiddenState is set to true.");
        }
        this.f7121c = new AnchoredDraggableState(sheetValue, new Function1<Float, Float>() { // from class: androidx.compose.material3.SheetState$anchoredDraggableState$1
            {
                super(1);
            }

            @NotNull
            public final Float invoke(float f10) {
                return Float.valueOf(this.this$0.a().mo29toPx0680j_4(o4.i.m5602constructorimpl(56)));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Float invoke(Float f10) {
                return invoke(f10.floatValue());
            }
        }, new Function0<Float>() { // from class: androidx.compose.material3.SheetState$anchoredDraggableState$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Float invoke() {
                return Float.valueOf(this.this$0.a().mo29toPx0680j_4(o4.i.m5602constructorimpl(125)));
            }
        }, h.INSTANCE.getAnimationSpec(), function1);
    }

    public static /* synthetic */ Object animateTo$material3_release$default(SheetState sheetState, SheetValue sheetValue, float f10, kotlin.coroutines.e eVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f10 = sheetState.f7121c.getLastVelocity();
        }
        return sheetState.animateTo$material3_release(sheetValue, f10, eVar);
    }

    public final o4.e a() {
        o4.e eVar = this.f7122d;
        if (eVar != null) {
            return eVar;
        }
        throw new IllegalArgumentException("SheetState did not have a density attached. Are you using SheetState with BottomSheetScaffold or ModalBottomSheet component?");
    }

    public final Object animateTo$material3_release(@NotNull SheetValue sheetValue, float f10, @NotNull kotlin.coroutines.e<? super Unit> eVar) throws Throwable {
        Object objAnimateTo = AnchoredDraggableKt.animateTo(this.f7121c, sheetValue, f10, eVar);
        return objAnimateTo == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objAnimateTo : Unit.INSTANCE;
    }

    public final Object expand(@NotNull kotlin.coroutines.e<? super Unit> eVar) {
        Object objAnimateTo$default = AnchoredDraggableKt.animateTo$default(this.f7121c, SheetValue.Expanded, 0.0f, eVar, 2, null);
        return objAnimateTo$default == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objAnimateTo$default : Unit.INSTANCE;
    }

    @NotNull
    public final AnchoredDraggableState getAnchoredDraggableState$material3_release() {
        return this.f7121c;
    }

    @NotNull
    public final SheetValue getCurrentValue() {
        return (SheetValue) this.f7121c.getCurrentValue();
    }

    public final o4.e getDensity$material3_release() {
        return this.f7122d;
    }

    public final boolean getHasExpandedState() {
        return this.f7121c.getAnchors().hasAnchorFor(SheetValue.Expanded);
    }

    public final boolean getHasPartiallyExpandedState() {
        return this.f7121c.getAnchors().hasAnchorFor(SheetValue.PartiallyExpanded);
    }

    public final Float getOffset$material3_release() {
        return Float.valueOf(this.f7121c.getOffset());
    }

    public final boolean getSkipHiddenState$material3_release() {
        return this.f7120b;
    }

    public final boolean getSkipPartiallyExpanded$material3_release() {
        return this.f7119a;
    }

    @NotNull
    public final SheetValue getTargetValue() {
        return (SheetValue) this.f7121c.getTargetValue();
    }

    public final Object hide(@NotNull kotlin.coroutines.e<? super Unit> eVar) {
        if (this.f7120b) {
            throw new IllegalStateException("Attempted to animate to hidden when skipHiddenState was enabled. Set skipHiddenState to false to use this function.");
        }
        Object objAnimateTo$material3_release$default = animateTo$material3_release$default(this, SheetValue.Hidden, 0.0f, eVar, 2, null);
        return objAnimateTo$material3_release$default == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objAnimateTo$material3_release$default : Unit.INSTANCE;
    }

    public final boolean isVisible() {
        return this.f7121c.getCurrentValue() != SheetValue.Hidden;
    }

    public final Object partialExpand(@NotNull kotlin.coroutines.e<? super Unit> eVar) {
        if (this.f7119a) {
            throw new IllegalStateException("Attempted to animate to partial expanded when skipPartiallyExpanded was enabled. Set skipPartiallyExpanded to false to use this function.");
        }
        Object objAnimateTo$material3_release$default = animateTo$material3_release$default(this, SheetValue.PartiallyExpanded, 0.0f, eVar, 2, null);
        return objAnimateTo$material3_release$default == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objAnimateTo$material3_release$default : Unit.INSTANCE;
    }

    public final float requireOffset() {
        return this.f7121c.requireOffset();
    }

    public final void setAnchoredDraggableState$material3_release(@NotNull AnchoredDraggableState anchoredDraggableState) {
        this.f7121c = anchoredDraggableState;
    }

    public final void setDensity$material3_release(o4.e eVar) {
        this.f7122d = eVar;
    }

    public final Object settle$material3_release(float f10, @NotNull kotlin.coroutines.e<? super Unit> eVar) throws Throwable {
        Object obj = this.f7121c.settle(f10, eVar);
        return obj == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? obj : Unit.INSTANCE;
    }

    public final Object show(@NotNull kotlin.coroutines.e<? super Unit> eVar) {
        Object objAnimateTo$material3_release$default = animateTo$material3_release$default(this, getHasPartiallyExpandedState() ? SheetValue.PartiallyExpanded : SheetValue.Expanded, 0.0f, eVar, 2, null);
        return objAnimateTo$material3_release$default == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objAnimateTo$material3_release$default : Unit.INSTANCE;
    }

    public final Object snapTo$material3_release(@NotNull SheetValue sheetValue, @NotNull kotlin.coroutines.e<? super Unit> eVar) throws Throwable {
        Object objSnapTo = AnchoredDraggableKt.snapTo(this.f7121c, sheetValue, eVar);
        return objSnapTo == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objSnapTo : Unit.INSTANCE;
    }

    public /* synthetic */ SheetState(boolean z10, SheetValue sheetValue, Function1 function1, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, (i10 & 2) != 0 ? SheetValue.Hidden : sheetValue, (i10 & 4) != 0 ? new Function1<SheetValue, Boolean>() { // from class: androidx.compose.material3.SheetState.1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull SheetValue sheetValue2) {
                return Boolean.TRUE;
            }
        } : function1, (i10 & 8) != 0 ? false : z11);
    }

    public /* synthetic */ SheetState(boolean z10, o4.e eVar, SheetValue sheetValue, Function1 function1, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, eVar, (i10 & 4) != 0 ? SheetValue.Hidden : sheetValue, (i10 & 8) != 0 ? new Function1<SheetValue, Boolean>() { // from class: androidx.compose.material3.SheetState.2
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull SheetValue sheetValue2) {
                return Boolean.TRUE;
            }
        } : function1, (i10 & 16) != 0 ? false : z11);
    }

    public SheetState(boolean z10, @NotNull o4.e eVar, @NotNull SheetValue sheetValue, @NotNull Function1<? super SheetValue, Boolean> function1, boolean z11) {
        this(z10, sheetValue, function1, z11);
        this.f7122d = eVar;
    }
}
