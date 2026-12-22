package en;

import com.google.mlkit.vision.face.Face;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements dn.b {

    @NotNull
    public static final C0356a Companion = new C0356a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f24565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f24566c;

    /* JADX INFO: renamed from: en.a$a, reason: collision with other inner class name */
    public static final class C0356a {
        public /* synthetic */ C0356a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C0356a() {
        }
    }

    public a(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f24564a = name;
    }

    @NotNull
    public final String getName() {
        return this.f24564a;
    }

    @Override // dn.b
    @NotNull
    public String getTaskName() {
        return this.f24564a;
    }

    @Override // dn.b
    public int process(@NotNull Face face) {
        Intrinsics.checkNotNullParameter(face, "face");
        if (System.currentTimeMillis() - this.f24566c >= 30000) {
            return -2;
        }
        if (face.getHeadEulerAngleY() > 20.0f && !this.f24565b) {
            this.f24565b = true;
        }
        return !this.f24565b ? -1 : 0;
    }

    @Override // dn.b
    public void start() {
        this.f24565b = false;
        this.f24566c = System.currentTimeMillis();
    }
}
