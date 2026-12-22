package androidx.compose.material3;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class MappedInteractionSource implements androidx.compose.foundation.interaction.g {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f6984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f6985b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Flow f6986c;

    public /* synthetic */ MappedInteractionSource(androidx.compose.foundation.interaction.g gVar, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(gVar, j10);
    }

    public final androidx.compose.foundation.interaction.l a(androidx.compose.foundation.interaction.l lVar) {
        return new androidx.compose.foundation.interaction.l(z3.f.m6851minusMKHz9U(lVar.m481getPressPositionF1C5BW0(), this.f6984a), null);
    }

    @Override // androidx.compose.foundation.interaction.g
    @NotNull
    public Flow<androidx.compose.foundation.interaction.f> getInteractions() {
        return this.f6986c;
    }

    public MappedInteractionSource(androidx.compose.foundation.interaction.g gVar, long j10) {
        this.f6984a = j10;
        this.f6985b = new LinkedHashMap();
        final Flow<androidx.compose.foundation.interaction.f> interactions = gVar.getInteractions();
        this.f6986c = new Flow() { // from class: androidx.compose.material3.MappedInteractionSource$special$$inlined$map$1

            /* JADX INFO: renamed from: androidx.compose.material3.MappedInteractionSource$special$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2 implements FlowCollector {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ FlowCollector f6989a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ MappedInteractionSource f6990b;

                /* JADX INFO: renamed from: androidx.compose.material3.MappedInteractionSource$special$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
                @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,222:1\n*E\n"})
                @pb.d(c = "androidx.compose.material3.MappedInteractionSource$special$$inlined$map$1$2", f = "MappedInteractionSource.kt", i = {}, l = {223}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(kotlin.coroutines.e eVar) {
                        super(eVar);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, MappedInteractionSource mappedInteractionSource) {
                    this.f6989a = flowCollector;
                    this.f6990b = mappedInteractionSource;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.e r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof androidx.compose.material3.MappedInteractionSource$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r7
                        androidx.compose.material3.MappedInteractionSource$special$$inlined$map$1$2$1 r0 = (androidx.compose.material3.MappedInteractionSource$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        androidx.compose.material3.MappedInteractionSource$special$$inlined$map$1$2$1 r0 = new androidx.compose.material3.MappedInteractionSource$special$$inlined$map$1$2$1
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L32
                        if (r2 != r3) goto L2a
                        kotlin.l.throwOnFailure(r7)
                        goto L97
                    L2a:
                        java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                        java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                        r6.<init>(r7)
                        throw r6
                    L32:
                        kotlin.l.throwOnFailure(r7)
                        kotlinx.coroutines.flow.FlowCollector r7 = r5.f6989a
                        androidx.compose.foundation.interaction.f r6 = (androidx.compose.foundation.interaction.f) r6
                        boolean r2 = r6 instanceof androidx.compose.foundation.interaction.l
                        if (r2 == 0) goto L51
                        androidx.compose.material3.MappedInteractionSource r2 = r5.f6990b
                        r4 = r6
                        androidx.compose.foundation.interaction.l r4 = (androidx.compose.foundation.interaction.l) r4
                        androidx.compose.foundation.interaction.l r2 = androidx.compose.material3.MappedInteractionSource.access$mapPress(r2, r4)
                        androidx.compose.material3.MappedInteractionSource r4 = r5.f6990b
                        java.util.Map r4 = androidx.compose.material3.MappedInteractionSource.access$getMappedPresses$p(r4)
                        r4.put(r6, r2)
                        r6 = r2
                        goto L8e
                    L51:
                        boolean r2 = r6 instanceof androidx.compose.foundation.interaction.k
                        if (r2 == 0) goto L70
                        androidx.compose.material3.MappedInteractionSource r2 = r5.f6990b
                        java.util.Map r2 = androidx.compose.material3.MappedInteractionSource.access$getMappedPresses$p(r2)
                        androidx.compose.foundation.interaction.k r6 = (androidx.compose.foundation.interaction.k) r6
                        androidx.compose.foundation.interaction.l r4 = r6.getPress()
                        java.lang.Object r2 = r2.remove(r4)
                        androidx.compose.foundation.interaction.l r2 = (androidx.compose.foundation.interaction.l) r2
                        if (r2 != 0) goto L6a
                        goto L8e
                    L6a:
                        androidx.compose.foundation.interaction.k r6 = new androidx.compose.foundation.interaction.k
                        r6.<init>(r2)
                        goto L8e
                    L70:
                        boolean r2 = r6 instanceof androidx.compose.foundation.interaction.m
                        if (r2 == 0) goto L8e
                        androidx.compose.material3.MappedInteractionSource r2 = r5.f6990b
                        java.util.Map r2 = androidx.compose.material3.MappedInteractionSource.access$getMappedPresses$p(r2)
                        androidx.compose.foundation.interaction.m r6 = (androidx.compose.foundation.interaction.m) r6
                        androidx.compose.foundation.interaction.l r4 = r6.getPress()
                        java.lang.Object r2 = r2.remove(r4)
                        androidx.compose.foundation.interaction.l r2 = (androidx.compose.foundation.interaction.l) r2
                        if (r2 != 0) goto L89
                        goto L8e
                    L89:
                        androidx.compose.foundation.interaction.m r6 = new androidx.compose.foundation.interaction.m
                        r6.<init>(r2)
                    L8e:
                        r0.label = r3
                        java.lang.Object r6 = r7.emit(r6, r0)
                        if (r6 != r1) goto L97
                        return r1
                    L97:
                        kotlin.Unit r6 = kotlin.Unit.INSTANCE
                        return r6
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.MappedInteractionSource$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.e):java.lang.Object");
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(@NotNull FlowCollector flowCollector, @NotNull kotlin.coroutines.e eVar) {
                Object objCollect = interactions.collect(new AnonymousClass2(flowCollector, this), eVar);
                return objCollect == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
    }
}
