package androidx.core.graphics;

import android.graphics.Insets;
import android.graphics.Rect;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    @NonNull
    public static final d NONE = new d(0, 0, 0, 0);
    public final int bottom;
    public final int left;
    public final int right;
    public final int top;

    public static class a {
        public static Insets a(int i10, int i11, int i12, int i13) {
            return Insets.of(i10, i11, i12, i13);
        }
    }

    public d(int i10, int i11, int i12, int i13) {
        this.left = i10;
        this.top = i11;
        this.right = i12;
        this.bottom = i13;
    }

    @NonNull
    public static d add(@NonNull d dVar, @NonNull d dVar2) {
        return of(dVar.left + dVar2.left, dVar.top + dVar2.top, dVar.right + dVar2.right, dVar.bottom + dVar2.bottom);
    }

    @NonNull
    public static d max(@NonNull d dVar, @NonNull d dVar2) {
        return of(Math.max(dVar.left, dVar2.left), Math.max(dVar.top, dVar2.top), Math.max(dVar.right, dVar2.right), Math.max(dVar.bottom, dVar2.bottom));
    }

    @NonNull
    public static d min(@NonNull d dVar, @NonNull d dVar2) {
        return of(Math.min(dVar.left, dVar2.left), Math.min(dVar.top, dVar2.top), Math.min(dVar.right, dVar2.right), Math.min(dVar.bottom, dVar2.bottom));
    }

    @NonNull
    public static d of(int i10, int i11, int i12, int i13) {
        return (i10 == 0 && i11 == 0 && i12 == 0 && i13 == 0) ? NONE : new d(i10, i11, i12, i13);
    }

    @NonNull
    public static d subtract(@NonNull d dVar, @NonNull d dVar2) {
        return of(dVar.left - dVar2.left, dVar.top - dVar2.top, dVar.right - dVar2.right, dVar.bottom - dVar2.bottom);
    }

    @NonNull
    public static d toCompatInsets(@NonNull Insets insets) {
        return of(insets.left, insets.top, insets.right, insets.bottom);
    }

    @NonNull
    @Deprecated
    public static d wrap(@NonNull Insets insets) {
        return toCompatInsets(insets);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        return this.bottom == dVar.bottom && this.left == dVar.left && this.right == dVar.right && this.top == dVar.top;
    }

    public int hashCode() {
        return (((((this.left * 31) + this.top) * 31) + this.right) * 31) + this.bottom;
    }

    @NonNull
    public Insets toPlatformInsets() {
        return a.a(this.left, this.top, this.right, this.bottom);
    }

    @NonNull
    public String toString() {
        return "Insets{left=" + this.left + ", top=" + this.top + ", right=" + this.right + ", bottom=" + this.bottom + kotlinx.serialization.json.internal.b.END_OBJ;
    }

    @NonNull
    public static d of(@NonNull Rect rect) {
        return of(rect.left, rect.top, rect.right, rect.bottom);
    }
}
