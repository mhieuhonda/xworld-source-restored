package androidx.compose.foundation.gestures.snapping;

import androidx.compose.foundation.gestures.snapping.j;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface j {

    @NotNull
    public static final a Companion = a.f5013a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f5013a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final j f5014b = new j() { // from class: androidx.compose.foundation.gestures.snapping.i
            @Override // androidx.compose.foundation.gestures.snapping.j
            public final int position(int i10, int i11, int i12, int i13, int i14) {
                return j.a.b(i10, i11, i12, i13, i14);
            }
        };

        public static final int b(int i10, int i11, int i12, int i13, int i14) {
            return (((i10 - i12) - i13) / 2) - (i11 / 2);
        }

        @NotNull
        public final j getCenterToCenter() {
            return f5014b;
        }
    }

    int position(int i10, int i11, int i12, int i13, int i14);
}
