package androidx.compose.foundation.layout;

import androidx.compose.ui.platform.y1;
import androidx.compose.ui.unit.LayoutDirection;
import com.tapjoy.TJAdUnitConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class PaddingKt {
    @NotNull
    /* JADX INFO: renamed from: PaddingValues-0680j_4, reason: not valid java name */
    public static final i0 m532PaddingValues0680j_4(float f10) {
        return new k0(f10, f10, f10, f10, null);
    }

    @NotNull
    /* JADX INFO: renamed from: PaddingValues-YgX7TsA, reason: not valid java name */
    public static final i0 m533PaddingValuesYgX7TsA(float f10, float f11) {
        return new k0(f10, f11, f10, f11, null);
    }

    /* JADX INFO: renamed from: PaddingValues-YgX7TsA$default, reason: not valid java name */
    public static /* synthetic */ i0 m534PaddingValuesYgX7TsA$default(float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = o4.i.m5602constructorimpl(0);
        }
        if ((i10 & 2) != 0) {
            f11 = o4.i.m5602constructorimpl(0);
        }
        return m533PaddingValuesYgX7TsA(f10, f11);
    }

    @NotNull
    /* JADX INFO: renamed from: PaddingValues-a9UjIt4, reason: not valid java name */
    public static final i0 m535PaddingValuesa9UjIt4(float f10, float f11, float f12, float f13) {
        return new k0(f10, f11, f12, f13, null);
    }

    /* JADX INFO: renamed from: PaddingValues-a9UjIt4$default, reason: not valid java name */
    public static /* synthetic */ i0 m536PaddingValuesa9UjIt4$default(float f10, float f11, float f12, float f13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = o4.i.m5602constructorimpl(0);
        }
        if ((i10 & 2) != 0) {
            f11 = o4.i.m5602constructorimpl(0);
        }
        if ((i10 & 4) != 0) {
            f12 = o4.i.m5602constructorimpl(0);
        }
        if ((i10 & 8) != 0) {
            f13 = o4.i.m5602constructorimpl(0);
        }
        return m535PaddingValuesa9UjIt4(f10, f11, f12, f13);
    }

    @NotNull
    /* JADX INFO: renamed from: absolutePadding-qDBjuR0, reason: not valid java name */
    public static final androidx.compose.ui.m m537absolutePaddingqDBjuR0(@NotNull androidx.compose.ui.m mVar, final float f10, final float f11, final float f12, final float f13) {
        return mVar.then(new PaddingElement(f10, f11, f12, f13, false, new Function1<y1, Unit>() { // from class: androidx.compose.foundation.layout.PaddingKt$absolutePadding$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(y1 y1Var) {
                invoke2(y1Var);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull y1 y1Var) {
                y1Var.setName("absolutePadding");
                y1Var.getProperties().set("left", o4.i.m5600boximpl(f10));
                y1Var.getProperties().set("top", o4.i.m5600boximpl(f11));
                y1Var.getProperties().set(TJAdUnitConstants.String.RIGHT, o4.i.m5600boximpl(f12));
                y1Var.getProperties().set(TJAdUnitConstants.String.BOTTOM, o4.i.m5600boximpl(f13));
            }
        }, null));
    }

    /* JADX INFO: renamed from: absolutePadding-qDBjuR0$default, reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.m m538absolutePaddingqDBjuR0$default(androidx.compose.ui.m mVar, float f10, float f11, float f12, float f13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = o4.i.m5602constructorimpl(0);
        }
        if ((i10 & 2) != 0) {
            f11 = o4.i.m5602constructorimpl(0);
        }
        if ((i10 & 4) != 0) {
            f12 = o4.i.m5602constructorimpl(0);
        }
        if ((i10 & 8) != 0) {
            f13 = o4.i.m5602constructorimpl(0);
        }
        return m537absolutePaddingqDBjuR0(mVar, f10, f11, f12, f13);
    }

    public static final float calculateEndPadding(@NotNull i0 i0Var, @NotNull LayoutDirection layoutDirection) {
        return layoutDirection == LayoutDirection.Ltr ? i0Var.mo603calculateRightPaddingu2uoSUM(layoutDirection) : i0Var.mo602calculateLeftPaddingu2uoSUM(layoutDirection);
    }

    public static final float calculateStartPadding(@NotNull i0 i0Var, @NotNull LayoutDirection layoutDirection) {
        return layoutDirection == LayoutDirection.Ltr ? i0Var.mo602calculateLeftPaddingu2uoSUM(layoutDirection) : i0Var.mo603calculateRightPaddingu2uoSUM(layoutDirection);
    }

    @NotNull
    public static final androidx.compose.ui.m padding(@NotNull androidx.compose.ui.m mVar, @NotNull final i0 i0Var) {
        return mVar.then(new PaddingValuesElement(i0Var, new Function1<y1, Unit>() { // from class: androidx.compose.foundation.layout.PaddingKt.padding.4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(y1 y1Var) {
                invoke2(y1Var);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull y1 y1Var) {
                y1Var.setName("padding");
                y1Var.getProperties().set("paddingValues", i0Var);
            }
        }));
    }

    @NotNull
    /* JADX INFO: renamed from: padding-3ABfNKs, reason: not valid java name */
    public static final androidx.compose.ui.m m539padding3ABfNKs(@NotNull androidx.compose.ui.m mVar, final float f10) {
        return mVar.then(new PaddingElement(f10, f10, f10, f10, true, new Function1<y1, Unit>() { // from class: androidx.compose.foundation.layout.PaddingKt.padding.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(y1 y1Var) {
                invoke2(y1Var);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull y1 y1Var) {
                y1Var.setName("padding");
                y1Var.setValue(o4.i.m5600boximpl(f10));
            }
        }, null));
    }

    @NotNull
    /* JADX INFO: renamed from: padding-VpY3zN4, reason: not valid java name */
    public static final androidx.compose.ui.m m540paddingVpY3zN4(@NotNull androidx.compose.ui.m mVar, final float f10, final float f11) {
        return mVar.then(new PaddingElement(f10, f11, f10, f11, true, new Function1<y1, Unit>() { // from class: androidx.compose.foundation.layout.PaddingKt.padding.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(y1 y1Var) {
                invoke2(y1Var);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull y1 y1Var) {
                y1Var.setName("padding");
                y1Var.getProperties().set("horizontal", o4.i.m5600boximpl(f10));
                y1Var.getProperties().set("vertical", o4.i.m5600boximpl(f11));
            }
        }, null));
    }

    /* JADX INFO: renamed from: padding-VpY3zN4$default, reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.m m541paddingVpY3zN4$default(androidx.compose.ui.m mVar, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = o4.i.m5602constructorimpl(0);
        }
        if ((i10 & 2) != 0) {
            f11 = o4.i.m5602constructorimpl(0);
        }
        return m540paddingVpY3zN4(mVar, f10, f11);
    }

    @NotNull
    /* JADX INFO: renamed from: padding-qDBjuR0, reason: not valid java name */
    public static final androidx.compose.ui.m m542paddingqDBjuR0(@NotNull androidx.compose.ui.m mVar, final float f10, final float f11, final float f12, final float f13) {
        return mVar.then(new PaddingElement(f10, f11, f12, f13, true, new Function1<y1, Unit>() { // from class: androidx.compose.foundation.layout.PaddingKt.padding.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(y1 y1Var) {
                invoke2(y1Var);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull y1 y1Var) {
                y1Var.setName("padding");
                y1Var.getProperties().set(TJAdUnitConstants.String.VIDEO_START, o4.i.m5600boximpl(f10));
                y1Var.getProperties().set("top", o4.i.m5600boximpl(f11));
                y1Var.getProperties().set("end", o4.i.m5600boximpl(f12));
                y1Var.getProperties().set(TJAdUnitConstants.String.BOTTOM, o4.i.m5600boximpl(f13));
            }
        }, null));
    }

    /* JADX INFO: renamed from: padding-qDBjuR0$default, reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.m m543paddingqDBjuR0$default(androidx.compose.ui.m mVar, float f10, float f11, float f12, float f13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = o4.i.m5602constructorimpl(0);
        }
        if ((i10 & 2) != 0) {
            f11 = o4.i.m5602constructorimpl(0);
        }
        if ((i10 & 4) != 0) {
            f12 = o4.i.m5602constructorimpl(0);
        }
        if ((i10 & 8) != 0) {
            f13 = o4.i.m5602constructorimpl(0);
        }
        return m542paddingqDBjuR0(mVar, f10, f11, f12, f13);
    }
}
