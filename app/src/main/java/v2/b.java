package v2;

import android.graphics.Rect;
import android.util.Size;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f46939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Size f46940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Size f46941c;

    public b(@NotNull Rect cropRectBeforeScaling, @NotNull Size childSizeToScale, @NotNull Size originalSelectedChildSize) {
        Intrinsics.checkNotNullParameter(cropRectBeforeScaling, "cropRectBeforeScaling");
        Intrinsics.checkNotNullParameter(childSizeToScale, "childSizeToScale");
        Intrinsics.checkNotNullParameter(originalSelectedChildSize, "originalSelectedChildSize");
        this.f46939a = cropRectBeforeScaling;
        this.f46940b = childSizeToScale;
        this.f46941c = originalSelectedChildSize;
    }

    public static /* synthetic */ b copy$default(b bVar, Rect rect, Size size, Size size2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            rect = bVar.f46939a;
        }
        if ((i10 & 2) != 0) {
            size = bVar.f46940b;
        }
        if ((i10 & 4) != 0) {
            size2 = bVar.f46941c;
        }
        return bVar.copy(rect, size, size2);
    }

    @NotNull
    public final Rect component1() {
        return this.f46939a;
    }

    @NotNull
    public final Size component2() {
        return this.f46940b;
    }

    @NotNull
    public final Size component3() {
        return this.f46941c;
    }

    @NotNull
    public final b copy(@NotNull Rect cropRectBeforeScaling, @NotNull Size childSizeToScale, @NotNull Size originalSelectedChildSize) {
        Intrinsics.checkNotNullParameter(cropRectBeforeScaling, "cropRectBeforeScaling");
        Intrinsics.checkNotNullParameter(childSizeToScale, "childSizeToScale");
        Intrinsics.checkNotNullParameter(originalSelectedChildSize, "originalSelectedChildSize");
        return new b(cropRectBeforeScaling, childSizeToScale, originalSelectedChildSize);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.areEqual(this.f46939a, bVar.f46939a) && Intrinsics.areEqual(this.f46940b, bVar.f46940b) && Intrinsics.areEqual(this.f46941c, bVar.f46941c);
    }

    @NotNull
    public final Size getChildSizeToScale() {
        return this.f46940b;
    }

    @NotNull
    public final Rect getCropRectBeforeScaling() {
        return this.f46939a;
    }

    @NotNull
    public final Size getOriginalSelectedChildSize() {
        return this.f46941c;
    }

    public int hashCode() {
        return (((this.f46939a.hashCode() * 31) + this.f46940b.hashCode()) * 31) + this.f46941c.hashCode();
    }

    @NotNull
    public String toString() {
        return "PreferredChildSize(cropRectBeforeScaling=" + this.f46939a + ", childSizeToScale=" + this.f46940b + ", originalSelectedChildSize=" + this.f46941c + ')';
    }
}
