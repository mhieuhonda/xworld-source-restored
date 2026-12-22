package androidx.compose.animation;

import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.animation.core.d1;
import androidx.compose.ui.graphics.b2;
import androidx.compose.ui.graphics.d2;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class ColorVectorConverterKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Function1 f4241a = new Function1<androidx.compose.ui.graphics.colorspace.c, d1>() { // from class: androidx.compose.animation.ColorVectorConverterKt$ColorToVector$1
        @Override // kotlin.jvm.functions.Function1
        @NotNull
        public final d1 invoke(@NotNull final androidx.compose.ui.graphics.colorspace.c cVar) {
            return VectorConvertersKt.TwoWayConverter(new Function1<b2, androidx.compose.animation.core.m>() { // from class: androidx.compose.animation.ColorVectorConverterKt$ColorToVector$1.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ androidx.compose.animation.core.m invoke(b2 b2Var) {
                    return m195invoke8_81llA(b2Var.m2323unboximpl());
                }

                @NotNull
                /* JADX INFO: renamed from: invoke-8_81llA, reason: not valid java name */
                public final androidx.compose.animation.core.m m195invoke8_81llA(long j10) {
                    long jM2310convertvNxB06k = b2.m2310convertvNxB06k(j10, androidx.compose.ui.graphics.colorspace.g.INSTANCE.getOklab());
                    return new androidx.compose.animation.core.m(b2.m2307component4impl(jM2310convertvNxB06k), b2.m2304component1impl(jM2310convertvNxB06k), b2.m2305component2impl(jM2310convertvNxB06k), b2.m2306component3impl(jM2310convertvNxB06k));
                }
            }, new Function1<androidx.compose.animation.core.m, b2>() { // from class: androidx.compose.animation.ColorVectorConverterKt$ColorToVector$1.2
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ b2 invoke(androidx.compose.animation.core.m mVar) {
                    return b2.m2303boximpl(m196invokevNxB06k(mVar));
                }

                /* JADX INFO: renamed from: invoke-vNxB06k, reason: not valid java name */
                public final long m196invokevNxB06k(@NotNull androidx.compose.animation.core.m mVar) {
                    return b2.m2310convertvNxB06k(d2.Color(kotlin.ranges.f.coerceIn(mVar.getV2(), 0.0f, 1.0f), kotlin.ranges.f.coerceIn(mVar.getV3(), -0.5f, 0.5f), kotlin.ranges.f.coerceIn(mVar.getV4(), -0.5f, 0.5f), kotlin.ranges.f.coerceIn(mVar.getV1(), 0.0f, 1.0f), androidx.compose.ui.graphics.colorspace.g.INSTANCE.getOklab()), cVar);
                }
            });
        }
    };

    @NotNull
    public static final Function1<androidx.compose.ui.graphics.colorspace.c, d1> getVectorConverter(@NotNull b2.a aVar) {
        return f4241a;
    }
}
