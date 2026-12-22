package androidx.core.util;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class e {
    public final Object first;
    public final Object second;

    public e(Object obj, Object obj2) {
        this.first = obj;
        this.second = obj2;
    }

    @NonNull
    public static <A, B> e create(A a10, B b10) {
        return new e(a10, b10);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return d.equals(eVar.first, this.first) && d.equals(eVar.second, this.second);
    }

    public int hashCode() {
        Object obj = this.first;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.second;
        return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    @NonNull
    public String toString() {
        return "Pair{" + this.first + " " + this.second + "}";
    }
}
