package en;

import com.google.mlkit.vision.face.Face;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class g implements dn.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f24582b;

    public g(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f24581a = name;
    }

    @NotNull
    public final String getName() {
        return this.f24581a;
    }

    @Override // dn.b
    @NotNull
    public String getTaskName() {
        return this.f24581a;
    }

    @Override // dn.b
    public int process(@NotNull Face face) {
        Intrinsics.checkNotNullParameter(face, "face");
        if (System.currentTimeMillis() - this.f24582b >= 30000) {
            return -2;
        }
        Float smilingProbability = face.getSmilingProbability();
        return ((smilingProbability != null ? smilingProbability.floatValue() : 0.0f) <= 0.67f || !dn.c.INSTANCE.isFacing(face)) ? -1 : 0;
    }

    @Override // dn.b
    public void start() {
        this.f24582b = System.currentTimeMillis();
    }
}
