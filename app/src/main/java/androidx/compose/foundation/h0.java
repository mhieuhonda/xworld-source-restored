package androidx.compose.foundation;

import androidx.compose.foundation.h0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface h0 {

    @NotNull
    public static final a Companion = a.f5019a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f5019a = new a();

        public static final int b(float f10, o4.e eVar, int i10, int i11) {
            return vb.d.roundToInt(f10 * i11);
        }

        @NotNull
        public final h0 fractionOfContainer(final float f10) {
            return new h0() { // from class: androidx.compose.foundation.g0
                @Override // androidx.compose.foundation.h0
                public final int calculateSpacing(o4.e eVar, int i10, int i11) {
                    return h0.a.b(f10, eVar, i10, i11);
                }
            };
        }
    }

    int calculateSpacing(@NotNull o4.e eVar, int i10, int i11);
}
