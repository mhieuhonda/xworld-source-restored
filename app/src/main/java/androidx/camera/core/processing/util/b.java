package androidx.camera.core.processing.util;

import android.graphics.Rect;
import android.util.Size;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class b extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final UUID f3314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3316c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f3317d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Size f3318e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3319f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f3320g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f3321h;

    public b(UUID uuid, int i10, int i11, Rect rect, Size size, int i12, boolean z10, boolean z11) {
        if (uuid == null) {
            throw new NullPointerException("Null getUuid");
        }
        this.f3314a = uuid;
        this.f3315b = i10;
        this.f3316c = i11;
        if (rect == null) {
            throw new NullPointerException("Null getCropRect");
        }
        this.f3317d = rect;
        if (size == null) {
            throw new NullPointerException("Null getSize");
        }
        this.f3318e = size;
        this.f3319f = i12;
        this.f3320g = z10;
        this.f3321h = z11;
    }

    @Override // androidx.camera.core.processing.util.e
    public UUID a() {
        return this.f3314a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.f3314a.equals(eVar.a()) && this.f3315b == eVar.getTargets() && this.f3316c == eVar.getFormat() && this.f3317d.equals(eVar.getCropRect()) && this.f3318e.equals(eVar.getSize()) && this.f3319f == eVar.getRotationDegrees() && this.f3320g == eVar.isMirroring() && this.f3321h == eVar.shouldRespectInputCropRect()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.core.processing.util.e
    public Rect getCropRect() {
        return this.f3317d;
    }

    @Override // androidx.camera.core.processing.util.e
    public int getFormat() {
        return this.f3316c;
    }

    @Override // androidx.camera.core.processing.util.e
    public int getRotationDegrees() {
        return this.f3319f;
    }

    @Override // androidx.camera.core.processing.util.e
    public Size getSize() {
        return this.f3318e;
    }

    @Override // androidx.camera.core.processing.util.e
    public int getTargets() {
        return this.f3315b;
    }

    public int hashCode() {
        return ((((((((((((((this.f3314a.hashCode() ^ 1000003) * 1000003) ^ this.f3315b) * 1000003) ^ this.f3316c) * 1000003) ^ this.f3317d.hashCode()) * 1000003) ^ this.f3318e.hashCode()) * 1000003) ^ this.f3319f) * 1000003) ^ (this.f3320g ? 1231 : 1237)) * 1000003) ^ (this.f3321h ? 1231 : 1237);
    }

    @Override // androidx.camera.core.processing.util.e
    public boolean isMirroring() {
        return this.f3320g;
    }

    @Override // androidx.camera.core.processing.util.e
    public boolean shouldRespectInputCropRect() {
        return this.f3321h;
    }

    public String toString() {
        return "OutConfig{getUuid=" + this.f3314a + ", getTargets=" + this.f3315b + ", getFormat=" + this.f3316c + ", getCropRect=" + this.f3317d + ", getSize=" + this.f3318e + ", getRotationDegrees=" + this.f3319f + ", isMirroring=" + this.f3320g + ", shouldRespectInputCropRect=" + this.f3321h + "}";
    }
}
