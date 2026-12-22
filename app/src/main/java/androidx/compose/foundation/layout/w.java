package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class w implements d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5317b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5318c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5319d;

    public w(int i10, int i11, int i12, int i13) {
        this.f5316a = i10;
        this.f5317b = i11;
        this.f5318c = i12;
        this.f5319d = i13;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return this.f5316a == wVar.f5316a && this.f5317b == wVar.f5317b && this.f5318c == wVar.f5318c && this.f5319d == wVar.f5319d;
    }

    @Override // androidx.compose.foundation.layout.d1
    public int getBottom(@NotNull o4.e eVar) {
        return this.f5319d;
    }

    @Override // androidx.compose.foundation.layout.d1
    public int getLeft(@NotNull o4.e eVar, @NotNull LayoutDirection layoutDirection) {
        return this.f5316a;
    }

    @Override // androidx.compose.foundation.layout.d1
    public int getRight(@NotNull o4.e eVar, @NotNull LayoutDirection layoutDirection) {
        return this.f5318c;
    }

    @Override // androidx.compose.foundation.layout.d1
    public int getTop(@NotNull o4.e eVar) {
        return this.f5317b;
    }

    public int hashCode() {
        return (((((this.f5316a * 31) + this.f5317b) * 31) + this.f5318c) * 31) + this.f5319d;
    }

    @NotNull
    public String toString() {
        return "Insets(left=" + this.f5316a + ", top=" + this.f5317b + ", right=" + this.f5318c + ", bottom=" + this.f5319d + ')';
    }
}
