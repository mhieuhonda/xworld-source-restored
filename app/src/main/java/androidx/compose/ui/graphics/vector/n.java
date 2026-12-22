package androidx.compose.ui.graphics.vector;

import java.util.Iterator;
import java.util.List;
import kotlin.collections.f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class n extends p implements Iterable, KMappedMarker {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f9058b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f9059c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f9060d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f9061e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f9062f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f9063g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f9064h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f9065i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f9066j;

    public static final class a implements Iterator, KMappedMarker {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Iterator f9067a;

        public a(n nVar) {
            this.f9067a = nVar.f9066j.iterator();
        }

        @NotNull
        public final Iterator<p> getIt() {
            return this.f9067a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f9067a.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Iterator
        @NotNull
        public p next() {
            return (p) this.f9067a.next();
        }
    }

    public n() {
        this(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, 1023, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof n)) {
            n nVar = (n) obj;
            return Intrinsics.areEqual(this.f9057a, nVar.f9057a) && this.f9058b == nVar.f9058b && this.f9059c == nVar.f9059c && this.f9060d == nVar.f9060d && this.f9061e == nVar.f9061e && this.f9062f == nVar.f9062f && this.f9063g == nVar.f9063g && this.f9064h == nVar.f9064h && Intrinsics.areEqual(this.f9065i, nVar.f9065i) && Intrinsics.areEqual(this.f9066j, nVar.f9066j);
        }
        return false;
    }

    @NotNull
    public final p get(int i10) {
        return (p) this.f9066j.get(i10);
    }

    @NotNull
    public final List<f> getClipPathData() {
        return this.f9065i;
    }

    @NotNull
    public final String getName() {
        return this.f9057a;
    }

    public final float getPivotX() {
        return this.f9059c;
    }

    public final float getPivotY() {
        return this.f9060d;
    }

    public final float getRotation() {
        return this.f9058b;
    }

    public final float getScaleX() {
        return this.f9061e;
    }

    public final float getScaleY() {
        return this.f9062f;
    }

    public final int getSize() {
        return this.f9066j.size();
    }

    public final float getTranslationX() {
        return this.f9063g;
    }

    public final float getTranslationY() {
        return this.f9064h;
    }

    public int hashCode() {
        return (((((((((((((((((this.f9057a.hashCode() * 31) + Float.floatToIntBits(this.f9058b)) * 31) + Float.floatToIntBits(this.f9059c)) * 31) + Float.floatToIntBits(this.f9060d)) * 31) + Float.floatToIntBits(this.f9061e)) * 31) + Float.floatToIntBits(this.f9062f)) * 31) + Float.floatToIntBits(this.f9063g)) * 31) + Float.floatToIntBits(this.f9064h)) * 31) + this.f9065i.hashCode()) * 31) + this.f9066j.hashCode();
    }

    @Override // java.lang.Iterable
    @NotNull
    public Iterator<p> iterator() {
        return new a(this);
    }

    public /* synthetic */ n(String str, float f10, float f11, float f12, float f13, float f14, float f15, float f16, List list, List list2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? 0.0f : f10, (i10 & 4) != 0 ? 0.0f : f11, (i10 & 8) != 0 ? 0.0f : f12, (i10 & 16) != 0 ? 1.0f : f13, (i10 & 32) != 0 ? 1.0f : f14, (i10 & 64) != 0 ? 0.0f : f15, (i10 & 128) != 0 ? 0.0f : f16, (i10 & 256) != 0 ? o.getEmptyPath() : list, (i10 & 512) != 0 ? f0.emptyList() : list2);
    }

    public n(@NotNull String str, float f10, float f11, float f12, float f13, float f14, float f15, float f16, @NotNull List<? extends f> list, @NotNull List<? extends p> list2) {
        super(null);
        this.f9057a = str;
        this.f9058b = f10;
        this.f9059c = f11;
        this.f9060d = f12;
        this.f9061e = f13;
        this.f9062f = f14;
        this.f9063g = f15;
        this.f9064h = f16;
        this.f9065i = list;
        this.f9066j = list2;
    }
}
