package kotlin.reflect.jvm.internal.impl.types;

/* JADX INFO: loaded from: classes6.dex */
public final class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f32238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f32239b;

    public b1(boolean z10, boolean z11) {
        this.f32238a = z10;
        this.f32239b = z11;
    }

    public final boolean getIntersectUpperBounds() {
        return this.f32239b;
    }

    public final boolean getLeaveNonTypeParameterTypes() {
        return this.f32238a;
    }
}
