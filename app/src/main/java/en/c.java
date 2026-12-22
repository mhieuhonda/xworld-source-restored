package en;

import androidx.compose.material3.n;
import com.google.mlkit.vision.face.Face;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements dn.b {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f24570a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    @Override // dn.b
    @NotNull
    public String getTaskName() {
        return "";
    }

    @Override // dn.b
    public int process(@NotNull Face face) {
        Intrinsics.checkNotNullParameter(face, "face");
        if (dn.c.INSTANCE.isFacing(face)) {
            return System.currentTimeMillis() - this.f24570a >= n.TooltipDuration ? 0 : -1;
        }
        this.f24570a = System.currentTimeMillis();
        return -1;
    }

    @Override // dn.b
    public void start() {
        this.f24570a = System.currentTimeMillis();
    }
}
