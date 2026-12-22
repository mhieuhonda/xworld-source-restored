package en;

import com.google.mlkit.vision.face.Face;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class h implements dn.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f24584b;

    public h(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f24583a = name;
    }

    @NotNull
    public final String getName() {
        return this.f24583a;
    }

    @Override // dn.b
    @NotNull
    public String getTaskName() {
        return this.f24583a;
    }

    @Override // dn.b
    public int process(@NotNull Face face) {
        Intrinsics.checkNotNullParameter(face, "face");
        if (System.currentTimeMillis() - this.f24584b >= 30000) {
            return -2;
        }
        Float leftEyeOpenProbability = face.getLeftEyeOpenProbability();
        boolean z10 = (leftEyeOpenProbability != null ? leftEyeOpenProbability.floatValue() : 0.0f) < 0.005f;
        Float leftEyeOpenProbability2 = face.getLeftEyeOpenProbability();
        boolean z11 = (leftEyeOpenProbability2 != null ? leftEyeOpenProbability2.floatValue() : 0.0f) < 0.005f;
        face.getLeftEyeOpenProbability();
        face.getLeftEyeOpenProbability();
        return (z10 && z11 && dn.c.INSTANCE.isFacing(face)) ? 0 : -1;
    }

    @Override // dn.b
    public void start() {
        this.f24584b = System.currentTimeMillis();
    }
}
