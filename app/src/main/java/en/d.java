package en;

import com.google.mlkit.vision.face.Face;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements dn.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f24572b;

    public d(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f24571a = name;
    }

    @NotNull
    public final String getName() {
        return this.f24571a;
    }

    @Override // dn.b
    @NotNull
    public String getTaskName() {
        return this.f24571a;
    }

    @Override // dn.b
    public int process(@NotNull Face face) {
        Intrinsics.checkNotNullParameter(face, "face");
        if (System.currentTimeMillis() - this.f24572b >= 30000) {
            return -2;
        }
        dn.c cVar = dn.c.INSTANCE;
        return (cVar.isFacing(face) && cVar.isMouthOpened(face)) ? 0 : -1;
    }

    @Override // dn.b
    public void start() {
        this.f24572b = System.currentTimeMillis();
    }
}
