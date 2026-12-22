package en;

import com.google.mlkit.vision.face.Face;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements dn.b {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f24574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f24575c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f24576d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public e(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f24573a = name;
    }

    @NotNull
    public final String getName() {
        return this.f24573a;
    }

    @Override // dn.b
    @NotNull
    public String getTaskName() {
        return this.f24573a;
    }

    @Override // dn.b
    public int process(@NotNull Face face) {
        Intrinsics.checkNotNullParameter(face, "face");
        if (System.currentTimeMillis() - this.f24576d >= 30000) {
            return -2;
        }
        float headEulerAngleX = face.getHeadEulerAngleX();
        if (headEulerAngleX > 10.0f && !this.f24575c) {
            this.f24575c = true;
        } else if (headEulerAngleX < -10.0f && !this.f24574b) {
            this.f24574b = true;
        }
        return (this.f24575c || this.f24574b) ? 0 : -1;
    }

    @Override // dn.b
    public void start() {
        this.f24574b = false;
        this.f24575c = false;
        this.f24576d = System.currentTimeMillis();
    }
}
