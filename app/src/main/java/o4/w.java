package o4;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class w implements p4.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f34054a;

    public w(float f10) {
        this.f34054a = f10;
    }

    public static /* synthetic */ w copy$default(w wVar, float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = wVar.f34054a;
        }
        return wVar.copy(f10);
    }

    @Override // p4.a
    public float convertDpToSp(float f10) {
        return f10 / this.f34054a;
    }

    @Override // p4.a
    public float convertSpToDp(float f10) {
        return f10 * this.f34054a;
    }

    @NotNull
    public final w copy(float f10) {
        return new w(f10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w) && Float.compare(this.f34054a, ((w) obj).f34054a) == 0;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.f34054a);
    }

    @NotNull
    public String toString() {
        return "LinearFontScaleConverter(fontScale=" + this.f34054a + ')';
    }
}
