package androidx.compose.foundation.layout;

import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.y1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class WindowInsetsPadding_androidKt {
    @NotNull
    public static final androidx.compose.ui.m captionBarPadding(@NotNull androidx.compose.ui.m mVar) {
        return ComposedModifierKt.composed(mVar, InspectableValueKt.isDebugInspectorInfoEnabled() ? new Function1<y1, Unit>() { // from class: androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$captionBarPadding$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(y1 y1Var) {
                invoke2(y1Var);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull y1 y1Var) {
                y1Var.setName("captionBarPadding");
            }
        } : InspectableValueKt.getNoInspectorInfo(), new ub.n() { // from class: androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$captionBarPadding$$inlined$windowInsetsPadding$1
            @Override // ub.n
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((androidx.compose.ui.m) obj, (androidx.compose.runtime.k) obj2, ((Number) obj3).intValue());
            }

            @NotNull
            public final androidx.compose.ui.m invoke(@NotNull androidx.compose.ui.m mVar2, androidx.compose.runtime.k kVar, int i10) {
                kVar.startReplaceableGroup(359872873);
                if (androidx.compose.runtime.m.isTraceInProgress()) {
                    androidx.compose.runtime.m.traceEventStart(359872873, i10, -1, "androidx.compose.foundation.layout.windowInsetsPadding.<anonymous> (WindowInsetsPadding.android.kt:249)");
                }
                WindowInsetsHolder windowInsetsHolderCurrent = WindowInsetsHolder.Companion.current(kVar, 8);
                kVar.startReplaceableGroup(1157296644);
                boolean zChanged = kVar.changed(windowInsetsHolderCurrent);
                Object objRememberedValue = kVar.rememberedValue();
                if (zChanged || objRememberedValue == androidx.compose.runtime.k.Companion.getEmpty()) {
                    objRememberedValue = new InsetsPaddingModifier(windowInsetsHolderCurrent.getCaptionBar());
                    kVar.updateRememberedValue(objRememberedValue);
                }
                kVar.endReplaceableGroup();
                InsetsPaddingModifier insetsPaddingModifier = (InsetsPaddingModifier) objRememberedValue;
                if (androidx.compose.runtime.m.isTraceInProgress()) {
                    androidx.compose.runtime.m.traceEventEnd();
                }
                kVar.endReplaceableGroup();
                return insetsPaddingModifier;
            }
        });
    }

    @NotNull
    public static final androidx.compose.ui.m displayCutoutPadding(@NotNull androidx.compose.ui.m mVar) {
        return ComposedModifierKt.composed(mVar, InspectableValueKt.isDebugInspectorInfoEnabled() ? new Function1<y1, Unit>() { // from class: androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$displayCutoutPadding$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(y1 y1Var) {
                invoke2(y1Var);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull y1 y1Var) {
                y1Var.setName("displayCutoutPadding");
            }
        } : InspectableValueKt.getNoInspectorInfo(), new ub.n() { // from class: androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$displayCutoutPadding$$inlined$windowInsetsPadding$1
            @Override // ub.n
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((androidx.compose.ui.m) obj, (androidx.compose.runtime.k) obj2, ((Number) obj3).intValue());
            }

            @NotNull
            public final androidx.compose.ui.m invoke(@NotNull androidx.compose.ui.m mVar2, androidx.compose.runtime.k kVar, int i10) {
                kVar.startReplaceableGroup(359872873);
                if (androidx.compose.runtime.m.isTraceInProgress()) {
                    androidx.compose.runtime.m.traceEventStart(359872873, i10, -1, "androidx.compose.foundation.layout.windowInsetsPadding.<anonymous> (WindowInsetsPadding.android.kt:249)");
                }
                WindowInsetsHolder windowInsetsHolderCurrent = WindowInsetsHolder.Companion.current(kVar, 8);
                kVar.startReplaceableGroup(1157296644);
                boolean zChanged = kVar.changed(windowInsetsHolderCurrent);
                Object objRememberedValue = kVar.rememberedValue();
                if (zChanged || objRememberedValue == androidx.compose.runtime.k.Companion.getEmpty()) {
                    objRememberedValue = new InsetsPaddingModifier(windowInsetsHolderCurrent.getDisplayCutout());
                    kVar.updateRememberedValue(objRememberedValue);
                }
                kVar.endReplaceableGroup();
                InsetsPaddingModifier insetsPaddingModifier = (InsetsPaddingModifier) objRememberedValue;
                if (androidx.compose.runtime.m.isTraceInProgress()) {
                    androidx.compose.runtime.m.traceEventEnd();
                }
                kVar.endReplaceableGroup();
                return insetsPaddingModifier;
            }
        });
    }

    @NotNull
    public static final androidx.compose.ui.m imePadding(@NotNull androidx.compose.ui.m mVar) {
        return ComposedModifierKt.composed(mVar, InspectableValueKt.isDebugInspectorInfoEnabled() ? new Function1<y1, Unit>() { // from class: androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$imePadding$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(y1 y1Var) {
                invoke2(y1Var);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull y1 y1Var) {
                y1Var.setName("imePadding");
            }
        } : InspectableValueKt.getNoInspectorInfo(), new ub.n() { // from class: androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$imePadding$$inlined$windowInsetsPadding$1
            @Override // ub.n
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((androidx.compose.ui.m) obj, (androidx.compose.runtime.k) obj2, ((Number) obj3).intValue());
            }

            @NotNull
            public final androidx.compose.ui.m invoke(@NotNull androidx.compose.ui.m mVar2, androidx.compose.runtime.k kVar, int i10) {
                kVar.startReplaceableGroup(359872873);
                if (androidx.compose.runtime.m.isTraceInProgress()) {
                    androidx.compose.runtime.m.traceEventStart(359872873, i10, -1, "androidx.compose.foundation.layout.windowInsetsPadding.<anonymous> (WindowInsetsPadding.android.kt:249)");
                }
                WindowInsetsHolder windowInsetsHolderCurrent = WindowInsetsHolder.Companion.current(kVar, 8);
                kVar.startReplaceableGroup(1157296644);
                boolean zChanged = kVar.changed(windowInsetsHolderCurrent);
                Object objRememberedValue = kVar.rememberedValue();
                if (zChanged || objRememberedValue == androidx.compose.runtime.k.Companion.getEmpty()) {
                    objRememberedValue = new InsetsPaddingModifier(windowInsetsHolderCurrent.getIme());
                    kVar.updateRememberedValue(objRememberedValue);
                }
                kVar.endReplaceableGroup();
                InsetsPaddingModifier insetsPaddingModifier = (InsetsPaddingModifier) objRememberedValue;
                if (androidx.compose.runtime.m.isTraceInProgress()) {
                    androidx.compose.runtime.m.traceEventEnd();
                }
                kVar.endReplaceableGroup();
                return insetsPaddingModifier;
            }
        });
    }

    @NotNull
    public static final androidx.compose.ui.m mandatorySystemGesturesPadding(@NotNull androidx.compose.ui.m mVar) {
        return ComposedModifierKt.composed(mVar, InspectableValueKt.isDebugInspectorInfoEnabled() ? new Function1<y1, Unit>() { // from class: androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$mandatorySystemGesturesPadding$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(y1 y1Var) {
                invoke2(y1Var);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull y1 y1Var) {
                y1Var.setName("mandatorySystemGesturesPadding");
            }
        } : InspectableValueKt.getNoInspectorInfo(), new ub.n() { // from class: androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$mandatorySystemGesturesPadding$$inlined$windowInsetsPadding$1
            @Override // ub.n
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((androidx.compose.ui.m) obj, (androidx.compose.runtime.k) obj2, ((Number) obj3).intValue());
            }

            @NotNull
            public final androidx.compose.ui.m invoke(@NotNull androidx.compose.ui.m mVar2, androidx.compose.runtime.k kVar, int i10) {
                kVar.startReplaceableGroup(359872873);
                if (androidx.compose.runtime.m.isTraceInProgress()) {
                    androidx.compose.runtime.m.traceEventStart(359872873, i10, -1, "androidx.compose.foundation.layout.windowInsetsPadding.<anonymous> (WindowInsetsPadding.android.kt:249)");
                }
                WindowInsetsHolder windowInsetsHolderCurrent = WindowInsetsHolder.Companion.current(kVar, 8);
                kVar.startReplaceableGroup(1157296644);
                boolean zChanged = kVar.changed(windowInsetsHolderCurrent);
                Object objRememberedValue = kVar.rememberedValue();
                if (zChanged || objRememberedValue == androidx.compose.runtime.k.Companion.getEmpty()) {
                    objRememberedValue = new InsetsPaddingModifier(windowInsetsHolderCurrent.getMandatorySystemGestures());
                    kVar.updateRememberedValue(objRememberedValue);
                }
                kVar.endReplaceableGroup();
                InsetsPaddingModifier insetsPaddingModifier = (InsetsPaddingModifier) objRememberedValue;
                if (androidx.compose.runtime.m.isTraceInProgress()) {
                    androidx.compose.runtime.m.traceEventEnd();
                }
                kVar.endReplaceableGroup();
                return insetsPaddingModifier;
            }
        });
    }

    @NotNull
    public static final androidx.compose.ui.m navigationBarsPadding(@NotNull androidx.compose.ui.m mVar) {
        return ComposedModifierKt.composed(mVar, InspectableValueKt.isDebugInspectorInfoEnabled() ? new Function1<y1, Unit>() { // from class: androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$navigationBarsPadding$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(y1 y1Var) {
                invoke2(y1Var);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull y1 y1Var) {
                y1Var.setName("navigationBarsPadding");
            }
        } : InspectableValueKt.getNoInspectorInfo(), new ub.n() { // from class: androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$navigationBarsPadding$$inlined$windowInsetsPadding$1
            @Override // ub.n
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((androidx.compose.ui.m) obj, (androidx.compose.runtime.k) obj2, ((Number) obj3).intValue());
            }

            @NotNull
            public final androidx.compose.ui.m invoke(@NotNull androidx.compose.ui.m mVar2, androidx.compose.runtime.k kVar, int i10) {
                kVar.startReplaceableGroup(359872873);
                if (androidx.compose.runtime.m.isTraceInProgress()) {
                    androidx.compose.runtime.m.traceEventStart(359872873, i10, -1, "androidx.compose.foundation.layout.windowInsetsPadding.<anonymous> (WindowInsetsPadding.android.kt:249)");
                }
                WindowInsetsHolder windowInsetsHolderCurrent = WindowInsetsHolder.Companion.current(kVar, 8);
                kVar.startReplaceableGroup(1157296644);
                boolean zChanged = kVar.changed(windowInsetsHolderCurrent);
                Object objRememberedValue = kVar.rememberedValue();
                if (zChanged || objRememberedValue == androidx.compose.runtime.k.Companion.getEmpty()) {
                    objRememberedValue = new InsetsPaddingModifier(windowInsetsHolderCurrent.getNavigationBars());
                    kVar.updateRememberedValue(objRememberedValue);
                }
                kVar.endReplaceableGroup();
                InsetsPaddingModifier insetsPaddingModifier = (InsetsPaddingModifier) objRememberedValue;
                if (androidx.compose.runtime.m.isTraceInProgress()) {
                    androidx.compose.runtime.m.traceEventEnd();
                }
                kVar.endReplaceableGroup();
                return insetsPaddingModifier;
            }
        });
    }

    @NotNull
    public static final androidx.compose.ui.m safeContentPadding(@NotNull androidx.compose.ui.m mVar) {
        return ComposedModifierKt.composed(mVar, InspectableValueKt.isDebugInspectorInfoEnabled() ? new Function1<y1, Unit>() { // from class: androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$safeContentPadding$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(y1 y1Var) {
                invoke2(y1Var);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull y1 y1Var) {
                y1Var.setName("safeContentPadding");
            }
        } : InspectableValueKt.getNoInspectorInfo(), new ub.n() { // from class: androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$safeContentPadding$$inlined$windowInsetsPadding$1
            @Override // ub.n
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((androidx.compose.ui.m) obj, (androidx.compose.runtime.k) obj2, ((Number) obj3).intValue());
            }

            @NotNull
            public final androidx.compose.ui.m invoke(@NotNull androidx.compose.ui.m mVar2, androidx.compose.runtime.k kVar, int i10) {
                kVar.startReplaceableGroup(359872873);
                if (androidx.compose.runtime.m.isTraceInProgress()) {
                    androidx.compose.runtime.m.traceEventStart(359872873, i10, -1, "androidx.compose.foundation.layout.windowInsetsPadding.<anonymous> (WindowInsetsPadding.android.kt:249)");
                }
                WindowInsetsHolder windowInsetsHolderCurrent = WindowInsetsHolder.Companion.current(kVar, 8);
                kVar.startReplaceableGroup(1157296644);
                boolean zChanged = kVar.changed(windowInsetsHolderCurrent);
                Object objRememberedValue = kVar.rememberedValue();
                if (zChanged || objRememberedValue == androidx.compose.runtime.k.Companion.getEmpty()) {
                    objRememberedValue = new InsetsPaddingModifier(windowInsetsHolderCurrent.getSafeContent());
                    kVar.updateRememberedValue(objRememberedValue);
                }
                kVar.endReplaceableGroup();
                InsetsPaddingModifier insetsPaddingModifier = (InsetsPaddingModifier) objRememberedValue;
                if (androidx.compose.runtime.m.isTraceInProgress()) {
                    androidx.compose.runtime.m.traceEventEnd();
                }
                kVar.endReplaceableGroup();
                return insetsPaddingModifier;
            }
        });
    }

    @NotNull
    public static final androidx.compose.ui.m safeDrawingPadding(@NotNull androidx.compose.ui.m mVar) {
        return ComposedModifierKt.composed(mVar, InspectableValueKt.isDebugInspectorInfoEnabled() ? new Function1<y1, Unit>() { // from class: androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$safeDrawingPadding$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(y1 y1Var) {
                invoke2(y1Var);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull y1 y1Var) {
                y1Var.setName("safeDrawingPadding");
            }
        } : InspectableValueKt.getNoInspectorInfo(), new ub.n() { // from class: androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$safeDrawingPadding$$inlined$windowInsetsPadding$1
            @Override // ub.n
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((androidx.compose.ui.m) obj, (androidx.compose.runtime.k) obj2, ((Number) obj3).intValue());
            }

            @NotNull
            public final androidx.compose.ui.m invoke(@NotNull androidx.compose.ui.m mVar2, androidx.compose.runtime.k kVar, int i10) {
                kVar.startReplaceableGroup(359872873);
                if (androidx.compose.runtime.m.isTraceInProgress()) {
                    androidx.compose.runtime.m.traceEventStart(359872873, i10, -1, "androidx.compose.foundation.layout.windowInsetsPadding.<anonymous> (WindowInsetsPadding.android.kt:249)");
                }
                WindowInsetsHolder windowInsetsHolderCurrent = WindowInsetsHolder.Companion.current(kVar, 8);
                kVar.startReplaceableGroup(1157296644);
                boolean zChanged = kVar.changed(windowInsetsHolderCurrent);
                Object objRememberedValue = kVar.rememberedValue();
                if (zChanged || objRememberedValue == androidx.compose.runtime.k.Companion.getEmpty()) {
                    objRememberedValue = new InsetsPaddingModifier(windowInsetsHolderCurrent.getSafeDrawing());
                    kVar.updateRememberedValue(objRememberedValue);
                }
                kVar.endReplaceableGroup();
                InsetsPaddingModifier insetsPaddingModifier = (InsetsPaddingModifier) objRememberedValue;
                if (androidx.compose.runtime.m.isTraceInProgress()) {
                    androidx.compose.runtime.m.traceEventEnd();
                }
                kVar.endReplaceableGroup();
                return insetsPaddingModifier;
            }
        });
    }

    @NotNull
    public static final androidx.compose.ui.m safeGesturesPadding(@NotNull androidx.compose.ui.m mVar) {
        return ComposedModifierKt.composed(mVar, InspectableValueKt.isDebugInspectorInfoEnabled() ? new Function1<y1, Unit>() { // from class: androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$safeGesturesPadding$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(y1 y1Var) {
                invoke2(y1Var);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull y1 y1Var) {
                y1Var.setName("safeGesturesPadding");
            }
        } : InspectableValueKt.getNoInspectorInfo(), new ub.n() { // from class: androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$safeGesturesPadding$$inlined$windowInsetsPadding$1
            @Override // ub.n
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((androidx.compose.ui.m) obj, (androidx.compose.runtime.k) obj2, ((Number) obj3).intValue());
            }

            @NotNull
            public final androidx.compose.ui.m invoke(@NotNull androidx.compose.ui.m mVar2, androidx.compose.runtime.k kVar, int i10) {
                kVar.startReplaceableGroup(359872873);
                if (androidx.compose.runtime.m.isTraceInProgress()) {
                    androidx.compose.runtime.m.traceEventStart(359872873, i10, -1, "androidx.compose.foundation.layout.windowInsetsPadding.<anonymous> (WindowInsetsPadding.android.kt:249)");
                }
                WindowInsetsHolder windowInsetsHolderCurrent = WindowInsetsHolder.Companion.current(kVar, 8);
                kVar.startReplaceableGroup(1157296644);
                boolean zChanged = kVar.changed(windowInsetsHolderCurrent);
                Object objRememberedValue = kVar.rememberedValue();
                if (zChanged || objRememberedValue == androidx.compose.runtime.k.Companion.getEmpty()) {
                    objRememberedValue = new InsetsPaddingModifier(windowInsetsHolderCurrent.getSafeGestures());
                    kVar.updateRememberedValue(objRememberedValue);
                }
                kVar.endReplaceableGroup();
                InsetsPaddingModifier insetsPaddingModifier = (InsetsPaddingModifier) objRememberedValue;
                if (androidx.compose.runtime.m.isTraceInProgress()) {
                    androidx.compose.runtime.m.traceEventEnd();
                }
                kVar.endReplaceableGroup();
                return insetsPaddingModifier;
            }
        });
    }

    @NotNull
    public static final androidx.compose.ui.m statusBarsPadding(@NotNull androidx.compose.ui.m mVar) {
        return ComposedModifierKt.composed(mVar, InspectableValueKt.isDebugInspectorInfoEnabled() ? new Function1<y1, Unit>() { // from class: androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$statusBarsPadding$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(y1 y1Var) {
                invoke2(y1Var);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull y1 y1Var) {
                y1Var.setName("statusBarsPadding");
            }
        } : InspectableValueKt.getNoInspectorInfo(), new ub.n() { // from class: androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$statusBarsPadding$$inlined$windowInsetsPadding$1
            @Override // ub.n
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((androidx.compose.ui.m) obj, (androidx.compose.runtime.k) obj2, ((Number) obj3).intValue());
            }

            @NotNull
            public final androidx.compose.ui.m invoke(@NotNull androidx.compose.ui.m mVar2, androidx.compose.runtime.k kVar, int i10) {
                kVar.startReplaceableGroup(359872873);
                if (androidx.compose.runtime.m.isTraceInProgress()) {
                    androidx.compose.runtime.m.traceEventStart(359872873, i10, -1, "androidx.compose.foundation.layout.windowInsetsPadding.<anonymous> (WindowInsetsPadding.android.kt:249)");
                }
                WindowInsetsHolder windowInsetsHolderCurrent = WindowInsetsHolder.Companion.current(kVar, 8);
                kVar.startReplaceableGroup(1157296644);
                boolean zChanged = kVar.changed(windowInsetsHolderCurrent);
                Object objRememberedValue = kVar.rememberedValue();
                if (zChanged || objRememberedValue == androidx.compose.runtime.k.Companion.getEmpty()) {
                    objRememberedValue = new InsetsPaddingModifier(windowInsetsHolderCurrent.getStatusBars());
                    kVar.updateRememberedValue(objRememberedValue);
                }
                kVar.endReplaceableGroup();
                InsetsPaddingModifier insetsPaddingModifier = (InsetsPaddingModifier) objRememberedValue;
                if (androidx.compose.runtime.m.isTraceInProgress()) {
                    androidx.compose.runtime.m.traceEventEnd();
                }
                kVar.endReplaceableGroup();
                return insetsPaddingModifier;
            }
        });
    }

    @NotNull
    public static final androidx.compose.ui.m systemBarsPadding(@NotNull androidx.compose.ui.m mVar) {
        return ComposedModifierKt.composed(mVar, InspectableValueKt.isDebugInspectorInfoEnabled() ? new Function1<y1, Unit>() { // from class: androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$systemBarsPadding$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(y1 y1Var) {
                invoke2(y1Var);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull y1 y1Var) {
                y1Var.setName("systemBarsPadding");
            }
        } : InspectableValueKt.getNoInspectorInfo(), new ub.n() { // from class: androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$systemBarsPadding$$inlined$windowInsetsPadding$1
            @Override // ub.n
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((androidx.compose.ui.m) obj, (androidx.compose.runtime.k) obj2, ((Number) obj3).intValue());
            }

            @NotNull
            public final androidx.compose.ui.m invoke(@NotNull androidx.compose.ui.m mVar2, androidx.compose.runtime.k kVar, int i10) {
                kVar.startReplaceableGroup(359872873);
                if (androidx.compose.runtime.m.isTraceInProgress()) {
                    androidx.compose.runtime.m.traceEventStart(359872873, i10, -1, "androidx.compose.foundation.layout.windowInsetsPadding.<anonymous> (WindowInsetsPadding.android.kt:249)");
                }
                WindowInsetsHolder windowInsetsHolderCurrent = WindowInsetsHolder.Companion.current(kVar, 8);
                kVar.startReplaceableGroup(1157296644);
                boolean zChanged = kVar.changed(windowInsetsHolderCurrent);
                Object objRememberedValue = kVar.rememberedValue();
                if (zChanged || objRememberedValue == androidx.compose.runtime.k.Companion.getEmpty()) {
                    objRememberedValue = new InsetsPaddingModifier(windowInsetsHolderCurrent.getSystemBars());
                    kVar.updateRememberedValue(objRememberedValue);
                }
                kVar.endReplaceableGroup();
                InsetsPaddingModifier insetsPaddingModifier = (InsetsPaddingModifier) objRememberedValue;
                if (androidx.compose.runtime.m.isTraceInProgress()) {
                    androidx.compose.runtime.m.traceEventEnd();
                }
                kVar.endReplaceableGroup();
                return insetsPaddingModifier;
            }
        });
    }

    @NotNull
    public static final androidx.compose.ui.m systemGesturesPadding(@NotNull androidx.compose.ui.m mVar) {
        return ComposedModifierKt.composed(mVar, InspectableValueKt.isDebugInspectorInfoEnabled() ? new Function1<y1, Unit>() { // from class: androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$systemGesturesPadding$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(y1 y1Var) {
                invoke2(y1Var);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull y1 y1Var) {
                y1Var.setName("systemGesturesPadding");
            }
        } : InspectableValueKt.getNoInspectorInfo(), new ub.n() { // from class: androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$systemGesturesPadding$$inlined$windowInsetsPadding$1
            @Override // ub.n
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((androidx.compose.ui.m) obj, (androidx.compose.runtime.k) obj2, ((Number) obj3).intValue());
            }

            @NotNull
            public final androidx.compose.ui.m invoke(@NotNull androidx.compose.ui.m mVar2, androidx.compose.runtime.k kVar, int i10) {
                kVar.startReplaceableGroup(359872873);
                if (androidx.compose.runtime.m.isTraceInProgress()) {
                    androidx.compose.runtime.m.traceEventStart(359872873, i10, -1, "androidx.compose.foundation.layout.windowInsetsPadding.<anonymous> (WindowInsetsPadding.android.kt:249)");
                }
                WindowInsetsHolder windowInsetsHolderCurrent = WindowInsetsHolder.Companion.current(kVar, 8);
                kVar.startReplaceableGroup(1157296644);
                boolean zChanged = kVar.changed(windowInsetsHolderCurrent);
                Object objRememberedValue = kVar.rememberedValue();
                if (zChanged || objRememberedValue == androidx.compose.runtime.k.Companion.getEmpty()) {
                    objRememberedValue = new InsetsPaddingModifier(windowInsetsHolderCurrent.getSystemGestures());
                    kVar.updateRememberedValue(objRememberedValue);
                }
                kVar.endReplaceableGroup();
                InsetsPaddingModifier insetsPaddingModifier = (InsetsPaddingModifier) objRememberedValue;
                if (androidx.compose.runtime.m.isTraceInProgress()) {
                    androidx.compose.runtime.m.traceEventEnd();
                }
                kVar.endReplaceableGroup();
                return insetsPaddingModifier;
            }
        });
    }

    @NotNull
    public static final androidx.compose.ui.m waterfallPadding(@NotNull androidx.compose.ui.m mVar) {
        return ComposedModifierKt.composed(mVar, InspectableValueKt.isDebugInspectorInfoEnabled() ? new Function1<y1, Unit>() { // from class: androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$waterfallPadding$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(y1 y1Var) {
                invoke2(y1Var);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull y1 y1Var) {
                y1Var.setName("waterfallPadding");
            }
        } : InspectableValueKt.getNoInspectorInfo(), new ub.n() { // from class: androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$waterfallPadding$$inlined$windowInsetsPadding$1
            @Override // ub.n
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((androidx.compose.ui.m) obj, (androidx.compose.runtime.k) obj2, ((Number) obj3).intValue());
            }

            @NotNull
            public final androidx.compose.ui.m invoke(@NotNull androidx.compose.ui.m mVar2, androidx.compose.runtime.k kVar, int i10) {
                kVar.startReplaceableGroup(359872873);
                if (androidx.compose.runtime.m.isTraceInProgress()) {
                    androidx.compose.runtime.m.traceEventStart(359872873, i10, -1, "androidx.compose.foundation.layout.windowInsetsPadding.<anonymous> (WindowInsetsPadding.android.kt:249)");
                }
                WindowInsetsHolder windowInsetsHolderCurrent = WindowInsetsHolder.Companion.current(kVar, 8);
                kVar.startReplaceableGroup(1157296644);
                boolean zChanged = kVar.changed(windowInsetsHolderCurrent);
                Object objRememberedValue = kVar.rememberedValue();
                if (zChanged || objRememberedValue == androidx.compose.runtime.k.Companion.getEmpty()) {
                    objRememberedValue = new InsetsPaddingModifier(windowInsetsHolderCurrent.getWaterfall());
                    kVar.updateRememberedValue(objRememberedValue);
                }
                kVar.endReplaceableGroup();
                InsetsPaddingModifier insetsPaddingModifier = (InsetsPaddingModifier) objRememberedValue;
                if (androidx.compose.runtime.m.isTraceInProgress()) {
                    androidx.compose.runtime.m.traceEventEnd();
                }
                kVar.endReplaceableGroup();
                return insetsPaddingModifier;
            }
        });
    }
}
