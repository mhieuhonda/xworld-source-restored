package androidx.compose.foundation;

import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.s;
import androidx.compose.ui.m;
import androidx.compose.ui.node.j1;
import androidx.compose.ui.node.k1;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class HoverableNode extends m.c implements k1 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public androidx.compose.foundation.interaction.i f4706n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public androidx.compose.foundation.interaction.d f4707o;

    /* JADX INFO: renamed from: androidx.compose.foundation.HoverableNode$emitEnter$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @pb.d(c = "androidx.compose.foundation.HoverableNode", f = "Hoverable.kt", i = {0, 0}, l = {androidx.appcompat.app.f.FEATURE_SUPPORT_ACTION_BAR}, m = "emitEnter", n = {"this", "interaction"}, s = {"L$0", "L$1"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(kotlin.coroutines.e<? super AnonymousClass1> eVar) {
            super(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HoverableNode.this.emitEnter(this);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.HoverableNode$emitExit$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @pb.d(c = "androidx.compose.foundation.HoverableNode", f = "Hoverable.kt", i = {0}, l = {116}, m = "emitExit", n = {"this"}, s = {"L$0"})
    public static final class C07711 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C07711(kotlin.coroutines.e<? super C07711> eVar) {
            super(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HoverableNode.this.emitExit(this);
        }
    }

    public HoverableNode(@NotNull androidx.compose.foundation.interaction.i iVar) {
        this.f4706n = iVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emitEnter(@org.jetbrains.annotations.NotNull kotlin.coroutines.e<? super kotlin.Unit> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof androidx.compose.foundation.HoverableNode.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            androidx.compose.foundation.HoverableNode$emitEnter$1 r0 = (androidx.compose.foundation.HoverableNode.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.HoverableNode$emitEnter$1 r0 = new androidx.compose.foundation.HoverableNode$emitEnter$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r1 = r0.L$1
            androidx.compose.foundation.interaction.d r1 = (androidx.compose.foundation.interaction.d) r1
            java.lang.Object r0 = r0.L$0
            androidx.compose.foundation.HoverableNode r0 = (androidx.compose.foundation.HoverableNode) r0
            kotlin.l.throwOnFailure(r5)
            goto L56
        L31:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L39:
            kotlin.l.throwOnFailure(r5)
            androidx.compose.foundation.interaction.d r5 = r4.f4707o
            if (r5 != 0) goto L58
            androidx.compose.foundation.interaction.d r5 = new androidx.compose.foundation.interaction.d
            r5.<init>()
            androidx.compose.foundation.interaction.i r2 = r4.f4706n
            r0.L$0 = r4
            r0.L$1 = r5
            r0.label = r3
            java.lang.Object r0 = r2.emit(r5, r0)
            if (r0 != r1) goto L54
            return r1
        L54:
            r0 = r4
            r1 = r5
        L56:
            r0.f4707o = r1
        L58:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.HoverableNode.emitEnter(kotlin.coroutines.e):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emitExit(@org.jetbrains.annotations.NotNull kotlin.coroutines.e<? super kotlin.Unit> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof androidx.compose.foundation.HoverableNode.C07711
            if (r0 == 0) goto L13
            r0 = r5
            androidx.compose.foundation.HoverableNode$emitExit$1 r0 = (androidx.compose.foundation.HoverableNode.C07711) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.HoverableNode$emitExit$1 r0 = new androidx.compose.foundation.HoverableNode$emitExit$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r0 = r0.L$0
            androidx.compose.foundation.HoverableNode r0 = (androidx.compose.foundation.HoverableNode) r0
            kotlin.l.throwOnFailure(r5)
            goto L4f
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L35:
            kotlin.l.throwOnFailure(r5)
            androidx.compose.foundation.interaction.d r5 = r4.f4707o
            if (r5 == 0) goto L52
            androidx.compose.foundation.interaction.e r2 = new androidx.compose.foundation.interaction.e
            r2.<init>(r5)
            androidx.compose.foundation.interaction.i r5 = r4.f4706n
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r5 = r5.emit(r2, r0)
            if (r5 != r1) goto L4e
            return r1
        L4e:
            r0 = r4
        L4f:
            r5 = 0
            r0.f4707o = r5
        L52:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.HoverableNode.emitExit(kotlin.coroutines.e):java.lang.Object");
    }

    @Override // androidx.compose.ui.node.k1
    public /* bridge */ /* synthetic */ boolean interceptOutOfBoundsChildEvents() {
        return j1.a(this);
    }

    @Override // androidx.compose.ui.node.k1
    public void onCancelPointerInput() {
        tryEmitExit();
    }

    @Override // androidx.compose.ui.node.k1
    public /* bridge */ /* synthetic */ void onDensityChange() {
        j1.b(this);
    }

    @Override // androidx.compose.ui.m.c
    public void onDetach() {
        tryEmitExit();
    }

    @Override // androidx.compose.ui.node.k1
    /* JADX INFO: renamed from: onPointerEvent-H0pRuoY */
    public void mo309onPointerEventH0pRuoY(@NotNull androidx.compose.ui.input.pointer.q qVar, @NotNull PointerEventPass pointerEventPass, long j10) {
        if (pointerEventPass == PointerEventPass.Main) {
            int iM2900getType7fucELk = qVar.m2900getType7fucELk();
            s.a aVar = androidx.compose.ui.input.pointer.s.Companion;
            if (androidx.compose.ui.input.pointer.s.m2906equalsimpl0(iM2900getType7fucELk, aVar.m2910getEnter7fucELk())) {
                BuildersKt__Builders_commonKt.launch$default(getCoroutineScope(), null, null, new HoverableNode$onPointerEvent$1(this, null), 3, null);
            } else if (androidx.compose.ui.input.pointer.s.m2906equalsimpl0(iM2900getType7fucELk, aVar.m2911getExit7fucELk())) {
                BuildersKt__Builders_commonKt.launch$default(getCoroutineScope(), null, null, new HoverableNode$onPointerEvent$2(this, null), 3, null);
            }
        }
    }

    @Override // androidx.compose.ui.node.k1
    public /* bridge */ /* synthetic */ void onViewConfigurationChange() {
        j1.c(this);
    }

    @Override // androidx.compose.ui.node.k1
    public /* bridge */ /* synthetic */ boolean sharePointerInputWithSiblings() {
        return j1.d(this);
    }

    public final void tryEmitExit() {
        androidx.compose.foundation.interaction.d dVar = this.f4707o;
        if (dVar != null) {
            this.f4706n.tryEmit(new androidx.compose.foundation.interaction.e(dVar));
            this.f4707o = null;
        }
    }

    public final void updateInteractionSource(@NotNull androidx.compose.foundation.interaction.i iVar) {
        if (Intrinsics.areEqual(this.f4706n, iVar)) {
            return;
        }
        tryEmitExit();
        this.f4706n = iVar;
    }
}
