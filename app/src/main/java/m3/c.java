package m3;

import androidx.compose.ui.platform.w1;
import androidx.compose.ui.platform.x1;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f33048a = new a();

    public static final class a implements b, x1 {
        @Override // androidx.compose.ui.platform.x1
        @NotNull
        public /* bridge */ /* synthetic */ Sequence getInspectableElements() {
            return w1.a(this);
        }

        @Override // androidx.compose.ui.platform.x1
        public /* bridge */ /* synthetic */ String getNameFallback() {
            return w1.b(this);
        }

        @Override // m3.b
        /* JADX INFO: renamed from: toPx-TmRCtEA */
        public float mo5284toPxTmRCtEA(long j10, @NotNull o4.e eVar) {
            return 0.0f;
        }

        @NotNull
        public String toString() {
            return "ZeroCornerSize";
        }

        @Override // androidx.compose.ui.platform.x1
        @NotNull
        public String getValueOverride() {
            return "ZeroCornerSize";
        }
    }

    @NotNull
    public static final b CornerSize(float f10) {
        return new g(f10);
    }

    @NotNull
    /* JADX INFO: renamed from: CornerSize-0680j_4, reason: not valid java name */
    public static final b m5285CornerSize0680j_4(float f10) {
        return new d(f10, null);
    }

    @NotNull
    public static final b getZeroCornerSize() {
        return f33048a;
    }

    @NotNull
    public static final b CornerSize(int i10) {
        return new f(i10);
    }

    public static /* synthetic */ void getZeroCornerSize$annotations() {
    }
}
