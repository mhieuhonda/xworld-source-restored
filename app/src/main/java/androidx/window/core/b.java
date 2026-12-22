package androidx.window.core;

import android.graphics.Rect;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15646b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f15647c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f15648d;

    public b(int i10, int i11, int i12, int i13) {
        this.f15645a = i10;
        this.f15646b = i11;
        this.f15647c = i12;
        this.f15648d = i13;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(b.class, obj == null ? null : obj.getClass())) {
            return false;
        }
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.window.core.Bounds");
        }
        b bVar = (b) obj;
        return this.f15645a == bVar.f15645a && this.f15646b == bVar.f15646b && this.f15647c == bVar.f15647c && this.f15648d == bVar.f15648d;
    }

    public final int getBottom() {
        return this.f15648d;
    }

    public final int getHeight() {
        return this.f15648d - this.f15646b;
    }

    public final int getLeft() {
        return this.f15645a;
    }

    public final int getRight() {
        return this.f15647c;
    }

    public final int getTop() {
        return this.f15646b;
    }

    public final int getWidth() {
        return this.f15647c - this.f15645a;
    }

    public int hashCode() {
        return (((((this.f15645a * 31) + this.f15646b) * 31) + this.f15647c) * 31) + this.f15648d;
    }

    public final boolean isEmpty() {
        return getHeight() == 0 || getWidth() == 0;
    }

    public final boolean isZero() {
        return getHeight() == 0 && getWidth() == 0;
    }

    @NotNull
    public final Rect toRect() {
        return new Rect(this.f15645a, this.f15646b, this.f15647c, this.f15648d);
    }

    @NotNull
    public String toString() {
        return ((Object) b.class.getSimpleName()) + " { [" + this.f15645a + kotlinx.serialization.json.internal.b.COMMA + this.f15646b + kotlinx.serialization.json.internal.b.COMMA + this.f15647c + kotlinx.serialization.json.internal.b.COMMA + this.f15648d + "] }";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(@NotNull Rect rect) {
        this(rect.left, rect.top, rect.right, rect.bottom);
        Intrinsics.checkNotNullParameter(rect, "rect");
    }
}
