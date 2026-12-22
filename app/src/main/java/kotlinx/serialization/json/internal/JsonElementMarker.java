package kotlinx.serialization.json.internal;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class JsonElementMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final cd.e0 f32677a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f32678b;

    public JsonElementMarker(@NotNull ad.f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.f32677a = new cd.e0(descriptor, new JsonElementMarker$origin$1(this));
    }

    public final boolean a(ad.f fVar, int i10) {
        boolean z10 = !fVar.isElementOptional(i10) && fVar.getElementDescriptor(i10).isNullable();
        this.f32678b = z10;
        return z10;
    }

    public final boolean isUnmarkedNull$kotlinx_serialization_json() {
        return this.f32678b;
    }

    public final void mark$kotlinx_serialization_json(int i10) {
        this.f32677a.mark(i10);
    }

    public final int nextUnmarkedIndex$kotlinx_serialization_json() {
        return this.f32677a.nextUnmarkedIndex();
    }
}
